package com.vungle.ads.internal.network;

import android.os.Build;
import com.vungle.ads.BuildConfig;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.network.h0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC6163h0 {

    /* renamed from: a */
    public static String f42294a = m28117a();

    /* renamed from: b */
    public static String f42295b;

    /* renamed from: c */
    public static String f42296c;

    /* renamed from: a */
    public static void m28118a(String str) {
        f42295b = str;
    }

    /* renamed from: b */
    public static String m28119b() {
        return f42295b;
    }

    /* renamed from: c */
    public static void m28122c(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        f42294a = str;
    }

    /* renamed from: d */
    public static String m28123d() {
        return f42294a;
    }

    /* renamed from: a */
    public static String m28117a() {
        return ("Amazon".equals(Build.MANUFACTURER) ? "VungleAmazon/" : "VungleDroid/").concat(BuildConfig.VERSION_NAME);
    }

    /* renamed from: b */
    public static void m28120b(String str) {
        f42296c = str;
    }

    /* renamed from: c */
    public static String m28121c() {
        return f42296c;
    }
}
