package com.example.isgapplication;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ResultStudentPage extends AppCompatActivity {


    FirebaseDatabase database;
    DatabaseReference reference;

    RecyclerView recyclerView;
    myAdapter2 myAdapter2;
    ArrayList<resultClass> list;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.result_student);



        recyclerView = findViewById(R.id.resultliststudent);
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



    }
}
