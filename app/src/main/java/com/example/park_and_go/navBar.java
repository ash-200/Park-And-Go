package com.example.park_and_go;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class navBar extends AppCompatActivity {

    BottomNavigationView bottom_navigation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nav_bar);
        bottom_navigation=findViewById(R.id.bottom_navigation);
        getSupportFragmentManager().beginTransaction().replace(R.id.nav_content,new HomeFragment()).commit();
        bottom_navigation.setSelectedItemId(R.id.home_content);
        bottom_navigation.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment fragment=null;
                Intent intent;
                switch (item.getItemId())
                {
                    case R.id.home:
                        Toast.makeText(navBar.this,"home",Toast.LENGTH_SHORT).show();
                        fragment=new HomeFragment();
//                       intent=new Intent(MainActivity.this,HomeActivity.class);
//                       startActivity(intent);
                        break;

                    case R.id.profile:
                        Toast.makeText(navBar.this,"profile",Toast.LENGTH_SHORT).show();
                        fragment =new ProfileFragment();
                        break;

                    case R.id.scanner:
                        Toast.makeText(navBar.this,"scanner",Toast.LENGTH_SHORT).show();
                        fragment =new ScannerFragment();
                        break;

                    case R.id.checkout:
                        Toast.makeText(navBar.this,"checkout",Toast.LENGTH_SHORT).show();
                        fragment=new checkoutFragment();
                        break;
                }
                getSupportFragmentManager().beginTransaction().replace(R.id.nav_content,fragment).commit();
                return true;
            }
        });
    }
    public  String Email()
    {
        SharedPreferences getShared=getSharedPreferences("parkNgo", Context.MODE_PRIVATE);
        Toast.makeText(navBar.this,getShared.getString("email","ashishk@200088"),Toast.LENGTH_SHORT).show();
        return getShared.getString("email","ashishk@200088");
    }
}

