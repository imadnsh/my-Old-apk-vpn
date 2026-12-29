package p000;

/* renamed from: aM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10113aM0 implements ZL0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractC9917Xk1 f19989a;

    /* renamed from: b */
    public final /* synthetic */ boolean f19990b;

    public C10113aM0(AbstractC9917Xk1 abstractC9917Xk1, boolean z) {
        this.f19989a = abstractC9917Xk1;
        this.f19990b = z;
    }

    @Override // p000.ZL0
    /* renamed from: a */
    public final int mo1866a() {
        AbstractC9917Xk1 abstractC9917Xk1 = this.f19989a;
        return (-abstractC9917Xk1.m8257l().f8163f) + abstractC9917Xk1.m8257l().f8161d;
    }

    @Override // p000.ZL0
    /* renamed from: b */
    public final float mo1867b() {
        AbstractC9917Xk1 abstractC9917Xk1 = this.f19989a;
        return AbstractC10025Zk1.m9044a(abstractC9917Xk1.m8257l(), abstractC9917Xk1.mo8258m());
    }

    @Override // p000.ZL0
    /* renamed from: c */
    public final C7929pz mo1868c() {
        boolean z = this.f19990b;
        AbstractC9917Xk1 abstractC9917Xk1 = this.f19989a;
        return z ? new C7929pz(abstractC9917Xk1.mo8258m(), 1) : new C7929pz(1, abstractC9917Xk1.mo8258m());
    }

    @Override // p000.ZL0
    /* renamed from: d */
    public final int mo1869d() {
        AbstractC9917Xk1 abstractC9917Xk1 = this.f19989a;
        return (int) (abstractC9917Xk1.m8257l().f8162e == EnumC8937Fg1.f4454a ? abstractC9917Xk1.m8257l().m4172e() & 4294967295L : abstractC9917Xk1.m8257l().m4172e() >> 32);
    }

    @Override // p000.ZL0
    /* renamed from: e */
    public final float mo1870e() {
        return AbstractC14007yB2.m36039p(this.f19989a);
    }

    @Override // p000.ZL0
    /* renamed from: f */
    public final Object mo1871f(int i, C10929fM0 c10929fM0) {
        Object m8252t = AbstractC9917Xk1.m8252t(this.f19989a, i, c10929fM0);
        return m8252t == EnumC1281TG.f14601a ? m8252t : Ti2.f14964a;
    }
}
