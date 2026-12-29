package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Is */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0584Is extends AbstractC11039g11 implements InterfaceC12271nd1, InterfaceC8064rr, InterfaceC0499HW {

    /* renamed from: a */
    public final C0659Js f6658a;

    /* renamed from: b */
    public boolean f6659b;

    /* renamed from: c */
    public Function1 f6660c;

    public C0584Is(C0659Js c0659Js, Function1 function1) {
        this.f6658a = c0659Js;
        this.f6660c = function1;
        c0659Js.f7475a = this;
    }

    @Override // p000.InterfaceC12271nd1
    /* renamed from: E */
    public final void mo3317E() {
        m3687r0();
    }

    @Override // p000.InterfaceC8064rr
    /* renamed from: b */
    public final long mo3686b() {
        return H02.m2931c0(IK1.m3492q0(this, 4).f44411c);
    }

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        boolean z = this.f6659b;
        C0659Js c0659Js = this.f6658a;
        if (!z) {
            c0659Js.f7476b = null;
            AbstractC12602pe0.m33334I(this, new C6539f3(5, this, c0659Js));
            if (c0659Js.f7476b == null) {
                throw AbstractC0804Lz.m4600q("DrawResult not defined, did you forget to call onDraw?");
            }
            this.f6659b = true;
        }
        C13316ty2 c13316ty2 = c0659Js.f7476b;
        AbstractC10379bz0.m10862n(c13316ty2);
        ((Function1) c13316ty2.f58126a).invoke(interfaceC0683KE);
    }

    @Override // p000.InterfaceC8064rr
    public final InterfaceC2015cR getDensity() {
        return IK1.m3494s0(this).f20688z;
    }

    @Override // p000.InterfaceC8064rr
    public final EnumC10270bJ0 getLayoutDirection() {
        return IK1.m3494s0(this).f20645A;
    }

    @Override // p000.InterfaceC0620JQ
    public final void onDensityChange() {
        m3687r0();
    }

    @Override // p000.InterfaceC0620JQ
    public final void onLayoutDirectionChange() {
        m3687r0();
    }

    @Override // p000.InterfaceC0499HW
    public final void onMeasureResultChanged() {
        m3687r0();
    }

    @Override // p000.AbstractC11039g11
    public final void onReset() {
        super.onReset();
        m3687r0();
    }

    /* renamed from: r0 */
    public final void m3687r0() {
        this.f6659b = false;
        this.f6658a.f7476b = null;
        AbstractC10216az0.m10525u(this);
    }
}
