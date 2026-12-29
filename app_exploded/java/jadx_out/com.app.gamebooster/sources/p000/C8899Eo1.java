package p000;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function2;

/* renamed from: Eo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8899Eo1 implements InterfaceC9072Hu0 {

    /* renamed from: a */
    public final boolean f3724a;

    /* renamed from: b */
    public final float f3725b;

    /* renamed from: c */
    public final V31 f3726c;

    public C8899Eo1(boolean z, float f, V31 v31) {
        this.f3724a = z;
        this.f3725b = f;
        this.f3726c = v31;
    }

    @Override // p000.InterfaceC9072Hu0
    /* renamed from: b */
    public final InterfaceC9126Iu0 mo2007b(InterfaceC9672Sx0 interfaceC9672Sx0, C6548fC c6548fC) {
        long mo5180b;
        c6548fC.m29337Y(988743187);
        InterfaceC12228nJ1 interfaceC12228nJ1 = (InterfaceC12228nJ1) c6548fC.m29357j(AbstractC12393oJ1.f53910a);
        V31 v31 = this.f3726c;
        if (((C8604zz) v31.getValue()).f62156a != 16) {
            c6548fC.m29337Y(762952444);
            c6548fC.m29367p(false);
            mo5180b = ((C8604zz) v31.getValue()).f62156a;
        } else {
            c6548fC.m29337Y(763010228);
            mo5180b = interfaceC12228nJ1.mo5180b(c6548fC);
            c6548fC.m29367p(false);
        }
        V31 m31653N = AbstractC11621je0.m31653N(new C8604zz(mo5180b), c6548fC);
        V31 m31653N2 = AbstractC11621je0.m31653N(interfaceC12228nJ1.mo5179a(c6548fC), c6548fC);
        c6548fC.m29337Y(331259447);
        ViewGroup m2895t = AbstractC9028Gz0.m2895t((View) c6548fC.m29357j(AbstractC1010P8.f11361f));
        boolean m29349f = c6548fC.m29349f(interfaceC9672Sx0) | c6548fC.m29349f(this) | c6548fC.m29349f(m2895t);
        Object m29325L = c6548fC.m29325L();
        Object obj = C1472WB.f16785a;
        if (m29349f || m29325L == obj) {
            Object c0237Da = new C0237Da(this.f3724a, this.f3725b, m31653N, m31653N2, m2895t);
            c6548fC.m29358j0(c0237Da);
            m29325L = c0237Da;
        }
        C0237Da c0237Da2 = (C0237Da) m29325L;
        c6548fC.m29367p(false);
        boolean m29349f2 = c6548fC.m29349f(interfaceC9672Sx0) | c6548fC.m29353h(c0237Da2);
        Object m29325L2 = c6548fC.m29325L();
        if (m29349f2 || m29325L2 == obj) {
            m29325L2 = new C10271bJ1(interfaceC9672Sx0, c0237Da2, null);
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2884i(c0237Da2, interfaceC9672Sx0, (Function2) m29325L2, c6548fC);
        c6548fC.m29367p(false);
        return c0237Da2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8899Eo1)) {
            return false;
        }
        C8899Eo1 c8899Eo1 = (C8899Eo1) obj;
        return this.f3724a == c8899Eo1.f3724a && C0432GV.m2636b(this.f3725b, c8899Eo1.f3725b) && this.f3726c.equals(c8899Eo1.f3726c);
    }

    public final int hashCode() {
        return this.f3726c.hashCode() + AbstractC8432xM.m35716b(this.f3725b, Boolean.hashCode(this.f3724a) * 31, 31);
    }
}
