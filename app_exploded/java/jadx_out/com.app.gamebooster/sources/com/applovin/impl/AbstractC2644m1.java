package com.applovin.impl;

import android.os.Looper;

/* renamed from: com.applovin.impl.m1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2644m1 {

    /* renamed from: a */
    private static final Thread f24745a = Looper.getMainLooper().getThread();

    /* renamed from: a */
    public static void m12971a(Throwable th) {
    }

    /* renamed from: a */
    public static void m12972a(Throwable th, String str, Object... objArr) {
    }

    /* renamed from: a */
    public static boolean m12975a(boolean z) {
        return m12976a(z, "Assertion failed", new Object[0]);
    }

    /* renamed from: a */
    public static boolean m12976a(boolean z, String str, Object... objArr) {
        if (!z) {
            m12970a(str, objArr);
        }
        return z;
    }

    /* renamed from: a */
    public static boolean m12973a(Object obj) {
        return m12974a(obj, "Null value not expected", new Object[0]);
    }

    /* renamed from: a */
    public static boolean m12974a(Object obj, String str, Object... objArr) {
        return m12976a(obj != null, str, objArr);
    }

    /* renamed from: a */
    public static void m12970a(String str, Object... objArr) {
        m12972a((Throwable) null, str, objArr);
    }
}
