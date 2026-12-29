package p000;

/* renamed from: Qh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1114Qh {

    /* renamed from: a */
    public long f12595a;

    /* renamed from: b */
    public int f12596b;

    /* renamed from: c */
    public int f12597c;

    /* renamed from: d */
    public Object f12598d;

    public C1114Qh(C13894xa0 c13894xa0, long j, int i, int i2) {
        this.f12598d = c13894xa0;
        this.f12595a = j;
        this.f12596b = i;
        this.f12597c = i2;
    }

    /* renamed from: a */
    public C90 m6082a(C1317Tp c1317Tp, boolean z, int i, int i2, int i3, int i4) {
        if (!c1317Tp.f14998c) {
            return null;
        }
        ((C13894xa0) this.f12598d).getClass();
        EnumC13568va0 enumC13568va0 = EnumC13568va0.f59154a;
        return null;
    }

    /* renamed from: b */
    public C1317Tp m6083b(boolean z, int i, long j, C13311tx0 c13311tx0, int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5 = this.f12596b;
        int i6 = this.f12597c;
        long j2 = this.f12595a;
        C13894xa0 c13894xa0 = (C13894xa0) this.f12598d;
        int i7 = i3 + i4;
        if (c13311tx0 == null) {
            return new C1317Tp(true, true);
        }
        long j3 = c13311tx0.f58090a;
        c13894xa0.getClass();
        EnumC13568va0 enumC13568va0 = EnumC13568va0.f59154a;
        EnumC13568va0 enumC13568va02 = EnumC13568va0.f59154a;
        if (i2 >= Integer.MAX_VALUE || ((int) (j & 4294967295L)) - ((int) (j3 & 4294967295L)) < 0) {
            return new C1317Tp(true, true);
        }
        if (i != 0 && (i >= Integer.MAX_VALUE || ((int) (j >> 32)) - ((int) (j3 >> 32)) < 0)) {
            return z2 ? new C1317Tp(true, true) : new C1317Tp(true, m6083b(z, 0, C13311tx0.m34771a(C7945qE.m33513h(j2), (((int) (j & 4294967295L)) - i6) - i4), new C13311tx0(C13311tx0.m34771a(((int) (j3 >> 32)) - i5, (int) (j3 & 4294967295L))), i2 + 1, i7, 0, true, false).f14998c);
        }
        Math.max(i4, (int) (j3 & 4294967295L));
        return new C1317Tp(false, false);
    }

    public C1114Qh(W40 w40) {
        w40.getClass();
    }
}
