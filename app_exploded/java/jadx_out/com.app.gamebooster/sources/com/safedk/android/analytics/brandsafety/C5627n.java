package com.safedk.android.analytics.brandsafety;

import android.os.SystemClock;

/* renamed from: com.safedk.android.analytics.brandsafety.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5627n {

    /* renamed from: a */
    public Long f40496a = Long.valueOf(System.currentTimeMillis());

    /* renamed from: b */
    public Long f40497b = Long.valueOf(SystemClock.elapsedRealtime());

    /* renamed from: c */
    public String f40498c;

    /* renamed from: d */
    public String f40499d;

    /* renamed from: e */
    public String f40500e;

    /* renamed from: f */
    public String f40501f;

    /* renamed from: g */
    public C5627n f40502g;

    public C5627n(String str, String str2, String str3, String str4, C5627n c5627n) {
        this.f40498c = str;
        this.f40499d = str2;
        this.f40500e = str3;
        this.f40501f = str4;
        this.f40502g = c5627n;
    }

    public String toString() {
        return "IntentDetails{ " + this.f40497b + ", " + this.f40498c + ", " + this.f40499d + ", " + this.f40500e + ", " + this.f40501f + " }";
    }
}
