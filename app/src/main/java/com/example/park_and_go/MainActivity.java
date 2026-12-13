package com.example.park_and_go;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.param.user;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    BottomNavigationView bottom_navigation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }
    public void login(View view)
    {

        user.setEmail("ashishk200088@gmail.com");
        Intent intent=new Intent(MainActivity.this,Login.class);
                      startActivity(intent);
                      finish();
    }
  public void register(View view)
    {
       Intent intent=new Intent(MainActivity.this,Register.class);
                      startActivity(intent);

    }
}