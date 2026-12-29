package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EM0 implements ZL0 {

    /* renamed from: a */
    public final /* synthetic */ HK0 f3312a;

    public EM0(HK0 hk0) {
        this.f3312a = hk0;
    }

    @Override // p000.ZL0
    /* renamed from: a */
    public final int mo1866a() {
        HK0 hk0 = this.f3312a;
        return (-hk0.m3057g().f59659n) + hk0.m3057g().f59663r;
    }

    @Override // p000.ZL0
    /* renamed from: b */
    public final float mo1867b() {
        HK0 hk0 = this.f3312a;
        int m4510h = hk0.f5634d.f61775b.m4510h();
        int m4510h2 = hk0.f5634d.f61776c.m4510h();
        return hk0.mo3055d() ? (m4510h * 500) + m4510h2 + 100 : (m4510h * 500) + m4510h2;
    }

    @Override // p000.ZL0
    /* renamed from: c */
    public final C7929pz mo1868c() {
        return new C7929pz(-1, -1);
    }

    @Override // p000.ZL0
    /* renamed from: d */
    public final int mo1869d() {
        HK0 hk0 = this.f3312a;
        return (int) (hk0.m3057g().f59662q == EnumC8937Fg1.f4454a ? hk0.m3057g().m35350e() & 4294967295L : hk0.m3057g().m35350e() >> 32);
    }

    @Override // p000.ZL0
    /* renamed from: e */
    public final float mo1870e() {
        HK0 hk0 = this.f3312a;
        return (hk0.f5634d.f61775b.m4510h() * 500) + hk0.f5634d.f61776c.m4510h();
    }

    @Override // p000.ZL0
    /* renamed from: f */
    public final Object mo1871f(int i, C10929fM0 c10929fM0) {
        Object m3053i = HK0.m3053i(this.f3312a, i, c10929fM0);
        return m3053i == EnumC1281TG.f14601a ? m3053i : Ti2.f14964a;
    }
}
