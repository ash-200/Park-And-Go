package com.example.park_and_go;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.param.Details;
import com.example.param.parking;
import com.example.param.user;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HomeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HomeFragment extends Fragment {
  private Button btn;
  private boolean flag=true;

    DatabaseReference refernce2;
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public HomeFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment HomeFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static HomeFragment newInstance(String param1, String param2) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);

        }
    }
    Activity activity = getActivity();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        SharedPreferences getShared=getActivity().getSharedPreferences("parkNgo", Context.MODE_PRIVATE);
        Toast.makeText(getActivity(),getShared.getString("email","ashishk@200088"),Toast.LENGTH_SHORT).show();
        String email=getShared.getString("email","ashishk@200088");
        user.setEmail(email);
        user.setBooking("false");
        user.setParked(false);
        String id[]= email.split("@");
        LoadingClass lc=new LoadingClass(getActivity());
        lc.startActivity();
        Details d=new Details();
        d.addUserDetail(id[0]);
        Handler handler=new Handler();
        handler.postDelayed(
                new Runnable() {
                    @Override
                    public void run() {
                        lc.dismiss();
                    }

                },5000);

        // Inflate the layout for this fragment

       View view=inflater.inflate(R.layout.fragment_home2, container, false);

        DatabaseReference refernce3 = FirebaseDatabase.getInstance().getReference().child("user");

        refernce2=refernce3.child(id[0]);


        refernce2.addValueEventListener(new ValueEventListener() {

            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot data:snapshot.getChildren())
                {


                    if(snapshot.child("booking").getValue().toString().equals("true"))
                    {
                        adddetailsofParked(id[0]);
                        flag=false;
                        user.setBooking("true");

                    }
                    if(snapshot.child("parked").getValue().toString().equals("true"))
                    {

                        user.setParked(true);

                    }


                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });




        DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("parking");

        DatabaseReference refernce1=refernce.child("1001");
        refernce1.addValueEventListener(new ValueEventListener() {

            public void onDataChange(@NonNull DataSnapshot snapshot) {
            for (DataSnapshot data:snapshot.getChildren())
            {

                TextView car = view.findViewById(R.id.car1);
                car.setText("Car Parking: " +snapshot.child("carslot").getValue().toString());

                TextView bike = view.findViewById(R.id.bike1);
                bike.setText("Bike/Scooter Parking: " +snapshot.child("scooterslot").getValue().toString());

            }
        }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
            });

        DatabaseReference refernce2=refernce.child("1002");
        refernce2.addValueEventListener(new ValueEventListener() {

            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot data:snapshot.getChildren())
                {


                    TextView car = view.findViewById(R.id.car2);
                    car.setText("Car Parking: " +snapshot.child("carslot").getValue().toString());

                    TextView bike = view.findViewById(R.id.bike2);
                    bike.setText("Bike/Scooter Parking: " +snapshot.child("scooterslot").getValue().toString());

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });



         view.findViewById(R.id.card1).setOnClickListener(new View.OnClickListener() {
                                                              @Override
                                                              public void onClick(View view) {
                                                                  if(flag) {
                                                                      Intent intent = new Intent(getActivity(), BookSlot.class);
                                                                      BookSlot.parkId = "1001";
                                                                      parking.setId("1001");
                                                                      d.addParkingDetails("1001");
                                                                      intent.putExtra("parkid", "1001");
                                                                      d.addParkingDetails("1001");

                                                                      startActivity(intent);
                                                                  }
                                                                  else
                                                                      Toast.makeText(getActivity(),user.getName()+" Vechile all ready parked",Toast.LENGTH_SHORT).show();
                                                              }
                                                          }
         );

         view.findViewById(R.id.card2).setOnClickListener(new View.OnClickListener() {
                                                              @Override
                                                              public void onClick(View view) {
                                                                  if(flag) {
                                                                      Intent intent = new Intent(getActivity(), BookSlot.class);
                                                                      intent.putExtra("parkId", "1002");
                                                                      d.addParkingDetails("1002");
                                                                      parking.setId("1002");

                                                                      startActivity(intent);
                                                                  }
                                                                  else
                                                                      Toast.makeText(getActivity(),user.getName()+" Vechile all ready parked",Toast.LENGTH_SHORT).show();


                                                              }
                                                          }
         );


        return view ;
    }

    private void adddetailsofParked(String id) {
        //change data;
        final String[] pakingid = new String[1];
        final String[] vechileid = new String[1];
        DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("user");

        DatabaseReference refernce1=refernce.child(id);
        DatabaseReference refernce2=refernce1.child("pakingddetail");

        refernce2.addValueEventListener(new ValueEventListener() {


            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                   pakingid[0] =snapshot.child("pakingId").getValue().toString();
                   vechileid[0] =snapshot.child("vechileType").getValue().toString();
                    DatabaseReference refernce4 = FirebaseDatabase.getInstance().getReference().child("parking");

                    DatabaseReference refernce5=refernce4.child(pakingid[0]);
                    refernce5.addValueEventListener(new ValueEventListener() {

                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            for (DataSnapshot data:snapshot.getChildren())
                            {
                                if(vechileid[0].equals("car"))
                                    user.setParkingrate(snapshot.child("carprice").getValue().toString());
                                else if(vechileid[0].equals("bike or Scooter"))
                                    user.setParkingrate(snapshot.child("scooterprice").getValue().toString());
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });



            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("databse",error.getMessage());
            }
        });


    }



}