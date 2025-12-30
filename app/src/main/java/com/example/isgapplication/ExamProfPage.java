package com.example.isgapplication;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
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

public class ExamProfPage extends AppCompatActivity {

    FloatingActionButton addbtn;
    EditText dateEditText, timeEditText, subjectEditText, classEditText, typeEditText;

    FirebaseDatabase database;
    DatabaseReference reference;

    RecyclerView recyclerView;
    myAdapter myAdapter;
    ArrayList<exams> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.exam_prof);

        recyclerView = findViewById(R.id.examlist);
        database = FirebaseDatabase.getInstance();
        reference = database.getReference("Exams");

        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();
        myAdapter = new myAdapter(this, list);
        recyclerView.setAdapter(myAdapter);

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    exams exams = dataSnapshot.getValue(exams.class);
                    list.add(exams);
                }
                myAdapter.notifyDataSetChanged();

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
        dialog.setContentView(R.layout.bottomsheet);

        dateEditText = (EditText) dialog.findViewById(R.id.editDate);
        timeEditText = (EditText) dialog.findViewById(R.id.editTime);
        subjectEditText = (EditText) dialog.findViewById(R.id.editSuject);
        classEditText = (EditText) dialog.findViewById(R.id.editClass);
        typeEditText=(EditText) dialog.findViewById(R.id.editType) ;


        Button saveButton = dialog.findViewById(R.id.savebtn);
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //Toast.makeText(ExamProfPage.this, "Save Action Done",Toast.LENGTH_SHORT).show();
                database = FirebaseDatabase.getInstance();
                reference = database.getReference("Exams");

                String date = dateEditText.getText().toString().trim();
                String time = timeEditText.getText().toString().trim();
                String subject = subjectEditText.getText().toString().trim();
                String classe = classEditText.getText().toString().trim();
                String type = typeEditText.getText().toString().trim();

                //check if empty
                if (date.isEmpty()) {
                    dateEditText.setError("Connot be empty.");
                    return;
                }
                if (time.isEmpty()) {
                    timeEditText.setError("Connot be empty.");
                    return;
                }
                if (subject.isEmpty()) {
                    subjectEditText.setError("Connot be empty.");
                    return;
                }
                if (classe.isEmpty()) {
                     classEditText.setError("Connot be empty.");
                    return;
                }
                if (type.isEmpty()) {
                    typeEditText.setError("Connot be empty.");
                    return;
                }

                exams exams= new exams(date, time, subject, classe, type);
                reference.child(subject).setValue(exams);
                Toast.makeText(ExamProfPage.this, "You add exam successfully!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(ExamProfPage.this, DashboardPage.class);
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
