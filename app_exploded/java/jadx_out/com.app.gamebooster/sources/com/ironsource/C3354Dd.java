package com.ironsource;

/* renamed from: com.ironsource.Dd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3354Dd {

    /* renamed from: a */
    private boolean f28299a;

    /* renamed from: b */
    private boolean f28300b;

    /* renamed from: c */
    private boolean f28301c;

    /* renamed from: d */
    private EnumC3426Hd f28302d;

    /* renamed from: e */
    private int f28303e;

    /* renamed from: f */
    private int f28304f;

    /* renamed from: com.ironsource.Dd$a */
    public static class a {

        /* renamed from: a */
        private boolean f28305a = true;

        /* renamed from: b */
        private boolean f28306b = false;

        /* renamed from: c */
        private boolean f28307c = false;

        /* renamed from: d */
        private EnumC3426Hd f28308d = null;

        /* renamed from: e */
        private int f28309e = 0;

        /* renamed from: f */
        private int f28310f = 0;

        /* renamed from: a */
        public a m18146a(boolean z) {
            this.f28305a = z;
            return this;
        }

        /* renamed from: a */
        public a m18148a(boolean z, EnumC3426Hd enumC3426Hd, int i) {
            this.f28306b = z;
            if (enumC3426Hd == null) {
                enumC3426Hd = EnumC3426Hd.PER_DAY;
            }
            this.f28308d = enumC3426Hd;
            this.f28309e = i;
            return this;
        }

        /* renamed from: a */
        public a m18147a(boolean z, int i) {
            this.f28307c = z;
            this.f28310f = i;
            return this;
        }

        /* renamed from: a */
        public C3354Dd m18149a() {
            return new C3354Dd(this.f28305a, this.f28306b, this.f28307c, this.f28308d, this.f28309e, this.f28310f, 0);
        }
    }

    public /* synthetic */ C3354Dd(boolean z, boolean z2, boolean z3, EnumC3426Hd enumC3426Hd, int i, int i2, int i3) {
        this(z, z2, z3, enumC3426Hd, i, i2);
    }

    /* renamed from: a */
    public EnumC3426Hd m18140a() {
        return this.f28302d;
    }

    /* renamed from: b */
    public int m18141b() {
        return this.f28303e;
    }

    /* renamed from: c */
    public int m18142c() {
        return this.f28304f;
    }

    /* renamed from: d */
    public boolean m18143d() {
        return this.f28300b;
    }

    /* renamed from: e */
    public boolean m18144e() {
        return this.f28299a;
    }

    /* renamed from: f */
    public boolean m18145f() {
        return this.f28301c;
    }

    private C3354Dd(boolean z, boolean z2, boolean z3, EnumC3426Hd enumC3426Hd, int i, int i2) {
        this.f28299a = z;
        this.f28300b = z2;
        this.f28301c = z3;
        this.f28302d = enumC3426Hd;
        this.f28303e = i;
        this.f28304f = i2;
    }
}
