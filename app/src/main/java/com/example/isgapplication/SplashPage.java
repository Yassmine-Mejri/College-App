package com.example.isgapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;

public class SplashPage extends AppCompatActivity {

    Button btn, btn1;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_screen);

        btn = (Button)findViewById(R.id.button7);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SplashPage.this,SignupPage.class);
                startActivity(intent);

            }
        });


        btn1 = (Button)findViewById(R.id.button6);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SplashPage.this,LoginPage.class);
                startActivity(intent);

            }
        });


        //Animation Lottie Translation, time...
        //LottieAnimationView lottie;
        //lottie = findViewById(R.id.lottie);
        //lottie.animate().translationX(2000).setDuration(2000).setStartDelay(2000);


        // navigate auto without button
        /*new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashPage.this,MainActivity.class);
                startActivity(intent);
            }
        },3000);
*/


    }
}
