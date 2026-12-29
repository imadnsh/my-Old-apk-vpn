package p000;

/* renamed from: bM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10276bM0 implements ZL0 {

    /* renamed from: a */
    public final C8024rR f21765a;

    /* renamed from: b */
    public final /* synthetic */ C13866xM0 f21766b;

    /* renamed from: c */
    public final /* synthetic */ boolean f21767c;

    public C10276bM0(C13866xM0 c13866xM0, boolean z) {
        this.f21766b = c13866xM0;
        this.f21767c = z;
        this.f21765a = AbstractC11621je0.m31691t(new C6552fG(c13866xM0, 12));
    }

    @Override // p000.ZL0
    /* renamed from: a */
    public final int mo1866a() {
        C13866xM0 c13866xM0 = this.f21766b;
        return (-c13866xM0.m35743h().f53942l) + c13866xM0.m35743h().f53946p;
    }

    @Override // p000.ZL0
    /* renamed from: b */
    public final float mo1867b() {
        C13866xM0 c13866xM0 = this.f21766b;
        int m4510h = c13866xM0.f60304e.f61775b.m4510h();
        int m4510h2 = c13866xM0.f60304e.f61776c.m4510h();
        return c13866xM0.mo3055d() ? (m4510h * 500) + m4510h2 + 100 : (m4510h * 500) + m4510h2;
    }

    @Override // p000.ZL0
    /* renamed from: c */
    public final C7929pz mo1868c() {
        boolean z = this.f21767c;
        C8024rR c8024rR = this.f21765a;
        return z ? new C7929pz(((Number) c8024rR.getValue()).intValue(), 1) : new C7929pz(1, ((Number) c8024rR.getValue()).intValue());
    }

    @Override // p000.ZL0
    /* renamed from: d */
    public final int mo1869d() {
        C13866xM0 c13866xM0 = this.f21766b;
        return (int) (c13866xM0.m35743h().f53945o == EnumC8937Fg1.f4454a ? c13866xM0.m35743h().m32964e() & 4294967295L : c13866xM0.m35743h().m32964e() >> 32);
    }

    @Override // p000.ZL0
    /* renamed from: e */
    public final float mo1870e() {
        C13866xM0 c13866xM0 = this.f21766b;
        return (c13866xM0.f60304e.f61775b.m4510h() * 500) + c13866xM0.f60304e.f61776c.m4510h();
    }

    @Override // p000.ZL0
    /* renamed from: f */
    public final Object mo1871f(int i, C10929fM0 c10929fM0) {
        Object m35741j = C13866xM0.m35741j(this.f21766b, i, c10929fM0);
        return m35741j == EnumC1281TG.f14601a ? m35741j : Ti2.f14964a;
    }
}
