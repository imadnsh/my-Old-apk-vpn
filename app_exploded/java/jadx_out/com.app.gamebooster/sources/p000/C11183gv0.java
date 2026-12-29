package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: gv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11183gv0 {

    /* renamed from: a */
    public final X31 f45918a = new X31(new C10694dv0[16]);

    /* renamed from: b */
    public final C9433Ol1 f45919b = AbstractC11621je0.m31648I(Boolean.FALSE);

    /* renamed from: c */
    public long f45920c = Long.MIN_VALUE;

    /* renamed from: d */
    public final C9433Ol1 f45921d = AbstractC11621je0.m31648I(Boolean.TRUE);

    /* renamed from: a */
    public final void m29864a(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-318043801);
        int i2 = (c6548fC.m29353h(this) ? 4 : 2) | i;
        if (c6548fC.m29327O(i2 & 1, (i2 & 3) != 2)) {
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                m29325L = AbstractC11621je0.m31648I(null);
                c6548fC.m29358j0(m29325L);
            }
            V31 v31 = (V31) m29325L;
            if (((Boolean) this.f45921d.getValue()).booleanValue() || ((Boolean) this.f45919b.getValue()).booleanValue()) {
                c6548fC.m29337Y(-144841960);
                boolean m29353h = c6548fC.m29353h(this);
                Object m29325L2 = c6548fC.m29325L();
                if (m29353h || m29325L2 == z81) {
                    m29325L2 = new C11020fv0(v31, this, null);
                    c6548fC.m29358j0(m29325L2);
                }
                AbstractC9028Gz0.m2883h(c6548fC, this, (Function2) m29325L2);
            } else {
                c6548fC.m29337Y(-151918981);
            }
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C2025ca(this, i, 6);
        }
    }
}
