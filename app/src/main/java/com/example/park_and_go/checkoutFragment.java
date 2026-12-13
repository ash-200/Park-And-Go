package com.example.park_and_go;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.example.param.Details;
import com.example.param.helper;
import com.example.param.user;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link checkoutFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class checkoutFragment extends Fragment {
    private TextView vno;
    private TextView in_time;
    private TextView out_time;
    private TextView amount;
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public checkoutFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment checkoutFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static checkoutFragment newInstance(String param1, String param2) {
        checkoutFragment fragment = new checkoutFragment();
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

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

       View view= inflater.inflate(R.layout.fragment_checkout, container, false);

        LoadingClass lc=new LoadingClass(getActivity());
        lc.startActivity();
        Handler handler=new Handler();
        handler.postDelayed(
                new Runnable() {
                    @Override
                    public void run() {
                        lc.dismiss();
                        shoeContent();
                    }

                },5000);

        vno = view.findViewById(R.id.vechileno_);
        in_time = view.findViewById(R.id.in_time);
        out_time = view.findViewById(R.id.out_time);
        amount = view.findViewById(R.id.amount);

       view.findViewById(R.id.pay).setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               Intent intent=new Intent(getActivity(),PayNow.class);
              // intent.putExtra("amount",'1');
               startActivity(intent);
           }
       });
       return view;
    }
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void shoeContent() {


        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        Toast.makeText(getActivity(), "success "+user.getEmail(), Toast.LENGTH_SHORT).show();
        String id[]= user.getEmail().split("@");

        DatabaseReference refernce = FirebaseDatabase.getInstance().getReference().child("user");

        DatabaseReference refernce1=refernce.child(id[0]);
        DatabaseReference refernce2=refernce1.child("pakingddetail");

        refernce2.addValueEventListener(new ValueEventListener() {


            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot data:snapshot.getChildren())
                {
                    //  Toast.makeText(getActivity(), "name", Toast.LENGTH_SHORT).show();
                    vno.setText(user.getVechile());
                    Details d=new Details();
                    d.addParkingDetails(snapshot.child("pakingId").getValue(String.class));
                    in_time.setText(snapshot.child("checkin").getValue(String.class));

                   out_time.setText(dtf.format(now).toString());


                    String fare=helper.findDifference(snapshot.child("checkin").getValue(String.class),dtf.format(now).toString(),user.getParkingrate());
                    //Toast.makeText(getActivity(), user.getParkingrate(), Toast.LENGTH_SHORT).show();
                    if(fare==null && !snapshot.child("checkin").getValue(String.class).equals("0"))
                        fare="80";
                    else if(fare==null && snapshot.child("checkin").getValue(String.class).equals("0"))
                        fare="0";

                    amount.setText(fare);
                    user.setAmount(fare);

                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("databse",error.getMessage());
            }
        });



    }

}