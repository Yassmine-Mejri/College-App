package com.example.isgapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;


public class DashboardPageStudent extends AppCompatActivity {
    ImageView img, img1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dashboardstudent);


        img = (ImageView) findViewById(R.id.imageView);
        img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DashboardPageStudent.this, ProfilPage.class);
                startActivity(intent);

            }
        });


        img = (ImageView) findViewById(R.id.imageView10);
        img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DashboardPageStudent.this, ExamStudentPage.class);
                startActivity(intent);

            }
        });


        img = (ImageView) findViewById(R.id.imageView5);
        img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DashboardPageStudent.this, ResultStudentPage.class);
                startActivity(intent);

            }
        });
    }
}
