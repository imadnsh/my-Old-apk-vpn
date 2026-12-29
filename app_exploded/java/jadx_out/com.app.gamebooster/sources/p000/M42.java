package p000;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M42 extends AbstractC11039g11 implements InterfaceC12227nJ0, InterfaceC14232ze2 {

    /* renamed from: a */
    public InterfaceC11994lt2 f9160a;

    /* renamed from: b */
    public InterfaceC11994lt2 f9161b;

    /* renamed from: c */
    public InterfaceC11994lt2 f9162c;

    /* renamed from: d */
    public Yt2 f9163d;

    /* renamed from: e */
    public Xt2 f9164e;

    @Override // p000.InterfaceC14232ze2
    /* renamed from: c */
    public final Object mo708c() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        int mo2378d = this.f9161b.mo2378d(interfaceC12584pX0, interfaceC12584pX0.getLayoutDirection()) - this.f9160a.mo2378d(interfaceC12584pX0, interfaceC12584pX0.getLayoutDirection());
        int mo2375a = this.f9161b.mo2375a(interfaceC12584pX0) - this.f9160a.mo2375a(interfaceC12584pX0);
        int mo2376b = (this.f9161b.mo2376b(interfaceC12584pX0, interfaceC12584pX0.getLayoutDirection()) - this.f9160a.mo2376b(interfaceC12584pX0, interfaceC12584pX0.getLayoutDirection())) + mo2378d;
        int mo2377c = (this.f9161b.mo2377c(interfaceC12584pX0) - this.f9160a.mo2377c(interfaceC12584pX0)) + mo2375a;
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34619i(-mo2376b, -mo2377c, j));
        return interfaceC12584pX0.mo3059R(AbstractC8158tE.m34617g(mo936P.f44409a + mo2376b, j), AbstractC8158tE.m34616f(mo936P.f44410b + mo2377c, j), C13157t00.f57499a, new C10048Zw0(mo936P, mo2378d, mo2375a, 0));
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        View m2920U = H02.m2920U(this);
        WeakHashMap weakHashMap = Xt2.f18073w;
        Xt2 m36205l = C14084yj1.m36205l(m2920U);
        m36205l.m8292a(m2920U);
        this.f9163d.getClass();
        C0504Hb c0504Hb = m36205l.f18076c;
        if (!AbstractC10379bz0.m10859k(c0504Hb, this.f9162c)) {
            this.f9162c = c0504Hb;
            m4620r0();
        }
        this.f9164e = m36205l;
        AbstractC9028Gz0.m2872b0(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new C9832Vw0(this, 1));
        m4620r0();
        super.onAttach();
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        View m2920U = H02.m2920U(this);
        Xt2 xt2 = this.f9164e;
        if (xt2 != null) {
            int i = xt2.f18094u - 1;
            xt2.f18094u = i;
            if (i == 0) {
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                AbstractC12631pn2.m33424m(m2920U, null);
                AbstractC13935xn2.m35859s(m2920U, null);
                m2920U.removeOnAttachStateChangeListener(xt2.f18095v);
            }
        }
        this.f9161b = this.f9160a;
        AbstractC9028Gz0.m2876d0(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new C9832Vw0(this, 0));
        super.onDetach();
    }

    @Override // p000.AbstractC11039g11
    public final void onReset() {
        super.onReset();
        this.f9160a = QF0.f12353e;
    }

    /* renamed from: r0 */
    public final void m4620r0() {
        this.f9161b = new Si2(this.f9160a, this.f9162c);
        AbstractC9028Gz0.m2876d0(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new C9832Vw0(this, 0));
        IK1.m3494s0(this).m9466G();
    }
}
