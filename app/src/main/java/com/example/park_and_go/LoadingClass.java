package com.example.park_and_go;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.LayoutInflater;

public class LoadingClass {
    Activity act;
    AlertDialog al;
    LoadingClass(Activity myactiviy)
    {
        act=myactiviy;
    }
    void startActivity(){
        AlertDialog.Builder builder=new AlertDialog.Builder(act);
        LayoutInflater inflater=act.getLayoutInflater();
        builder.setView(inflater.inflate(R.layout.activity_custom_layout,null));
        builder.setCancelable(false);
        al=builder.create();
        al.show();


    }
    void dismiss()
    {
        al.dismiss();
    }
}
