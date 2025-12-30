package com.example.isgapplication;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;


public class SignupPage extends AppCompatActivity {


    Button btn;
    EditText nameEditText, emailEditText, passwordEditText, repasswordEditText;
    RadioButton radioButtonprof, radioButtonstudent;

    FirebaseDatabase database;
    DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup_activity);

        nameEditText = (EditText) findViewById(R.id.editname);
        emailEditText = (EditText) findViewById(R.id.editemail);
        passwordEditText = (EditText) findViewById(R.id.editpassword);
        repasswordEditText = (EditText) findViewById(R.id.editrepassword);
        radioButtonprof=(RadioButton)findViewById(R.id.radioButtonprof) ;
        radioButtonstudent=(RadioButton)findViewById(R.id.radioButtonstudent) ;


        btn = (Button)findViewById(R.id.signupbtn);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                database = FirebaseDatabase.getInstance();
                reference = database.getReference("Information");

                String type="";
                String name = nameEditText.getText().toString().trim();
                String email = emailEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();
                String repassword = repasswordEditText.getText().toString().trim();

                //check if empty
                if (name.isEmpty()) {
                    nameEditText.setError("Connot be empty.");
                    return;
                }
                if (email.isEmpty()) {
                    emailEditText.setError("Connot be empty.");
                    return;
                }
                if (password.isEmpty()) {
                    passwordEditText.setError("Connot be empty.");
                    return;
                }
                if (repassword.isEmpty()) {
                    repasswordEditText.setError("Connot be empty.");
                    return;
                }
                if(radioButtonprof.isChecked()){
                    type="professor";
                }
                if(radioButtonstudent.isChecked()){
                    type="student";
                }

                HelperClass helperClass = new HelperClass(name, email, password, repassword, type);
                reference.child(email).setValue(helperClass);
                Toast.makeText(SignupPage.this, "You have signup successfully!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(SignupPage.this, LoginPage.class);
                startActivity(intent);

            }
        });
    }
}





    /*private void addQuoteToBD(String name, String email, String password, String repassword){
        //create a hashmap
        HashMap<String, Object> quoteHashmap = new HashMap<>();
        quoteHashmap.put("name",name);
        quoteHashmap.put("email",email);
        quoteHashmap.put("password",password);
        quoteHashmap.put("repassword",repassword);

        //instantiate database connection
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        //DatabaseReference quoteRef = database.getReference("Information");

        //String key = quoteRef.push().getKey();
        //quoteHashmap.put("key",key);
        //quoteRef.child(key).setValue(quoteHashmap).addOnCompleteListener(new OnCompleteListener<Void>() {

        database.getReference().child("Information").push().setValue(quoteHashmap).addOnCompleteListener(new OnCompleteListener<Void>(){
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                //Toast.makeText(SignupPage.this, "added", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(SignupPage.this,LoginPage.class);
                startActivity(intent);
                nameEditText.getText().clear();
                emailEditText.getText().clear();
                passwordEditText.getText().clear();
                repasswordEditText.getText().clear();

            }
        });
    }*/


