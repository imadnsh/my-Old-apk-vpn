package com.applovin.impl.sdk;

import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2868z2;
import com.ironsource.C5126m4;
import p000.AbstractC9327Mm1;

/* renamed from: com.applovin.impl.sdk.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2803p {

    /* renamed from: b */
    private static boolean f25942b;

    /* renamed from: a */
    private final C2782l f25943a;

    public C2803p(C2782l c2782l) {
        this.f25943a = c2782l;
        m15037a("SDK Session Begin");
    }

    /* renamed from: a */
    public static void m15038a(boolean z) {
        f25942b = z;
    }

    /* renamed from: c */
    public static void m15043c(String str, String str2, Throwable th) {
        if (!f25942b || m15039a()) {
            Log.e("AppLovinSdk", AbstractC9327Mm1.m4812s(C5126m4.j.f36037d, str, "] ", str2), th);
        }
    }

    /* renamed from: e */
    public static void m15044e(String str, String str2) {
        m15045g(str, str2);
    }

    /* renamed from: g */
    public static void m15045g(String str, String str2) {
        if (!f25942b || m15039a()) {
            Log.d("AppLovinSdk", C5126m4.j.f36037d + str + "] " + str2);
        }
    }

    /* renamed from: h */
    public static void m15046h(String str, String str2) {
        m15043c(str, str2, null);
    }

    /* renamed from: i */
    public static void m15047i(String str, String str2) {
        if (!f25942b || m15039a()) {
            Log.i("AppLovinSdk", C5126m4.j.f36037d + str + "] " + str2);
        }
    }

    /* renamed from: j */
    public static void m15048j(String str, String str2) {
        if (!f25942b || m15039a()) {
            Log.w("AppLovinSdk", C5126m4.j.f36037d + str + "] " + str2);
        }
    }

    /* renamed from: l */
    public static void m15049l(String str, String str2) {
        C2782l c2782l = C2782l.f25691E0;
        if (c2782l == null) {
            return;
        }
        c2782l.m14635Q();
        if (m15039a()) {
            C2782l.f25691E0.m14635Q().m15057k(str, str2);
        }
    }

    /* renamed from: b */
    public void m15053b(String str, String str2) {
        m15051a(str, str2, null);
    }

    /* renamed from: d */
    public void m15054d(String str, String str2) {
        Log.i("AppLovinSdk", C5126m4.j.f36037d + str + "] " + str2);
    }

    /* renamed from: f */
    public void m15056f(String str, String str2) {
        int intValue;
        if (m15040a(this.f25943a) && !TextUtils.isEmpty(str2) && (intValue = ((Integer) this.f25943a.m14652a(C2548c5.f23781r)).intValue()) > 0) {
            int length = str2.length();
            int i = ((length + intValue) - 1) / intValue;
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = i2 * intValue;
                m15050a(str, str2.substring(i3, Math.min(length, i3 + intValue)));
            }
        }
    }

    /* renamed from: k */
    public void m15057k(String str, String str2) {
        m15055d(str, str2, null);
    }

    /* renamed from: a */
    private void m15037a(String str) {
        C2868z2 c2868z2 = new C2868z2();
        c2868z2.m15838a().m15844a(str).m15838a();
        m15045g("AppLovinSdk", c2868z2.toString());
    }

    /* renamed from: b */
    public static void m15041b(String str, String str2, Throwable th) {
        C2782l c2782l = C2782l.f25691E0;
        if (c2782l == null) {
            return;
        }
        c2782l.m14635Q();
        if (m15039a()) {
            C2782l.f25691E0.m14635Q().m15051a(str, str2, th);
        }
    }

    /* renamed from: d */
    public void m15055d(String str, String str2, Throwable th) {
        Log.w("AppLovinSdk", AbstractC9327Mm1.m4812s(C5126m4.j.f36037d, str, "] ", str2), th);
    }

    /* renamed from: a */
    public void m15052a(String str, Throwable th) {
        for (Throwable th2 : th.getSuppressed()) {
            m15053b(str, th2.toString());
        }
    }

    /* renamed from: a */
    public void m15050a(String str, String str2) {
        Log.d("AppLovinSdk", C5126m4.j.f36037d + str + "] " + str2);
    }

    /* renamed from: a */
    public void m15051a(String str, String str2, Throwable th) {
        Log.e("AppLovinSdk", AbstractC9327Mm1.m4812s(C5126m4.j.f36037d, str, "] ", str2), th);
    }

    /* renamed from: c */
    public static void m15042c(String str, String str2) {
        m15041b(str, str2, null);
    }

    /* renamed from: a */
    public static boolean m15039a() {
        return m15040a(C2782l.f25691E0);
    }

    /* renamed from: a */
    public static boolean m15040a(C2782l c2782l) {
        return c2782l != null && c2782l.m14702q0().m12111c();
    }
}
