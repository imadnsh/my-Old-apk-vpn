package p000;

/* renamed from: Nf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9367Nf1 extends S80 {

    /* renamed from: d */
    public static final C9367Nf1 f10368d = new C9367Nf1(1, 0, 2);

    @Override // p000.S80
    /* renamed from: c */
    public final void mo263c(C0997Ow c0997Ow, InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1) {
        int m5448e = c0997Ow.m5448e(0);
        int i = c11602jW1.f50065v;
        int m31554N = c11602jW1.m31554N(c11602jW1.m31578r(i), c11602jW1.f50045b);
        int m31568g = c11602jW1.m31568g(c11602jW1.m31578r(i + 1), c11602jW1.f50045b);
        for (int max = Math.max(m31554N, m31568g - m5448e); max < m31568g; max++) {
            Object obj = c11602jW1.f50046c[c11602jW1.m31569h(max)];
            if (obj instanceof C13692wG1) {
                c13366uG1.m34868e((C13692wG1) obj);
            } else if (obj instanceof ND1) {
                ((ND1) obj).m4906d();
            }
        }
        if (m5448e <= 0) {
            AbstractC6613gC.m29747a("Check failed");
        }
        int i2 = c11602jW1.f50065v;
        int m31554N2 = c11602jW1.m31554N(c11602jW1.m31578r(i2), c11602jW1.f50045b);
        int m31568g2 = c11602jW1.m31568g(c11602jW1.m31578r(i2 + 1), c11602jW1.f50045b) - m5448e;
        if (m31568g2 < m31554N2) {
            AbstractC6613gC.m29747a("Check failed");
        }
        c11602jW1.m31550J(m31568g2, m5448e, i2);
        int i3 = c11602jW1.f50052i;
        if (i3 >= m31554N2) {
            c11602jW1.f50052i = i3 - m5448e;
        }
    }
}
