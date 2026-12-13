package com.example.park_and_go;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.param.user;
import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.style.Circle;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class vechileNo extends AppCompatActivity {
  private EditText vechile;
  private String textVechile;
  HashMap <String,Object>map=new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vechile_no);
        vechile=findViewById(R.id.vechile);
        textVechile=vechile.getText().toString().trim();
        ProgressBar progressBar = (ProgressBar)findViewById(R.id.spin_kit);
        Sprite doubleBounce = new Circle();
        progressBar.setIndeterminateDrawable(doubleBounce);
    }
    public void Register(View view)
    {
        if(!(vechile.getText().toString().isEmpty())) {

            user.setVechile(textVechile);
            map.put("email",user.getEmail());
            map.put("name",user.getName());
            map.put("phone",user.getPhone());
            map.put("vechile",vechile.getText().toString().trim());
            map.put("booking","false");
            map.put("parked","false");
            findViewById(R.id.verify).setVisibility(View.INVISIBLE);
            findViewById(R.id.spin_kit).setVisibility(View.VISIBLE);
             String email[]=user.getEmail().split("@");
             System.out.println(email[0]+" "+email[1]);

          FirebaseDatabase.getInstance().getReference().child("user").child(email[0]).setValue(map);


            HashMap<String,Object> map1=new HashMap<>();
            map1.put("pakingId","0");
            map1.put("amount","0");
            map1.put("checkin","0");
            map1.put("checkout","0");
            map1.put("vechileType","0");
            map1.put("slotno","0");
            String id[]= user.getEmail().split("@");
            FirebaseDatabase.getInstance().getReference().child("user").child(email[0]).child("pakingddetail").setValue(map1);

            Toast.makeText(vechileNo.this, "Vechile Number added Successfully"+user.getVechile(), Toast.LENGTH_SHORT).show();
            startActivity(new Intent(vechileNo.this,Login.class));
            finish();
        }
        else
        {
            Toast.makeText(vechileNo.this, "Pleases add Vechile Number", Toast.LENGTH_SHORT).show();

        }
    }
}