package com.iab.omid.library.applovin;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Omid {
    private static C3164b INSTANCE = new C3164b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m16888a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m16887a();
    }

    public static boolean isActive() {
        return INSTANCE.m16890b();
    }

    public static void updateLastActivity() {
        INSTANCE.m16891c();
    }
}
