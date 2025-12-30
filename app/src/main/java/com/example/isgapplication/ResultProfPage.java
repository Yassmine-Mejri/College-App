package com.example.isgapplication;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ResultProfPage extends AppCompatActivity {


    FloatingActionButton addbtn;
    EditText StudentNameEditText, ResultEditText, subjectEditText, levelEditText, typeEditText;

    FirebaseDatabase database;
    DatabaseReference reference;

    RecyclerView recyclerView;
    myAdapter2 myAdapter2;
    ArrayList<resultClass> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.result_prof);
        recyclerView = findViewById(R.id.resultlist);
        database = FirebaseDatabase.getInstance();
        reference = database.getReference("Result");

        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();
        myAdapter2 = new myAdapter2(this, list);
        recyclerView.setAdapter(myAdapter2);

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    resultClass resultClass = dataSnapshot.getValue(resultClass.class);
                    list.add(resultClass);
                }
                myAdapter2.notifyDataSetChanged();

            }


            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });



        addbtn = findViewById(R.id.addbutton);

        addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBottomDialog();
            }
        });
    }



    private void showBottomDialog(){

        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.addresult);

        subjectEditText = (EditText) dialog.findViewById(R.id.editSubject);
        StudentNameEditText = (EditText) dialog.findViewById(R.id.editStudentName);
        ResultEditText= (EditText) dialog.findViewById(R.id.editResult);
        levelEditText = (EditText) dialog.findViewById(R.id.editLevel);
        typeEditText=(EditText) dialog.findViewById(R.id.editType) ;


        Button  addresultBtn = dialog.findViewById(R.id.addresultbtn);
        addresultBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //Toast.makeText(ExamProfPage.this, "Save Action Done",Toast.LENGTH_SHORT).show();
                database = FirebaseDatabase.getInstance();
                reference = database.getReference("Result");

                String subject = subjectEditText.getText().toString().trim();
                String studentName = StudentNameEditText.getText().toString().trim();
                String result = ResultEditText.getText().toString().trim();
                String level = levelEditText.getText().toString().trim();
                String type = typeEditText.getText().toString().trim();

                //check if empty
                if (subject.isEmpty()) {
                    subjectEditText.setError("Connot be empty.");
                    return;
                }
                if (studentName.isEmpty()) {
                    StudentNameEditText.setError("Connot be empty.");
                    return;
                }
                if (result.isEmpty()) {
                    ResultEditText.setError("Connot be empty.");
                    return;
                }
                if (level.isEmpty()) {
                    levelEditText.setError("Connot be empty.");
                    return;
                }
                if (type.isEmpty()) {
                    typeEditText.setError("Connot be empty.");
                    return;
                }

                resultClass resultClass= new resultClass(subject, studentName, result, level, type);
                reference.child(subject).setValue(resultClass);
                Toast.makeText(ResultProfPage.this, "You add result successfully!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(ResultProfPage.this, DashboardPage.class);
                startActivity(intent);
            }

        });


        ImageView cancelbtn = dialog.findViewById(R.id.cancelbutton);

        cancelbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        //dialog.getWindow().setBackgroundDrawable(new ClipDrawable(Color.TRANSPARENT));
        dialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        dialog.getWindow().setGravity(Gravity.BOTTOM);

    }




}
