package com.example.park_and_go;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.param.Details;
import com.example.param.user;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;

public class EditProfile extends AppCompatActivity {
    private EditText textView2;
    private EditText editTextPhone;
    private EditText editTextTextPersonName2;
    ImageView imageView3;
    FirebaseAuth auth;
    String Email=user.getEmail();
    String email[]=Email.split("@");

    HashMap<String,Object> map1=new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);
        auth=FirebaseAuth.getInstance();
        textView2 = findViewById(R.id.textView2);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextTextPersonName2 = findViewById(R.id.editTextTextPersonName2);

        DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("user");

        DatabaseReference refernce2=refernce.child(email[0]);


       refernce2.addValueEventListener(new ValueEventListener() {

            public void onDataChange(@NonNull DataSnapshot snapshot) {

                textView2.setText( snapshot.child("name").getValue().toString());
                editTextPhone.setText(snapshot.child("phone").getValue().toString());
                editTextTextPersonName2.setText(snapshot.child("vechile").getValue().toString());
            }



           @Override
           public void onCancelled(@NonNull DatabaseError error) {

           }
    });
    }
           public void update(View view) {
               Details d=new Details();
               d.addUserDetail(email[0]);
        user.setName(textView2.getText().toString().trim());
        user.setPhone(editTextPhone.getText().toString().trim());
        user.setVechile(editTextTextPersonName2.getText().toString().trim());
        map1.put("name",user.getName());
        map1.put("phone",user.getPhone());
        map1.put("vechile",user.getVechile());
        FirebaseDatabase.getInstance().getReference().child("user").child(email[0]).updateChildren(map1);
        Toast.makeText(EditProfile.this,"Profile Updated",Toast.LENGTH_SHORT).show();
        onBackPressed();
    }

    public void editpic(View view) {

        auth.sendPasswordResetEmail(user.getEmail()).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if(task.isSuccessful()) {
                    Toast.makeText(EditProfile.this, "Check Your Mail", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(EditProfile.this,navBar.class));
                    finish();
                }
                else
                    Toast.makeText(EditProfile.this,"Error :"+task.getException().getMessage(),Toast.LENGTH_SHORT).show();

            }
        });
    }
}