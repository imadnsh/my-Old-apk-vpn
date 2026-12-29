package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.functions.Function1;

/* renamed from: F7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0335F7 implements InterfaceC13899xb2 {

    /* renamed from: a */
    public final InterfaceC13899xb2 f3993a;

    /* renamed from: b */
    public float f3994b;

    /* renamed from: c */
    public float f3995c;

    /* renamed from: d */
    public C0844Mb f3996d;

    /* renamed from: e */
    public final C11048g41 f3997e = new C11048g41();

    public C0335F7(InterfaceC13899xb2 interfaceC13899xb2) {
        this.f3993a = interfaceC13899xb2;
        this.f3994b = ((interfaceC13899xb2.mo2099h() % 12) * 0.5235988f) - 1.5707964f;
        this.f3995c = (interfaceC13899xb2.mo2097f() * 0.10471976f) - 1.5707964f;
        this.f3996d = AbstractC12937rh0.m33907a(this.f3994b);
    }

    /* renamed from: k */
    public static float m2091k(float f) {
        double d = f % 6.283185307179586d;
        if (d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d += 6.283185307179586d;
        }
        return (float) d;
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: a */
    public final void mo2092a(boolean z) {
        this.f3993a.mo2092a(z);
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: b */
    public final void mo2093b(int i) {
        this.f3993a.mo2093b(i);
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: c */
    public final int mo2094c() {
        return this.f3993a.mo2094c();
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: d */
    public final void mo2095d(int i) {
        this.f3994b = ((i % 12) * 0.5235988f) - 1.5707964f;
        InterfaceC13899xb2 interfaceC13899xb2 = this.f3993a;
        interfaceC13899xb2.mo2095d(i);
        if (interfaceC13899xb2.mo2094c() == 0) {
            this.f3996d = AbstractC12937rh0.m33907a(this.f3994b);
        }
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: e */
    public final void mo2096e(int i) {
        this.f3995c = (i * 0.10471976f) - 1.5707964f;
        InterfaceC13899xb2 interfaceC13899xb2 = this.f3993a;
        interfaceC13899xb2.mo2096e(i);
        if (interfaceC13899xb2.mo2094c() == 1) {
            this.f3996d = AbstractC12937rh0.m33907a(this.f3995c);
        }
        OW1 m29041J = AbstractC6490eM.m29041J();
        Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
        OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
        try {
            interfaceC13899xb2.mo2096e(interfaceC13899xb2.mo2097f());
        } finally {
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
        }
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: f */
    public final int mo2097f() {
        return this.f3993a.mo2097f();
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: g */
    public final boolean mo2098g() {
        return this.f3993a.mo2098g();
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: h */
    public final int mo2099h() {
        return this.f3993a.mo2099h();
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: i */
    public final boolean mo2100i() {
        return this.f3993a.mo2100i();
    }

    /* renamed from: j */
    public final float m2101j(float f) {
        float floatValue = ((Number) this.f3996d.m4754d()).floatValue() - f;
        while (floatValue > 3.1415927f) {
            floatValue -= 6.2831855f;
        }
        while (floatValue <= -3.1415927f) {
            floatValue += 6.2831855f;
        }
        return ((Number) this.f3996d.m4754d()).floatValue() - floatValue;
    }
}
