package com.example.park_and_go;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.example.param.user;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthProvider;


public class Register extends AppCompatActivity {
    private EditText email;
    private EditText pass;
    private EditText name;
    private FirebaseAuth auth;
   private String textEmail;
   private  String textname;
    private PhoneAuthProvider.OnVerificationStateChangedCallbacks mCallbacks;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        email=  findViewById(R.id.email);
        pass=findViewById(R.id.pass);
       name=findViewById(R.id.name);
        auth=FirebaseAuth.getInstance();
        CardView c1=findViewById(R.id.cardView2);
        c1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            register();
            }
        });

    }
    public void login(View view)
    {
        Intent intent= new Intent(Register.this,Login.class);
        startActivity(intent);
    }


    public void register()
    {
         textEmail=email.getText().toString();
        String textPass=pass.getText().toString();
         textname=name.getText().toString();

        if(TextUtils.isEmpty(textPass)||TextUtils.isEmpty(textEmail))
            Toast.makeText(Register.this, "Empty credenstials!", Toast.LENGTH_SHORT).show();
        else if(textPass.length()<6)
            Toast.makeText(Register.this, "Password is to short!", Toast.LENGTH_SHORT).show();
        else
            resitrerUser(textEmail,textPass);


//        Intent intent= new Intent(Register.this,numberVerfication.class);
//        startActivity(intent);
    }

    private void resitrerUser(String textEmail, String textPass) {


        auth.createUserWithEmailAndPassword(textEmail,textPass).addOnCompleteListener(Register.this,new OnCompleteListener<AuthResult>() {
             @Override
             public void onComplete(@NonNull Task<AuthResult> task) {
                 if(task.isSuccessful()) {
                   user.setName(textname);
                   user.setEmail(textEmail);
                     Intent intent=new Intent(Register.this,numberVerfication.class);
                     intent.putExtra("email",textEmail);
                     intent.putExtra("name",textname);
                     startActivity(intent);
                     finish();
                 }
                 else
                     Toast.makeText(Register.this, "Registration falied!", Toast.LENGTH_SHORT).show();

             }
         });
    }

}