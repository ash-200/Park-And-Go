package com.example.park_and_go;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.park_and_go.databinding.ActivityOtpverificationBinding;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;

public class Otpverification extends AppCompatActivity {
  private String verfication;
  private ActivityOtpverificationBinding binding;
  private OTPReciver otpreciver;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otpverification);
        TextView num=findViewById(R.id.phonenumber);
        num.setText("+91 "+getIntent().getStringExtra("phone"));
        verfication=getIntent().getStringExtra("verification");
        editTextChange();
//        findViewById(R.id.pb1).setVisibility(View.VISIBLE);
//        findViewById(R.id.verfiy).setVisibility(View.INVISIBLE);
//       autoOtpReciver();

    }

    private void autoOtpReciver() {
        otpreciver=new OTPReciver();
        this.registerReceiver(otpreciver,new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION));
        otpreciver.intitListener(new OTPReciver.OtpReceiverListener() {
            @Override
            public void nonOtpSuccess(String otp) {
                int o1=Character.getNumericValue(otp.charAt(0));
                int o2=Character.getNumericValue(otp.charAt(1));
                int o3=Character.getNumericValue(otp.charAt(2));
                int o4=Character.getNumericValue(otp.charAt(3));
                int o5=Character.getNumericValue(otp.charAt(4));
                int o6=Character.getNumericValue(otp.charAt(5));
                binding.Phone.setText(String.valueOf(01));
                binding.number2.setText(String.valueOf(02));
                binding.number3.setText(String.valueOf(03));
                binding.number4.setText(String.valueOf(04));
                binding.number5.setText(String.valueOf(05));
                binding.number6.setText(String.valueOf(06));

            }

            @Override
            public void onOtpTimeout() {
                Toast.makeText(Otpverification.this,"Something went wrong!",Toast.LENGTH_SHORT).show();
            }
        });
    }


    public void verfiy(View view)
    {
        findViewById(R.id.pb1).setVisibility(View.VISIBLE);
        findViewById(R.id.verify).setVisibility(View.INVISIBLE);
        EditText number1=findViewById(R.id.Phone);
        EditText number2=findViewById(R.id.number2);
        EditText number3=findViewById(R.id.number3);
        EditText number4=findViewById(R.id.number4);
        EditText number5=findViewById(R.id.number5);
        EditText number6=findViewById(R.id.number6);
        if(number1.getText().toString().trim().isEmpty()||number2.getText().toString().trim().isEmpty()||
                number3.getText().toString().trim().isEmpty()||number4.getText().toString().trim().isEmpty()||
                number5.getText().toString().trim().isEmpty()||number6.getText().toString().trim().isEmpty())
            Toast.makeText(Otpverification.this, "OTP Is Not Valid", Toast.LENGTH_SHORT).show();
        else
        {
            if(verfication!=null)
            {
                String code=number1.getText().toString().trim()+number2.getText().toString().trim()
                        +number3.getText().toString().trim()+number4.getText().toString().trim()+
                        number5.getText().toString().trim()+number6.getText().toString().trim();
                PhoneAuthCredential credential = PhoneAuthProvider.getCredential(verfication, code);
                FirebaseAuth.getInstance().signInWithCredential(credential).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful())
                        {
                            Toast.makeText(Otpverification.this, "Sucesssfull ", Toast.LENGTH_SHORT).show();
                            findViewById(R.id.pb1).setVisibility(View.VISIBLE);
                            findViewById(R.id.verify).setVisibility(View.INVISIBLE);
                            Intent intent=new Intent(Otpverification.this,vechileNo.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK|Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                        }
                        else
                        {
                            Toast.makeText(Otpverification.this, "login fail", Toast.LENGTH_SHORT).show();
                            findViewById(R.id.pb1).setVisibility(View.GONE);
                            findViewById(R.id.verify).setVisibility(View.VISIBLE);
                            Toast.makeText(Otpverification.this, "OTP is Invalid", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }

        }

    }
    private void editTextChange() {
        EditText num1=findViewById(R.id.Phone);
        num1.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                  findViewById(R.id.number2).requestFocus();
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        EditText num2=findViewById(R.id.number2);
        num2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                findViewById(R.id.number3).requestFocus();
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });
        EditText num3=findViewById(R.id.number3);
        num3.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                findViewById(R.id.number4).requestFocus();
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });
        EditText num4=findViewById(R.id.number4);
        num4.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                findViewById(R.id.number5).requestFocus();
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        EditText num5=findViewById(R.id.number5);
        num5.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                findViewById(R.id.number6).requestFocus();
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });



    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(otpreciver!=null)
        {
            unregisterReceiver(otpreciver);
        }
    }
}