package p000;

/* renamed from: of1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12442of1 extends S80 {

    /* renamed from: d */
    public static final C12442of1 f54180d = new C12442of1(0, 2, 1);

    @Override // p000.S80
    /* renamed from: c */
    public final void mo263c(C0997Ow c0997Ow, InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1) {
        int i;
        C8862Dx0 c8862Dx0 = (C8862Dx0) c0997Ow.m5449f(0);
        int m31564c = c11602jW1.m31564c((C1009P7) c0997Ow.m5449f(1));
        if (c11602jW1.f50063t >= m31564c) {
            AbstractC6613gC.m29747a("Check failed");
        }
        AbstractC10379bz0.m10834Q(c11602jW1, interfaceC8521yh, m31564c);
        int i2 = c11602jW1.f50063t;
        int i3 = c11602jW1.f50065v;
        while (i3 >= 0 && !c11602jW1.m31585y(i3)) {
            i3 = c11602jW1.m31545E(i3, c11602jW1.f50045b);
        }
        int i4 = i3 + 1;
        int i5 = 0;
        while (i4 < i2) {
            if (c11602jW1.m31582v(i2, i4)) {
                if (c11602jW1.m31585y(i4)) {
                    i5 = 0;
                }
                i4++;
            } else {
                i5 += c11602jW1.m31585y(i4) ? 1 : c11602jW1.f50045b[(c11602jW1.m31578r(i4) * 5) + 1] & 67108863;
                i4 += c11602jW1.m31581u(i4);
            }
        }
        while (true) {
            i = c11602jW1.f50063t;
            if (i >= m31564c) {
                break;
            }
            if (c11602jW1.m31582v(m31564c, i)) {
                int i6 = c11602jW1.f50063t;
                if (i6 < c11602jW1.f50064u && (c11602jW1.f50045b[(c11602jW1.m31578r(i6) * 5) + 1] & 1073741824) != 0) {
                    interfaceC8521yh.mo248n(c11602jW1.m31544D(c11602jW1.f50063t));
                    i5 = 0;
                }
                c11602jW1.m31556P();
            } else {
                i5 += c11602jW1.m31552L();
            }
        }
        if (i != m31564c) {
            AbstractC6613gC.m29747a("Check failed");
        }
        c8862Dx0.f3025a = i5;
    }
}
