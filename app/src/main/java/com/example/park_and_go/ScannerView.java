package com.example.park_and_go;

import android.Manifest;
import android.content.Intent;
import android.os.Bundle;
import android.os.Vibrator;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.param.parking;
import com.example.param.user;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionDeniedResponse;
import com.karumi.dexter.listener.PermissionGrantedResponse;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.single.PermissionListener;

import me.dm7.barcodescanner.zxing.ZXingScannerView;


public class ScannerView extends AppCompatActivity implements ZXingScannerView.ResultHandler   {
    Button scanBtn;
    TextView messageText, messageFormat;
    private ZXingScannerView scannerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanner_view);
        // referencing and initializing
        // the button and textviews

        scanBtn = findViewById(R.id.scanBtn);
        messageText = findViewById(R.id.textContent);
        messageFormat = findViewById(R.id.textFormat);

        scannerView=new ZXingScannerView(this);
        setContentView(scannerView);
        Dexter.withContext(getApplicationContext())
                .withPermission(Manifest.permission.CAMERA)
                .withListener(new PermissionListener() {
                    @Override
                    public void onPermissionGranted(PermissionGrantedResponse permissionGrantedResponse) {
                        scannerView.startCamera();

                    }

                    @Override
                    public void onPermissionDenied(PermissionDeniedResponse permissionDeniedResponse) {

                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(PermissionRequest permissionRequest, PermissionToken permissionToken) {
                        permissionToken.continuePermissionRequest();
                    }
                }).check();
    }



    @Override
    public void handleResult(com.google.zxing.Result rawResult) {
        Vibrator vibrator;
        vibrator=(Vibrator) getSystemService(VIBRATOR_SERVICE);
        vibrator.vibrate(500);
      //ScannerFragment.scantext.setText(rawResult.getText());
        Toast.makeText(ScannerView.this, "QR Code Scan Succefully!", Toast.LENGTH_SHORT).show();

        //intent.putExtra("id",rawResult.getText().toString().trim());
        parking.setId(rawResult.getText().toString().trim());
        Intent intent;
        if(user.getParked().equals("true")) {
            Toast.makeText(ScannerView.this, "Vechile allready booked", Toast.LENGTH_SHORT).show();
            intent = new Intent(ScannerView.this,GetParkingId.class);
        }
        else
            intent = new Intent(ScannerView.this,parkNow.class);
        startActivity(intent);
        finish();


        onBackPressed();
    }

    @Override
    public void onPause()
    {
        super.onPause();
        scannerView.stopCamera();
    }

    @Override
    public void onResume()
    {
        super.onResume();
        scannerView.setResultHandler(this);
        scannerView.startCamera();
    }
}
