package com.example.park_and_go;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.param.user;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;

public class payment_successful extends AppCompatActivity {
   String email= user.getEmail();
   //String email="rahul@gmail.com";
    String id[]= email.split("@");
    String vid;
    int a;
    String  vechileType;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_successful);



        Toast.makeText(payment_successful.this, id[0],Toast.LENGTH_SHORT).show();
      try {
          DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("user");

          DatabaseReference refernce1 = refernce.child(id[0]);
          DatabaseReference refernce2 = refernce1.child("pakingddetail");

          refernce2.addValueEventListener(new ValueEventListener() {

              public void onDataChange(@NonNull DataSnapshot snapshot) {
                  String slotno = snapshot.child("slotno").getValue().toString().trim();

                  System.out.println(slotno);

                  a = Integer.parseInt(slotno.substring(1));
                  vechileType = snapshot.child("vechileType").getValue().toString();
                  vid = snapshot.child("pakingId").getValue().toString();

                  System.out.println(a + "--" + vechileType + "--" + vid);
                  updateParking(snapshot.child("pakingId").getValue().toString(), snapshot.child("vechileType").getValue().toString(), Integer.parseInt(slotno.substring(1)));

              }

              @Override
              public void onCancelled(@NonNull DatabaseError error) {

              }
          });


          findViewById(R.id.done).setOnClickListener(new View.OnClickListener() {
              @Override
              public void onClick(View view) {
                  checkout();
                  startActivity(new Intent(payment_successful.this, navBar.class));
                  finish();
              }
          });
      }
      catch (Exception e)
      {
          System.out.println(e.getMessage());
      }

    }
    private void checkout() {
        HashMap<String,Object> map=new HashMap<>();
        map.put("booking","false");
        map.put("parked","false");

        FirebaseDatabase.getInstance().getReference().child("user").child(id[0]).updateChildren(map);

        HashMap<String,Object> map2=new HashMap<>();
        map2.put("amount","0");
        map2.put("pakingId","0");
        map2.put("slotno","0");
        map2.put("slotno","0");
        map2.put("vechileType","0");
        map2.put("checkin","0");

        FirebaseDatabase.getInstance().getReference().child("user").child(id[0]).child("pakingddetail").updateChildren(map2);
        Toast.makeText(payment_successful.this, "Data Updated", Toast.LENGTH_SHORT).show();

    }
    private void updateParking(String vid,String vechileType,int a)
    {
        HashMap<String,Object> map2=new HashMap<>();
        final Boolean[] flag = {true};
        Toast.makeText(payment_successful.this, "slot " + a + " " + vechileType + " " + vid, Toast.LENGTH_SHORT).show();

        DatabaseReference refernce4 = FirebaseDatabase.getInstance().getReference().child("parking");

        DatabaseReference refernce3=refernce4.child(vid);
        refernce3.addValueEventListener(new ValueEventListener() {

            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Toast.makeText(payment_successful.this,"new",Toast.LENGTH_SHORT).show();

                String arr;
                if(vechileType.equals("car")) {

                    arr = snapshot.child("spacecar").getValue().toString();
                    arr = arr.substring(0, a) + '0'
                            + arr.substring(a + 1);
                    int b=Integer.parseInt(snapshot.child("carslot").getValue().toString().trim())+1;
                    Toast.makeText(payment_successful.this,"new slot car"+arr,Toast.LENGTH_SHORT).show();

                    Toast.makeText(payment_successful.this, "slotNoUpated "+String.valueOf(b), Toast.LENGTH_SHORT).show();



                    map2.put("spacecar",arr);
                    map2.put("carslot",String.valueOf(b));
                    if(flag[0] ==true) {
                        FirebaseDatabase.getInstance().getReference().child("parking").child(vid).updateChildren(map2);
                        flag[0] =false;
                    }

                }
                else if(vechileType.equals("bike or Scooter")){
                    arr = snapshot.child("spacescooter").getValue().toString();
                    arr = arr.substring(0, a) + '0'
                            + arr.substring(a + 1);
                    Toast.makeText(payment_successful.this,"new slot boke"+arr,Toast.LENGTH_SHORT).show();
                    int b=Integer.parseInt(snapshot.child("scooterslot").getValue().toString().trim())+1;


                    HashMap<String,Object> map2=new HashMap<>();
                    map2.put("spacescooter",arr);
                    map2.put("scooterslot",String.valueOf(b));
                    if(flag[0] ==true) {
                        FirebaseDatabase.getInstance().getReference().child("parking").child(vid).updateChildren(map2);
                        flag[0] =false;
                    }

                }


            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
      }
}