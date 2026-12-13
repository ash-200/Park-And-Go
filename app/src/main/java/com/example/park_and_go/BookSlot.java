package com.example.park_and_go;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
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

public class BookSlot extends AppCompatActivity {
    private CheckBox checkBoxA, checkBoxB;
   public static String parkId="";
   private String vechile="";
    ImageView img;
    private String ScooterPrice,CarPrice;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_slot);
        img=findViewById(R.id.imageView1);
       TextView name= findViewById(R.id.name);
       name.setText(parking.getName());
      // TextView add=findViewById(R.id.add);
//       add.setText(parking.getAddress());
       checkBoxA=(CheckBox) findViewById(R.id.checkBox2);
        checkBoxB=(CheckBox) findViewById(R.id.checkBox3);
      Toast.makeText(BookSlot.this,"parid",Toast.LENGTH_SHORT);
      getValuePrice();
        Log.d("name",parkId);
        Toast.makeText(BookSlot.this, user.getName()+" "+ parking.getAddress(), Toast.LENGTH_SHORT).show();
        findViewById(R.id.book).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences getShared=getSharedPreferences("parkNgo", Context.MODE_PRIVATE);
               // Toast.makeText(getActivity(),getShared.getString("email","ashishk@200088"),Toast.LENGTH_SHORT).show();
                String Email=getShared.getString("email","ashishk@200088");
                String email[]=Email.split("@");

                HashMap<String,Object> map1=new HashMap<>();
                HashMap<String,Object> map=new HashMap<>();
                map.put("booking","true");

                map1.put("pakingId",parking.getId());
                map1.put("amount","80");

                if(vechile.equals("car"))
                {
                    HashMap<String,Object> map2=new HashMap<>();
                    map1.put("vechileType", vechile);
                    int slot=new Integer(parking.getSlotcar())-1;
                    parking.setSlotcar(String.valueOf(slot));
                    map2.put("carslot",String.valueOf(slot)) ;
                    if(slot<0)
                    {
                        slot=0;
                        Toast.makeText(BookSlot.this,"All Stot if Filled for"+vechile,Toast.LENGTH_SHORT);
                        startActivity(new Intent(BookSlot.this,navBar.class));
                    }
                    //Toast.makeText(BookSlot.this,parking.getSlotcar(),Toast.LENGTH_SHORT);
                    System.out.println("slot"+slot);
                    FirebaseDatabase.getInstance().getReference().child("user").child(email[0]).updateChildren(map);
                    FirebaseDatabase.getInstance().getReference().child("parking").child(parking.getId()).updateChildren(map2);
                }
                else if(vechile.equals("bike or Scooter"))
                {
                    HashMap<String,Object> map2=new HashMap<>();
                    map1.put("vechileType", vechile);
                    int slot=new Integer(parking.getSlotbike());
                    slot-=1;
                    if(slot<0)
                    {
                        slot=0;
                        Toast.makeText(BookSlot.this,"All Stot if Filled for"+vechile,Toast.LENGTH_SHORT);
                        startActivity(new Intent(BookSlot.this,navBar.class));
                    }
                    parking.setSlotbike(String.valueOf(slot));
                    map2.put("scooterslot",String.valueOf(slot)) ;
                    Toast.makeText(BookSlot.this,parking.getSlotcar(),Toast.LENGTH_SHORT);
                   // Log.d("park",parking.getSlotbike());
                    FirebaseDatabase.getInstance().getReference().child("user").child(email[0]).updateChildren(map);
                    FirebaseDatabase.getInstance().getReference().child("parking").child(parking.getId()).updateChildren(map2);

                }
                else {

                        Toast.makeText(BookSlot.this,"Please Select Vechile Type",Toast.LENGTH_SHORT);
                }
                user.setBooking("true");

                FirebaseDatabase.getInstance().getReference().child("user").child(email[0]).child("pakingddetail").updateChildren(map1);
                Toast.makeText(BookSlot.this,"Parking Slot Is Booked for "+vechile,Toast.LENGTH_SHORT);
                vechile="";
                startActivity(new Intent(BookSlot.this,navBar.class));

            }
        });
    }

    private void getValuePrice() {

        DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("parking");

        DatabaseReference refernce1=refernce.child(parking.getId());
        refernce1.addValueEventListener(new ValueEventListener() {

            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot data : snapshot.getChildren()) {


                    ScooterPrice=snapshot.child("scooterprice").getValue().toString();

                    CarPrice=snapshot.child("carprice").getValue().toString();

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

    //    public void car(View view)
//    {
//         checkBoxB.setChecked(false);
//         vechile="car";
//
//    }
//    public void bike(View view)
//    {
//        checkBoxA.setChecked(false);
//       vechile="bike or Scooter";
//    }
    public void car(View view)
    {
        TextView textView13 = findViewById(R.id.textView13);
        textView13.setText(CarPrice+" Rs/hr");
        img.setImageResource(R.drawable.image1);
        checkBoxB.setChecked(false);
        vechile="car";
        TextView t=findViewById(R.id.name);
        t.setTextColor(getResources().getColor(R.color.white));
    }
    public void bike(View view)
    {
        TextView t=findViewById(R.id.name);
        t.setTextColor(getResources().getColor(R.color.black));
        TextView textView13=findViewById(R.id.textView13);
        img.setImageResource(R.drawable.scooter);
        textView13.setText(ScooterPrice+" Rs/hr");
        checkBoxA.setChecked(false);
        vechile="bike or Scooter";
    }
    public void back(View view)
    {
        onBackPressed();
    }


}