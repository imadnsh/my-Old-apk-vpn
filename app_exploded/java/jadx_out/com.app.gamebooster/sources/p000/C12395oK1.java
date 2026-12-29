package p000;

import java.util.ArrayList;

/* renamed from: oK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12395oK1 {

    /* renamed from: a */
    public Ws2 f53919a;

    /* renamed from: b */
    public ArrayList f53920b;

    /* renamed from: a */
    public static long m32960a(C7534kR c7534kR, long j) {
        Ws2 ws2 = c7534kR.f50840d;
        ArrayList arrayList = c7534kR.f50847k;
        if (ws2 instanceof C9806Vj0) {
            return j;
        }
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            InterfaceC6628gR interfaceC6628gR = (InterfaceC6628gR) arrayList.get(i);
            if (interfaceC6628gR instanceof C7534kR) {
                C7534kR c7534kR2 = (C7534kR) interfaceC6628gR;
                if (c7534kR2.f50840d != ws2) {
                    j2 = Math.min(j2, m32960a(c7534kR2, c7534kR2.f50842f + j));
                }
            }
        }
        C7534kR c7534kR3 = ws2.f17230i;
        C7534kR c7534kR4 = ws2.f17229h;
        if (c7534kR != c7534kR3) {
            return j2;
        }
        long mo8025j = j - ws2.mo8025j();
        return Math.min(Math.min(j2, m32960a(c7534kR4, mo8025j)), mo8025j - c7534kR4.f50842f);
    }

    /* renamed from: b */
    public static long m32961b(C7534kR c7534kR, long j) {
        Ws2 ws2 = c7534kR.f50840d;
        ArrayList arrayList = c7534kR.f50847k;
        if (ws2 instanceof C9806Vj0) {
            return j;
        }
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            InterfaceC6628gR interfaceC6628gR = (InterfaceC6628gR) arrayList.get(i);
            if (interfaceC6628gR instanceof C7534kR) {
                C7534kR c7534kR2 = (C7534kR) interfaceC6628gR;
                if (c7534kR2.f50840d != ws2) {
                    j2 = Math.max(j2, m32961b(c7534kR2, c7534kR2.f50842f + j));
                }
            }
        }
        C7534kR c7534kR3 = ws2.f17229h;
        C7534kR c7534kR4 = ws2.f17230i;
        if (c7534kR != c7534kR3) {
            return j2;
        }
        long mo8025j = ws2.mo8025j() + j;
        return Math.max(Math.max(j2, m32961b(c7534kR4, mo8025j)), mo8025j - c7534kR4.f50842f);
    }
}
