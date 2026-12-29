package com.ironsource;

import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: com.ironsource.J2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3451J2 {

    /* renamed from: a */
    private boolean f28737a;

    /* renamed from: b */
    private String f28738b;

    /* renamed from: c */
    private String f28739c;

    /* renamed from: d */
    private String f28740d;

    /* renamed from: e */
    private int f28741e;

    /* renamed from: f */
    private int f28742f;

    /* renamed from: g */
    private int f28743g;

    /* renamed from: h */
    private long f28744h;

    /* renamed from: i */
    private long f28745i;

    /* renamed from: j */
    private long f28746j;

    /* renamed from: k */
    private long f28747k;

    /* renamed from: l */
    private long f28748l;

    /* renamed from: m */
    private boolean f28749m;

    /* renamed from: n */
    private ArrayList<String> f28750n;

    /* renamed from: o */
    private boolean f28751o;

    /* renamed from: p */
    private boolean f28752p;

    /* renamed from: q */
    private int f28753q;

    /* renamed from: r */
    private boolean f28754r;

    /* renamed from: s */
    private boolean f28755s;

    /* renamed from: t */
    private boolean f28756t;

    /* renamed from: u */
    private boolean f28757u;

    public C3451J2() {
        this.f28738b = "";
        this.f28739c = "";
        this.f28740d = "";
        this.f28745i = 0L;
        this.f28746j = 0L;
        this.f28747k = 0L;
        this.f28748l = 0L;
        this.f28749m = true;
        this.f28750n = new ArrayList<>();
        this.f28743g = 0;
        this.f28751o = false;
        this.f28752p = false;
        this.f28753q = 1;
        this.f28757u = true;
    }

    /* renamed from: a */
    public String m18665a() {
        return this.f28738b;
    }

    /* renamed from: b */
    public long m18668b() {
        return this.f28746j;
    }

    /* renamed from: c */
    public int m18669c() {
        return this.f28742f;
    }

    /* renamed from: d */
    public int m18670d() {
        return this.f28753q;
    }

    /* renamed from: e */
    public boolean m18671e() {
        return this.f28749m;
    }

    /* renamed from: f */
    public ArrayList<String> m18672f() {
        return this.f28750n;
    }

    /* renamed from: g */
    public int m18673g() {
        return this.f28741e;
    }

    /* renamed from: h */
    public boolean m18674h() {
        return this.f28737a;
    }

    /* renamed from: i */
    public int m18675i() {
        return this.f28743g;
    }

    /* renamed from: j */
    public long m18676j() {
        return this.f28747k;
    }

    /* renamed from: k */
    public long m18677k() {
        return this.f28745i;
    }

    /* renamed from: l */
    public long m18678l() {
        return this.f28748l;
    }

    /* renamed from: m */
    public long m18679m() {
        return this.f28744h;
    }

    /* renamed from: n */
    public boolean m18680n() {
        return this.f28756t;
    }

    /* renamed from: o */
    public boolean m18681o() {
        return this.f28751o;
    }

    /* renamed from: p */
    public boolean m18682p() {
        return this.f28752p;
    }

    /* renamed from: q */
    public boolean m18683q() {
        return this.f28757u;
    }

    /* renamed from: r */
    public boolean m18684r() {
        return this.f28755s;
    }

    /* renamed from: s */
    public boolean m18685s() {
        return this.f28754r;
    }

    /* renamed from: a */
    public String m18666a(boolean z) {
        return z ? this.f28740d : this.f28739c;
    }

    /* renamed from: a */
    public void m18667a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f28750n.add(str);
    }

    public C3451J2(String str, String str2, String str3, int i, int i2, long j, long j2, long j3, long j4, long j5, boolean z, int i3, boolean z2, boolean z3, boolean z4, int i4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f28738b = str;
        this.f28739c = str2;
        this.f28740d = str3;
        this.f28741e = i;
        this.f28742f = i2;
        this.f28744h = j;
        this.f28737a = z4;
        this.f28745i = j2;
        this.f28746j = j3;
        this.f28747k = j4;
        this.f28748l = j5;
        this.f28749m = z;
        this.f28743g = i3;
        this.f28750n = new ArrayList<>();
        this.f28751o = z2;
        this.f28752p = z3;
        this.f28753q = i4;
        this.f28754r = z5;
        this.f28755s = z6;
        this.f28756t = z7;
        this.f28757u = z8;
    }
}
