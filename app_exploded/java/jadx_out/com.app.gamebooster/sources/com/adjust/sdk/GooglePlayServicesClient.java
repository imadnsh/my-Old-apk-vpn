package com.adjust.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import java.io.IOException;
import p000.C10328bi0;
import p000.ServiceConnectionC10165ai0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class GooglePlayServicesClient {

    public static final class GooglePlayServicesInfo {
        private final String gpsAdid;
        private final Boolean trackingEnabled;

        public GooglePlayServicesInfo(String str, Boolean bool) {
            this.gpsAdid = str;
            this.trackingEnabled = bool;
        }

        public String getGpsAdid() {
            return this.gpsAdid;
        }

        public Boolean isTrackingEnabled() {
            return this.trackingEnabled;
        }
    }

    public static GooglePlayServicesInfo getGooglePlayServicesInfo(Context context, long j) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Google Play Services info can't be accessed from the main thread");
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        ServiceConnectionC10165ai0 serviceConnectionC10165ai0 = new ServiceConnectionC10165ai0(j);
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        try {
            if (!context.bindService(intent, serviceConnectionC10165ai0, 1)) {
                throw new IOException("Google Play connection failed");
            }
            try {
                C10328bi0 c10328bi0 = new C10328bi0(serviceConnectionC10165ai0.m9313a());
                return new GooglePlayServicesInfo(c10328bi0.m10700f(), c10328bi0.m10701g());
            } catch (Exception e) {
                throw e;
            }
        } finally {
            context.unbindService(serviceConnectionC10165ai0);
        }
    }
}
