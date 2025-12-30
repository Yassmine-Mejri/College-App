package com.example.isgapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.regex.Pattern;

public class LoginPage extends AppCompatActivity {

    Button btn;
    EditText emailEditText, passwordEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);

        emailEditText = (EditText) findViewById(R.id.editemaillogin);
        passwordEditText = (EditText) findViewById(R.id.editpasswordlogin);


        btn = (Button)findViewById(R.id.loginbtn);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!validateEmail() | !validatePassword()) {
                } else {
                    checkUser();
                }
            }
        });
    }


    public Boolean validateEmail() {
        String val = emailEditText.getText().toString();
        if (val.isEmpty()) {
            emailEditText.setError("Email cannot be empty");
            return false;
        } else {
            emailEditText.setError(null);
            return true;
        }
    }
    public Boolean validatePassword(){
        String val = passwordEditText.getText().toString();
        if (val.isEmpty()) {
            passwordEditText.setError("Password cannot be empty");
            return false;
        } else {
            passwordEditText.setError(null);
            return true;
        }
    }


    public void checkUser(){
        String userEmail = emailEditText.getText().toString().trim();
        String userPassword = passwordEditText.getText().toString().trim();
        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("Information");
        Query checkUserDatabase = reference.orderByChild("email").equalTo(userEmail);
        checkUserDatabase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    emailEditText.setError(null);
                    String passwordFromDB = snapshot.child(userEmail).child("password").getValue(String.class);
                    if (passwordFromDB != null && passwordFromDB.equals(userPassword)) {
                        emailEditText.setError(null);
                        String nameFromDB = snapshot.child(userEmail).child("name").getValue(String.class);
                        String emailFromDB = snapshot.child(userEmail).child("email").getValue(String.class);
                        String repasswordFromDB = snapshot.child(userEmail).child("repassword").getValue(String.class);
                        String typeFromDB = snapshot.child(userEmail).child("type").getValue(String.class);
                        if(typeFromDB.equals("student") && typeFromDB != null) {
                            Intent intent = new Intent(LoginPage.this, DashboardPageStudent.class);
                            intent.putExtra("email", emailFromDB);
                            intent.putExtra("name", nameFromDB);
                            intent.putExtra("password", passwordFromDB);
                            intent.putExtra("repassword", repasswordFromDB);
                            intent.putExtra("type", typeFromDB);
                            startActivity(intent);
                        }else{
                            Intent intent = new Intent(LoginPage.this, DashboardPage.class);
                            intent.putExtra("email", emailFromDB);
                            intent.putExtra("name", nameFromDB);
                            intent.putExtra("password", passwordFromDB);
                            intent.putExtra("repassword", repasswordFromDB);
                            intent.putExtra("type", typeFromDB);
                            startActivity(intent);

                        }
                    } else {
                        passwordEditText.setError("Invalid Credentials");
                        passwordEditText.requestFocus();
                    }
                } else {
                    emailEditText.setError("User does not exist");
                    emailEditText.requestFocus();
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }


}
