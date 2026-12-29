package p000;

/* renamed from: Wy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC9890Wy0 extends AbstractC11039g11 implements InterfaceC12227nJ0 {

    /* renamed from: a */
    public final /* synthetic */ int f17333a;

    public int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        switch (this.f17333a) {
        }
        return interfaceC9674Sy0.mo937c(i);
    }

    @Override // p000.InterfaceC12227nJ0
    public int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        switch (this.f17333a) {
        }
        return interfaceC9674Sy0.mo935N(i);
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        long mo6550r0 = mo6550r0(interfaceC11440iX0, j);
        if (mo6551s0()) {
            mo6550r0 = AbstractC8158tE.m34615e(j, mo6550r0);
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(mo6550r0);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C8254ui(mo936P, 2));
    }

    public int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        switch (this.f17333a) {
        }
        return interfaceC9674Sy0.mo932E(i);
    }

    @Override // p000.InterfaceC12227nJ0
    public int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        switch (this.f17333a) {
        }
        return interfaceC9674Sy0.mo934L(i);
    }

    /* renamed from: r0 */
    public abstract long mo6550r0(InterfaceC11440iX0 interfaceC11440iX0, long j);

    /* renamed from: s0 */
    public abstract boolean mo6551s0();
}
