package com.example.park_and_go;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Status;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OTPReciver extends BroadcastReceiver {
    private OtpReceiverListener otpreceiverlistener;
    public OTPReciver()
    {

    }
    public void intitListener(OtpReceiverListener otpreceiverlistener)
    {
        this.otpreceiverlistener=otpreceiverlistener;
    }
    @Override
    public void onReceive(Context context, Intent intent) {
        if(SmsRetriever.SMS_RETRIEVED_ACTION.equals(intent.getAction()))
        {
            Bundle bundle=intent.getExtras();
            if(bundle!=null)
            {
                Status status= (Status) bundle.get(SmsRetriever.EXTRA_STATUS);
                if(status!=null)
                {
                    switch (status.getStatusCode())
                    {
                        case CommonStatusCodes
                                .SUCCESS:
                            String message=bundle.getString(SmsRetriever.EXTRA_SMS_MESSAGE);
                        if(message!=null)
                        {
                            Pattern pattern=Pattern.compile("\\d{6}");
                            Matcher matcher=pattern.matcher(message);
                            if(matcher.find())
                            {
                                String myotp= matcher.group(0);

                                if(this.otpreceiverlistener!=null)
                                {
                                    this.otpreceiverlistener.nonOtpSuccess(myotp);
                                }
                                else
                                {
                                    if(this.otpreceiverlistener!=null)
                                    {
                                        this.otpreceiverlistener.onOtpTimeout();
                                    }
                                }
                            }
                        }
                            break;
                        case CommonStatusCodes.TIMEOUT:
                            if(this.otpreceiverlistener!=null)
                            {
                                this.otpreceiverlistener.onOtpTimeout();
                            }
                            break;
                    }
                }
            }
        }

    }
    public interface OtpReceiverListener {
        void nonOtpSuccess(String otp);
        void onOtpTimeout();

    }
}
