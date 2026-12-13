package com.example.park_and_go;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.param.parking;
import com.example.param.user;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;

public class GetParkingId extends AppCompatActivity {
    String slot,slotno;
    HashMap<String,Object> map2=new HashMap<>();
    HashMap<String,Object> map=new HashMap<>();

    String email[]=user.getEmail().split("@");
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_get_parking_id);

        DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("parking");

        DatabaseReference refernce1=refernce.child(parking.getId());
        refernce1.addValueEventListener(new ValueEventListener() {

            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Toast.makeText(GetParkingId.this,user.getVechile()+" Slot Selected",Toast.LENGTH_SHORT).show();

               char x='A';
               String vechileType=user.getVechile().toString();


                    if(user.vTypel) {
                        slot = snapshot.child("spacecar").getValue().toString();
                        Toast.makeText(GetParkingId.this,slot,Toast.LENGTH_SHORT).show();
                        int index=slot.indexOf('0');
                        slot = slot.substring(0, index) + '1'
                                + slot.substring(index + 1);
                      map2.put("spacecar",slot);
                        slotno="C"+String.valueOf(index);

                    }
                    else if(!user.vTypel){
                        slot = snapshot.child("spacescooter").getValue().toString();
                        Toast.makeText(GetParkingId.this,slot,Toast.LENGTH_SHORT).show();
                        int index=slot.indexOf('0');
                        slot = slot.substring(0, index) + '1'
                                + slot.substring(index + 1);
                        map2.put("spacescooter",slot);
                        slotno="B"+String.valueOf(index);
                    }

                    TextView s=findViewById(R.id.slotno);
                    s.setText(slotno);



            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        findViewById(R.id.ok).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                map.put("slotno",slotno);
                FirebaseDatabase.getInstance().getReference().child("user").child(email[0]).child("pakingddetail").updateChildren(map);
                FirebaseDatabase.getInstance().getReference().child("parking").child(parking.getId()).updateChildren(map2);
                  startActivity(new Intent(GetParkingId.this,navBar.class));
                  finish();
            }
        });
    }
}