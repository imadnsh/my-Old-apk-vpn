package com.ironsource.sdk.utils;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.C3385F8;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Logger {

    /* renamed from: a */
    private static boolean f37781a;

    /* renamed from: d */
    public static void m24165d(String str, String str2) {
        if (f37781a) {
            Log.d(str, str2);
        }
    }

    /* renamed from: e */
    public static void m24167e(String str, String str2) {
        if (f37781a) {
            Log.e(str, str2);
        }
    }

    public static void enableLogging(int i) {
        f37781a = C3385F8.d.MODE_0.m18350b() != i;
    }

    /* renamed from: i */
    public static void m24169i(String str, String str2) {
        if (f37781a) {
            Log.i(str, str2);
        }
    }

    /* renamed from: v */
    public static void m24171v(String str, String str2) {
        if (f37781a) {
            Log.v(str, str2);
        }
    }

    /* renamed from: w */
    public static void m24173w(String str, String str2) {
        if (f37781a) {
            Log.w(str, str2);
        }
    }

    /* renamed from: d */
    public static void m24166d(String str, String str2, Throwable th) {
        if (f37781a) {
            Log.d(str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m24168e(String str, String str2, Throwable th) {
        if (f37781a) {
            Log.e(str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m24170i(String str, String str2, Throwable th) {
        if (!f37781a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, str2, th);
    }

    /* renamed from: v */
    public static void m24172v(String str, String str2, Throwable th) {
        if (f37781a) {
            Log.v(str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m24174w(String str, String str2, Throwable th) {
        if (f37781a) {
            Log.w(str, str2, th);
        }
    }
}
