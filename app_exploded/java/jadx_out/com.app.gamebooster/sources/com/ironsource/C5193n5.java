package com.ironsource;

import android.content.Context;

/* renamed from: com.ironsource.n5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5193n5 {

    /* renamed from: h */
    private static C5193n5 f36683h;

    /* renamed from: a */
    private String f36684a;

    /* renamed from: b */
    private String f36685b;

    /* renamed from: c */
    private String f36686c;

    /* renamed from: d */
    private String f36687d;

    /* renamed from: e */
    private int f36688e;

    /* renamed from: f */
    private String f36689f;

    /* renamed from: g */
    private final InterfaceC3528N7 f36690g;

    private C5193n5(Context context) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        this.f36690g = mo20255a;
        this.f36684a = mo20255a.mo19161q();
        this.f36685b = mo20255a.mo19152l();
        this.f36686c = mo20255a.mo19139f();
        this.f36687d = mo20255a.mo19145i();
        this.f36688e = mo20255a.mo19137e();
        this.f36689f = mo20255a.mo19170v(context);
    }

    /* renamed from: b */
    public static C5193n5 m23105b(Context context) {
        if (f36683h == null) {
            f36683h = new C5193n5(context);
        }
        return f36683h;
    }

    /* renamed from: g */
    public static void m23106g() {
        f36683h = null;
    }

    /* renamed from: a */
    public int m23108a() {
        return this.f36688e;
    }

    /* renamed from: c */
    public String m23110c() {
        return this.f36685b;
    }

    /* renamed from: d */
    public String m23111d() {
        return this.f36684a;
    }

    /* renamed from: e */
    public String m23112e() {
        return this.f36686c;
    }

    /* renamed from: f */
    public String m23113f() {
        return this.f36687d;
    }

    /* renamed from: a */
    public float m23107a(Context context) {
        return this.f36690g.mo19116F(context);
    }

    /* renamed from: b */
    public String m23109b() {
        return this.f36689f;
    }
}
