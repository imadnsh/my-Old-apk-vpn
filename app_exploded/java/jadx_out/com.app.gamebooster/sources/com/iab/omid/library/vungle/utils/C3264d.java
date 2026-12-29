package com.iab.omid.library.vungle.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.vungle.C3216a;

/* renamed from: com.iab.omid.library.vungle.utils.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3264d {
    /* renamed from: a */
    public static void m17390a(String str) {
        if (!C3216a.f27766a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.d("OMIDLIB", str);
    }

    /* renamed from: b */
    public static void m17392b(String str) {
        if (!C3216a.f27766a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.e("OMIDLIB", str);
    }

    /* renamed from: c */
    public static void m17393c(String str) {
        if (!C3216a.f27766a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* renamed from: d */
    public static void m17394d(String str) {
        if (!C3216a.f27766a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.w("OMIDLIB", str);
    }

    /* renamed from: a */
    public static void m17391a(String str, Exception exc) {
        if ((!C3216a.f27766a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
