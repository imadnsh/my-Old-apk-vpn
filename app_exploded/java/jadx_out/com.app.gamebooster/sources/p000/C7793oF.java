package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: oF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7793oF {

    /* renamed from: a */
    public final C11930lX1 f53875a = new C11930lX1();

    /* renamed from: b */
    public static void m32956b(C7793oF c7793oF, Function2 function2, C8352wB c8352wB, InterfaceC13254te0 interfaceC13254te0, int i) {
        if ((i & 8) != 0) {
            c8352wB = null;
        }
        c7793oF.f53875a.add(new C8352wB(new FL0(function2, c7793oF, c8352wB, interfaceC13254te0), true, -1789283891));
    }

    /* renamed from: a */
    public final void m32957a(C7726nF c7726nF, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-798501095);
        int i2 = (c6548fC.m29349f(c7726nF) ? 4 : 2) | i | (c6548fC.m29349f(this) ? 32 : 16);
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            C11930lX1 c11930lX1 = this.f53875a;
            int size = c11930lX1.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((InterfaceC9040He0) c11930lX1.get(i3)).invoke(c7726nF, c6548fC, Integer.valueOf(i2 & 14));
            }
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6719hq(this, c7726nF, i, 3);
        }
    }
}
