package com.example.park_and_go;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.example.param.user;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.FirebaseTooManyRequestsException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;

import java.util.concurrent.TimeUnit;

public class numberVerfication extends AppCompatActivity {
    private String textPhone;
    private EditText phone;
    private FirebaseAuth auth;
    private PhoneAuthProvider.OnVerificationStateChangedCallbacks mCallbacks;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //findViewById(R.id.pb1).setVisibility(View.GONE);
        setContentView(R.layout.activity_number_verfication);


   } public void Register(View view)
    {
        phone=findViewById(R.id.Phone);
        auth= FirebaseAuth.getInstance();
        textPhone=phone.getText().toString();
        if(textPhone.length()<10)
            Toast.makeText(numberVerfication.this, "Invalid Phone Number", Toast.LENGTH_SHORT).show();
        else
            resitrerUser(textPhone);
    }
    private void resitrerUser(String Phone) {
        findViewById(R.id.pb1).setVisibility(View.VISIBLE);
        findViewById(R.id.verify).setVisibility(View.INVISIBLE);
        mCallbacks = new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

            @Override
            public void onVerificationCompleted(PhoneAuthCredential credential) {
            signInWithPhoneAuthCredential(credential);
            }

            @Override
            public void onVerificationFailed(FirebaseException e) {
                findViewById(R.id.pb1).setVisibility(View.GONE);
                findViewById(R.id.verify).setVisibility(View.VISIBLE);
                Toast.makeText(numberVerfication.this,"Welcome"+getIntent().getStringExtra("name").toString(),Toast.LENGTH_SHORT);
                Toast.makeText(numberVerfication .this, e.getMessage(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCodeSent(@NonNull String verificationId,
                                   @NonNull PhoneAuthProvider.ForceResendingToken token) {
                Toast.makeText(numberVerfication .this, "Verifing", Toast.LENGTH_SHORT).show();
                findViewById(R.id.pb1).setVisibility(View.GONE);
                findViewById(R.id.verify).setVisibility(View.INVISIBLE);
                user.setPhone(textPhone);
                Intent intent=new Intent(numberVerfication.this,Otpverification.class);
                intent.putExtra("phone",textPhone);
                intent.putExtra("name",getIntent().getStringExtra("name"));
                intent.putExtra("email",getIntent().getStringExtra("email"));
                intent.putExtra("verification",verificationId);
                Toast.makeText(numberVerfication.this, verificationId, Toast.LENGTH_SHORT).show();
                startActivity(intent);
            }
        };

     String PhoneNo="+91 "+textPhone.trim();
        Toast.makeText(numberVerfication.this, PhoneNo, Toast.LENGTH_SHORT).show();

        PhoneAuthProvider.getInstance().verifyPhoneNumber(
                PhoneNo,
                60,
                TimeUnit.SECONDS,
                this,
                mCallbacks
        );

    }
    private void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        auth.signInWithCredential(credential)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {

                            Toast.makeText(numberVerfication.this, "Register User Succesfull", Toast.LENGTH_SHORT).show();


                        } else {

                            Toast.makeText(numberVerfication.this, " un Register User Succesfull", Toast.LENGTH_SHORT).show();

                        }
                    }
                });
    }

}