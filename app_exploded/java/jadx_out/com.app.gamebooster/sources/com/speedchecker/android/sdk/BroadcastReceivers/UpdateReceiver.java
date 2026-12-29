package com.speedchecker.android.sdk.BroadcastReceivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.SpeedcheckerSDK;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class UpdateReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            EDebug.m27038l("UpdateReceiver:onReceive(): init SDK");
            SpeedcheckerSDK.init(context);
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }
}
