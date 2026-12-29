package p000;

import androidx.compose.foundation.layout.AbstractC1783b;

/* renamed from: uq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13453uq0 {

    /* renamed from: a */
    public static final InterfaceC11202h11 f58675a = AbstractC1783b.m9433l(C10713e11.f43760a, AbstractC13127sq0.f57267a);

    /* renamed from: a */
    public static final void m34995a(C9714Tr0 c9714Tr0, String str, InterfaceC11202h11 interfaceC11202h11, long j, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        String str2;
        InterfaceC11202h11 interfaceC11202h112;
        long j2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-126890956);
        int i4 = (c6548fC.m29349f(c9714Tr0) ? 4 : 2) | i | (c6548fC.m29349f(str) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (c6548fC.m29349f(interfaceC11202h11) ? 256 : 128);
        }
        int i6 = i3 | 1024;
        if ((i6 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            j2 = j;
            interfaceC11202h112 = interfaceC11202h11;
            str2 = str;
        } else {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                if (i5 != 0) {
                    interfaceC11202h11 = C10713e11.f43760a;
                }
                j = ((C8604zz) c6548fC.m29357j(AbstractC0544IE.f6244a)).f62156a;
            } else {
                c6548fC.m29330R();
            }
            int i7 = i6 & (-7169);
            InterfaceC11202h11 interfaceC11202h113 = interfaceC11202h11;
            long j3 = j;
            c6548fC.m29368q();
            m34996b(FB1.m2175y0(c9714Tr0, c6548fC), str, interfaceC11202h113, j3, c6548fC, (i7 & 112) | 8 | (i7 & 896));
            str2 = str;
            interfaceC11202h112 = interfaceC11202h113;
            j2 = j3;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C13290tq0(c9714Tr0, str2, interfaceC11202h112, j2, i, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0107, code lost:
    
        if (java.lang.Float.isInfinite(p000.C12417oV1.m33003b(r1)) != false) goto L78;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34996b(p000.AbstractC11317hl1 r16, java.lang.String r17, p000.InterfaceC11202h11 r18, long r19, p000.InterfaceC1537XB r21, int r22) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13453uq0.m34996b(hl1, java.lang.String, h11, long, XB, int):void");
    }
}
