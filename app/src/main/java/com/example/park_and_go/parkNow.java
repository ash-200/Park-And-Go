package com.example.park_and_go;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import com.example.param.Details;
import com.example.param.parking;
import com.example.param.user;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

public class parkNow extends AppCompatActivity {
   TextView text;
    private CheckBox checkBoxA, checkBoxB;
    public static String parkId="";
    private String vechile="";
    private LocalTime mydate;
    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_park_now);

        checkBoxA=(CheckBox) findViewById(R.id.checkBox2);
        checkBoxB=(CheckBox) findViewById(R.id.checkBox3);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();



        LoadingClass lc=new LoadingClass(parkNow.this);
        lc.startActivity();
        Handler handler=new Handler();
        handler.postDelayed(
                new Runnable() {
                    @Override
                    public void run() {
                        lc.dismiss();
                    }

                },5000);
        Details d=new Details();
        d.addParkingDetails(parking.getId());

        DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("parking");

        DatabaseReference refernce1=refernce.child(parking.getId());
        refernce1.addValueEventListener(new ValueEventListener() {

            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot data:snapshot.getChildren())
                {

                    TextView name =findViewById(R.id.name);
                    name.setText(snapshot.child("name").getValue().toString());

                    TextView add = findViewById(R.id.add);
                    add.setText(snapshot.child("address").getValue().toString());

                    TextView bikeslot = findViewById(R.id.bikesolt);
                    bikeslot.setText("Bike/Scooter Parking slot Available : " +snapshot.child("scooterslot").getValue().toString());

                    TextView carslot = findViewById(R.id.carslot);
                    carslot.setText("Bike/Scooter Parking slot Avaliable : " +snapshot.child("carslot").getValue().toString());


                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        findViewById(R.id.book).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String email[]= user.getEmail().split("@");

                HashMap<String,Object> map1=new HashMap<>();
                HashMap<String,Object> map=new HashMap<>();
                map.put("booking","true");
                map.put("parked","true");
                map1.put("pakingId",parking.getId());
                map1.put("amount","80");
                map1.put("checkin",dtf.format(now).toString());
                user.setVechile(vechile);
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
                        Toast.makeText(parkNow.this,"All Stot if Filled for"+vechile,Toast.LENGTH_SHORT);
                        startActivity(new Intent(parkNow.this,ScannerFragment.class));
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
                        Toast.makeText(parkNow.this,"All Stot if Filled for"+vechile,Toast.LENGTH_SHORT);
                        startActivity(new Intent(parkNow.this,ScannerFragment.class));
                    }
                    parking.setSlotbike(String.valueOf(slot));
                    map2.put("scooterslot",String.valueOf(slot)) ;
                    Toast.makeText(parkNow.this,parking.getSlotcar(),Toast.LENGTH_SHORT);
                    // Log.d("park",parking.getSlotbike());
                    FirebaseDatabase.getInstance().getReference().child("user").child(email[0]).updateChildren(map);
                    FirebaseDatabase.getInstance().getReference().child("parking").child(parking.getId()).updateChildren(map2);

                }
                else {

                    Toast.makeText(parkNow.this,"Please Select Vechile Type",Toast.LENGTH_SHORT);
                }
                user.setParked(true);

                FirebaseDatabase.getInstance().getReference().child("user").child(email[0]).child("pakingddetail").updateChildren(map1);
                Toast.makeText(parkNow.this,"Parking Slot Is Booked for "+vechile,Toast.LENGTH_SHORT).show();
                vechile="";
                startActivity(new Intent(parkNow.this,GetParkingId.class));
                finish();

            }
        });


    }
    public void car(View view)
    {

        vechile="car";
        Toast.makeText(parkNow.this,vechile+" Slot Selected"+vechile,Toast.LENGTH_SHORT).show();
   user.vTypel=true;
        user.setVechile("car");
        checkBoxB.setChecked(false);

    }
    public void bike(View view)
    {
        user.vTypel=false;
        vechile="bike or Scooter";
        Toast.makeText(parkNow.this,vechile+" Slot Selected",Toast.LENGTH_SHORT).show();
        user.setVechile("bike or Scooter");
        checkBoxA.setChecked(false);
    }
}