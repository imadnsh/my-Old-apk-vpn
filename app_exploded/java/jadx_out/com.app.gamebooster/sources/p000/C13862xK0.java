package p000;

import java.util.List;

/* renamed from: xK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13862xK0 implements IL0 {

    /* renamed from: a */
    public final int f60279a;

    /* renamed from: b */
    public final Object f60280b;

    /* renamed from: c */
    public final int f60281c;

    /* renamed from: d */
    public final EnumC10270bJ0 f60282d;

    /* renamed from: e */
    public final List f60283e;

    /* renamed from: f */
    public final long f60284f;

    /* renamed from: g */
    public final Object f60285g;

    /* renamed from: h */
    public final BL0 f60286h;

    /* renamed from: i */
    public final int f60287i;

    /* renamed from: j */
    public final int f60288j;

    /* renamed from: k */
    public final int f60289k;

    /* renamed from: l */
    public final int f60290l;

    /* renamed from: m */
    public int f60291m = Integer.MIN_VALUE;

    /* renamed from: n */
    public final long f60292n;

    /* renamed from: o */
    public long f60293o;

    /* renamed from: p */
    public int f60294p;

    /* renamed from: q */
    public int f60295q;

    /* renamed from: r */
    public boolean f60296r;

    public C13862xK0(int i, Object obj, int i2, int i3, EnumC10270bJ0 enumC10270bJ0, int i4, int i5, List list, long j, Object obj2, BL0 bl0, long j2, int i6, int i7) {
        this.f60279a = i;
        this.f60280b = obj;
        this.f60281c = i2;
        this.f60282d = enumC10270bJ0;
        this.f60283e = list;
        this.f60284f = j;
        this.f60285g = obj2;
        this.f60286h = bl0;
        this.f60287i = i6;
        this.f60288j = i7;
        int size = list.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i8 = Math.max(i8, ((AbstractC10837eo1) list.get(i9)).f44410b);
        }
        this.f60289k = i8;
        int i10 = i3 + i8;
        this.f60290l = i10 >= 0 ? i10 : 0;
        this.f60292n = (this.f60281c << 32) | (i8 & 4294967295L);
        this.f60293o = 0L;
        this.f60294p = -1;
        this.f60295q = -1;
    }

    /* renamed from: a */
    public final void m35713a(AbstractC10674do1 abstractC10674do1) {
        if (this.f60291m == Integer.MIN_VALUE) {
            AbstractC13634vw0.m35244a("position() should be called first");
        }
        List list = this.f60283e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC10837eo1 abstractC10837eo1 = (AbstractC10837eo1) list.get(i);
            int i2 = abstractC10837eo1.f44410b;
            long j = this.f60293o;
            this.f60286h.m516c(i, this.f60280b);
            AbstractC10674do1.m28917x(abstractC10674do1, abstractC10837eo1, C14125yx0.m36234c(j, this.f60284f));
        }
    }

    /* renamed from: b */
    public final void m35714b(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f60291m = i4;
        if (this.f60282d == EnumC10270bJ0.f21743b) {
            i2 = (i3 - i2) - this.f60281c;
        }
        this.f60293o = (i2 << 32) | (i & 4294967295L);
        this.f60294p = i5;
        this.f60295q = i6;
    }

    @Override // p000.IL0
    /* renamed from: c */
    public final int mo3519c() {
        return this.f60288j;
    }

    @Override // p000.IL0
    /* renamed from: d */
    public final int mo3520d() {
        return this.f60283e.size();
    }

    @Override // p000.IL0
    /* renamed from: e */
    public final boolean mo3521e() {
        return this.f60296r;
    }

    @Override // p000.IL0
    /* renamed from: f */
    public final boolean mo3522f() {
        return true;
    }

    @Override // p000.IL0
    /* renamed from: g */
    public final int mo3523g() {
        return this.f60290l;
    }

    @Override // p000.IL0
    public final int getIndex() {
        return this.f60279a;
    }

    @Override // p000.IL0
    public final Object getKey() {
        return this.f60280b;
    }

    @Override // p000.IL0
    /* renamed from: h */
    public final Object mo3524h(int i) {
        return ((AbstractC10837eo1) this.f60283e.get(i)).mo3081t();
    }

    @Override // p000.IL0
    /* renamed from: i */
    public final void mo3525i() {
        this.f60296r = true;
    }

    @Override // p000.IL0
    /* renamed from: j */
    public final void mo3526j(int i, int i2, int i3) {
        m35714b(i, 0, i2, i3, -1, -1);
    }

    @Override // p000.IL0
    /* renamed from: k */
    public final long mo3527k(int i) {
        return this.f60293o;
    }

    @Override // p000.IL0
    /* renamed from: l */
    public final int mo3528l() {
        return this.f60287i;
    }
}
