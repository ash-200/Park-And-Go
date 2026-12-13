package com.example.park_and_go;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.param.user;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class Login extends AppCompatActivity {
    private EditText email;
    private EditText pass;

    private FirebaseAuth auth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        email=findViewById(R.id.register);
        pass=findViewById(R.id.pass);
        auth=FirebaseAuth.getInstance();
        TextView register=findViewById(R.id.textView6);
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Login.this,Register.class));
                finish();
            }
        });
    }
    public void Register(View view)
    {
        Intent intent=new Intent(Login.this,Register.class);
        startActivity(intent);

    }
    public void login(View view)
    {
        String textemail=email.getText().toString().trim();
        String textpass=pass.getText().toString().trim();

        if(textemail.isEmpty()||textpass.isEmpty())
            Toast.makeText(Login.this, "Invalid Input", Toast.LENGTH_SHORT).show();
        else
            loginUser(textemail,textpass);


    }
    public void forgot_password(View view)
    {
        Intent intent=new Intent(Login.this,forgot_pw.class);
        startActivity(intent);
    }

    private void loginUser(String textemail, String textpass) {

        auth.signInWithEmailAndPassword(textemail, textpass).addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if (task.isSuccessful()) {
                    // Sign in success, update UI with the signed-in user's information


                    Intent intent=new Intent(Login.this,navBar.class);
                    intent.putExtra("email",textemail);
                    user.setEmail(textemail);
                    SharedPreferences shrd=getSharedPreferences("parkNgo",MODE_PRIVATE);
                    SharedPreferences.Editor editor= shrd.edit();
                    editor.putString("email",textemail);
                    editor.apply();
                    //Toast.makeText(Login.this,shrd.getString("email","null"),Toast.LENGTH_SHORT).show();
                    Toast.makeText(Login.this, "Successfully Login", Toast.LENGTH_SHORT).show();
                    startActivity(intent);
                    finish();
                } else {
                    // If sign in fails, display a message to the user.
                    Toast.makeText(Login.this, " Login failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


}