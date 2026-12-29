package p000;

import androidx.compose.material3.C1788c;

/* renamed from: jJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC11576jJ1 {

    /* renamed from: a */
    public static final D02 f49922a = new D02(C11972lm1.f51801n);

    /* renamed from: b */
    public static final C1602YC f49923b = new C1602YC(C11972lm1.f51800m);

    /* renamed from: c */
    public static final C1788c f49924c;

    /* renamed from: d */
    public static final C1788c f49925d;

    static {
        long j = C8604zz.f62154g;
        f49924c = new C1788c(true, Float.NaN, j);
        f49925d = new C1788c(false, Float.NaN, j);
    }

    /* renamed from: a */
    public static final InterfaceC9072Hu0 m31480a(float f, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        InterfaceC9072Hu0 c1788c;
        boolean z = true;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 2) != 0) {
            f = Float.NaN;
        }
        long j = C8604zz.f62154g;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29337Y(-1280632857);
        if (((Boolean) c6548fC.m29357j(f49922a)).booleanValue()) {
            C11952lf2 c11952lf2 = AbstractC11739kJ1.f50757a;
            V31 m31653N = AbstractC11621je0.m31653N(new C8604zz(j), c6548fC);
            boolean z3 = (((i & 14) ^ 6) > 4 && c6548fC.m29351g(z2)) || (i & 6) == 4;
            if ((((i & 112) ^ 48) <= 32 || !c6548fC.m29343c(f)) && (i & 48) != 32) {
                z = false;
            }
            boolean z4 = z3 | z;
            Object m29325L = c6548fC.m29325L();
            if (z4 || m29325L == C1472WB.f16785a) {
                m29325L = new C8899Eo1(z2, f, m31653N);
                c6548fC.m29358j0(m29325L);
            }
            c1788c = (C8899Eo1) m29325L;
        } else if (C0432GV.m2636b(f, Float.NaN) && C8604zz.m36409c(j, j)) {
            c1788c = z2 ? f49924c : f49925d;
        } else {
            c1788c = new C1788c(z2, f, j);
        }
        c6548fC.m29367p(false);
        return c1788c;
    }
}
