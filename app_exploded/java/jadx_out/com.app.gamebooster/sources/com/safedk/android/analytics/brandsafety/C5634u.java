package com.safedk.android.analytics.brandsafety;

/* renamed from: com.safedk.android.analytics.brandsafety.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5634u {

    /* renamed from: a */
    private String f40555a;

    /* renamed from: b */
    private String f40556b;

    /* renamed from: c */
    private long f40557c;

    /* renamed from: a */
    public String m26555a() {
        return this.f40556b;
    }

    /* renamed from: a */
    public void m26557a(String str) {
        this.f40556b = str;
    }

    /* renamed from: b */
    public long m26558b() {
        return this.f40557c;
    }

    /* renamed from: a */
    public void m26556a(long j) {
        this.f40557c = j;
    }

    private C5634u() {
        this.f40557c = 0L;
    }

    public C5634u(String str, String str2, long j) {
        this.f40557c = 0L;
        this.f40555a = str;
        this.f40556b = str2;
        this.f40557c = j;
    }

    /* renamed from: c */
    public String m26559c() {
        return m26554a(this.f40555a, this.f40557c);
    }

    /* renamed from: a */
    public static String m26554a(String str, long j) {
        return str + "_" + j;
    }
}
