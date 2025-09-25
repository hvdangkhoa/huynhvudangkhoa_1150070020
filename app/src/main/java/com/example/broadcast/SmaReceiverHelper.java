package com.example.broadcast;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.widget.TextView;
import android.widget.Toast;

public class SmaReceiverHelper {

    public void processReceive(Context context, Intent intent) {
        Toast.makeText(context, context.getString(R.string.you_have_a_new_message), Toast.LENGTH_LONG).show();

        TextView tvContent = ((MainActivity) context).findViewById(R.id.tv_content);

        final String SMS_EXTRA = "pdus";
        Bundle bundle = intent.getExtras();
        if (bundle == null) return;

        Object[] messages = (Object[]) bundle.get(SMS_EXTRA);
        if (messages == null) return;

        String sms = "";
        SmsMessage smsMsg;

        for (Object obj : messages) {
            if (Build.VERSION.SDK_INT >= 23) {
                smsMsg = SmsMessage.createFromPdu((byte[]) obj, "");
            } else {
                smsMsg = SmsMessage.createFromPdu((byte[]) obj);
            }

            String msgBody = smsMsg.getMessageBody();
            String address = smsMsg.getDisplayOriginatingAddress();
            sms += address + ":\n" + msgBody + "\n";
        }

        tvContent.setText(sms);
    }
}
