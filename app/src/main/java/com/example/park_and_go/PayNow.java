package com.example.park_and_go;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.param.user;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;

import org.json.JSONObject;

public class PayNow extends AppCompatActivity implements PaymentResultListener {

    String slot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pay_now);
        startPayment();


       // Toast.makeText(PayNow.this,amount,Toast.LENGTH_SHORT).show();
    }
    public void startPayment()
    {

        /**
         * Instantiate Checkout
         */
        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_hPITYysPIR3qxd");

        /**
         * Set your logo here
         */
        checkout.setImage(R.drawable.logo);

        /**
         * Reference to current activity
         */
        final Activity activity = this;

        /**
         * Pass your payment options to the Razorpay Checkout as a JSONObject
         */
        try {
            JSONObject options = new JSONObject();

            options.put("name", "park->And->Go");
            options.put("description", "Reference No. #123456");
            options.put("image", "https://s3.amazonaws.com/rzp-mobile/images/rzp.png");
            //options.put("order_id", "order_DBJOWzybf0sJbb");//from response of step 3.
            options.put("theme.color", "#FF5733");
            options.put("currency", "INR");
            options.put("amount", user.getAmount()+"00");//pass amount in currency subunits
            options.put("prefill.email", user.getEmail());
            options.put("prefill.contact",user.getPhone());
            JSONObject retryObj = new JSONObject();
            retryObj.put("enabled", true);
            retryObj.put("max_count", 4);
            options.put("retry", retryObj);
            
            checkout.open(activity, options);

        } catch(Exception e) {
            Log.e("TAG", "Error in starting Razorpay Checkout", e);
        }
    }
    @Override
    public void onPaymentSuccess(String s) {
        Toast.makeText(PayNow.this, "Payment Done successfully", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(PayNow.this,payment_successful.class));
        finish();
    }



    @Override
    public void onPaymentError(int i, String s) {
        Toast.makeText(PayNow.this, "Payment Fail"+s, Toast.LENGTH_SHORT).show();
        startActivity(new Intent(PayNow.this,checkoutFragment.class));
        finish();
    }

}