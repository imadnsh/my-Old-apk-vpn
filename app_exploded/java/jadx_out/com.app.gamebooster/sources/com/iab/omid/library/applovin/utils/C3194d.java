package com.iab.omid.library.applovin.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.applovin.C3150a;

/* renamed from: com.iab.omid.library.applovin.utils.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3194d {
    /* renamed from: a */
    public static void m17065a(String str) {
        if (!C3150a.f27599a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.d("OMIDLIB", str);
    }

    /* renamed from: b */
    public static void m17067b(String str) {
        if (!C3150a.f27599a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.e("OMIDLIB", str);
    }

    /* renamed from: c */
    public static void m17068c(String str) {
        if (!C3150a.f27599a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: d */
    public static void m17069d(String str) {
        if (!C3150a.f27599a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.w("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m17066a(String str, Exception exc) {
        if ((!C3150a.f27599a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
