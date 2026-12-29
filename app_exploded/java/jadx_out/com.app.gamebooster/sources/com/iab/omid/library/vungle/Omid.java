package com.iab.omid.library.vungle;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Omid {
    private static C3232b INSTANCE = new C3232b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m17200a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m17199a();
    }

    public static boolean isActive() {
        return INSTANCE.m17202b();
    }

    public static void updateLastActivity() {
        INSTANCE.m17203c();
    }
}
