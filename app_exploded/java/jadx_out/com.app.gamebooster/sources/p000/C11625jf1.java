package p000;

/* renamed from: jf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11625jf1 extends S80 {

    /* renamed from: d */
    public static final C11625jf1 f50183d = new C11625jf1(0, 2, 1);

    @Override // p000.S80
    /* renamed from: c */
    public final void mo263c(C0997Ow c0997Ow, InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1) {
        C1009P7 c1009p7 = (C1009P7) c0997Ow.m5449f(0);
        Object m5449f = c0997Ow.m5449f(1);
        if (m5449f instanceof C13692wG1) {
            C13692wG1 c13692wG1 = (C13692wG1) m5449f;
            c13366uG1.f58320e.m8107b(c13692wG1);
            c13366uG1.f58319d.m5519a(c13692wG1);
        }
        if (c11602jW1.f50057n != 0) {
            AbstractC6613gC.m29747a("Can only append a slot if not current inserting");
        }
        int i = c11602jW1.f50052i;
        int i2 = c11602jW1.f50053j;
        int m31564c = c11602jW1.m31564c(c1009p7);
        int m31568g = c11602jW1.m31568g(c11602jW1.m31578r(m31564c + 1), c11602jW1.f50045b);
        c11602jW1.f50052i = m31568g;
        c11602jW1.f50053j = m31568g;
        c11602jW1.m31584x(1, m31564c);
        if (i >= m31568g) {
            i++;
            i2++;
        }
        c11602jW1.f50046c[m31568g] = m5449f;
        c11602jW1.f50052i = i;
        c11602jW1.f50053j = i2;
    }
}
