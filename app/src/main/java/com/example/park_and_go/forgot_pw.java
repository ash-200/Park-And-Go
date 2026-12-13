package com.example.park_and_go;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

public class forgot_pw extends AppCompatActivity {

    Button forgotButton;
    EditText emailText;
    String email;
    FirebaseAuth auth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_pw);
        auth=FirebaseAuth.getInstance();




        forgotButton=findViewById(R.id.forgotButton);
        forgotButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                emailText=findViewById(R.id.email);
                email=emailText.getText().toString().trim();
                if(email.isEmpty())
                    Toast.makeText(forgot_pw.this,"Please Enter the Email-id",Toast.LENGTH_SHORT).show();
                else
                    forgotPass();
            }

            private void forgotPass() {
                auth.sendPasswordResetEmail(email).addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if(task.isSuccessful()) {
                            Toast.makeText(forgot_pw.this, "Check Your Mail"+task.toString(), Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(forgot_pw.this,Login.class));
                           onBackPressed();
                        }
                        else
                            Toast.makeText(forgot_pw.this,"Error :"+task.getException().getMessage(),Toast.LENGTH_SHORT).show();

                    }
                });
            }
        });
    }
}