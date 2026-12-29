package p000;

import java.util.Collection;

/* renamed from: hl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11316hl0 extends AbstractC11039g11 implements InterfaceC14232ze2, InterfaceC9927Xp1, InterfaceC0882NC {

    /* renamed from: a */
    public C0707KV f46575a;

    /* renamed from: b */
    public C7899pa f46576b;

    /* renamed from: c */
    public boolean f46577c;

    public AbstractC11316hl0(C7899pa c7899pa, C0707KV c0707kv) {
        this.f46575a = c0707kv;
        this.f46576b = c7899pa;
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: O */
    public final long mo5109O() {
        C0707KV c0707kv = this.f46575a;
        if (c0707kv == null) {
            return Dc2.f2789a;
        }
        InterfaceC2015cR interfaceC2015cR = IK1.m3494s0(this).f20688z;
        int i = Dc2.f2790b;
        return C13252td1.m34671h(interfaceC2015cR.mo1649G(c0707kv.f7983a), interfaceC2015cR.mo1649G(c0707kv.f7984b), interfaceC2015cR.mo1649G(c0707kv.f7985c), interfaceC2015cR.mo1649G(c0707kv.f7986d));
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: V */
    public final void mo4502V() {
        m30124v0();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    @Override // p000.InterfaceC9927Xp1
    /* renamed from: m */
    public final void mo4505m(C9279Lp1 c9279Lp1, EnumC9387Np1 enumC9387Np1, long j) {
        if (enumC9387Np1 == EnumC9387Np1.f10456b) {
            ?? r3 = c9279Lp1.f8964a;
            int size = ((Collection) r3).size();
            for (int i = 0; i < size; i++) {
                if (mo6165u0(((C9765Up1) r3.get(i)).f15752i)) {
                    int i2 = c9279Lp1.f8969f;
                    if (i2 == 4) {
                        this.f46577c = true;
                        m30123t0();
                        return;
                    } else {
                        if (i2 == 5) {
                            m30124v0();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        m30124v0();
        super.onDetach();
    }

    /* renamed from: r0 */
    public final void m30122r0() {
        C7899pa c7899pa;
        YE1 ye1 = new YE1();
        AbstractC9028Gz0.m2874c0(this, new C11364i10(ye1));
        AbstractC11316hl0 abstractC11316hl0 = (AbstractC11316hl0) ye1.f18428a;
        if (abstractC11316hl0 == null || (c7899pa = abstractC11316hl0.f46576b) == null) {
            c7899pa = this.f46576b;
        }
        mo6164s0(c7899pa);
    }

    /* renamed from: s0 */
    public abstract void mo6164s0(InterfaceC9657Sp1 interfaceC9657Sp1);

    /* renamed from: t0 */
    public final void m30123t0() {
        TE1 te1 = new TE1();
        te1.f14597a = true;
        AbstractC9028Gz0.m2878e0(this, new C0838MV(te1));
        if (te1.f14597a) {
            m30122r0();
        }
    }

    /* renamed from: u0 */
    public abstract boolean mo6165u0(int i);

    /* renamed from: v0 */
    public final void m30124v0() {
        if (this.f46577c) {
            this.f46577c = false;
            if (isAttached()) {
                YE1 ye1 = new YE1();
                AbstractC9028Gz0.m2874c0(this, new C8005r8(ye1, 1));
                AbstractC11316hl0 abstractC11316hl0 = (AbstractC11316hl0) ye1.f18428a;
                if (abstractC11316hl0 != null) {
                    abstractC11316hl0.m30122r0();
                } else {
                    mo6164s0(null);
                }
            }
        }
    }
}
