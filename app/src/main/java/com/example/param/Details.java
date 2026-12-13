package com.example.param;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Details {
    public void addUserDetail(String id) {

        DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("user");

        DatabaseReference refernce1=refernce.child(id);

        refernce1.addValueEventListener(new ValueEventListener() {


            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot data:snapshot.getChildren())
                {
                    //  Toast.makeText(getActivity(), "name", Toast.LENGTH_SHORT).show();
                   user.setName(snapshot.child("name").getValue(String.class));
                   user.setEmail(snapshot.child("email").getValue(String.class));
                   user.setVechile(snapshot.child("vechile").getValue(String.class));
                   user.setPhone(snapshot.child("phone").getValue(String.class));
                   if(snapshot.child("booking").getValue(String.class).equals("true"))
                      user.setParked(true);
                   else if(snapshot.child("booking").getValue(String.class).equals("false"))
                       user.setParked(false);
                    Log.d("TAG", user.getName());

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("databse",error.getMessage());
            }
        });

    }
    public void addParkingDetails(String id)
    {
        DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("parking");

        DatabaseReference refernce1=refernce.child(id);

        refernce1.addValueEventListener(new ValueEventListener() {


            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot data:snapshot.getChildren())
                {
                    //  Toast.makeText(getActivity(), "name", Toast.LENGTH_SHORT).show();
                    parking.setAddress(snapshot.child("address").getValue(String.class));
                    parking.setName(snapshot.child("name").getValue(String.class));
                    parking.setSlotcar(snapshot.child("carslot").getValue().toString());
                    parking.setSlotbike(snapshot.child("scooterslot").getValue().toString());
                    parking.setBikePrice(snapshot.child("scooterPrice").getValue(String.class));
                    parking.setSpcebike(snapshot.child("spacescooter").getValue(String.class));
                    parking.setSpacecar(snapshot.child("spacecar").getValue(String.class));


                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("databse",error.getMessage());
            }
        });
    }
    public void Parkingcredemcial(String id)
    {

    }

}
