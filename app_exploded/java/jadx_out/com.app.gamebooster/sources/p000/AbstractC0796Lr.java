package p000;

/* renamed from: Lr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0796Lr {

    /* renamed from: a */
    public static final C13273tk1 f8978a;

    /* renamed from: b */
    public static final float f8979b;

    /* renamed from: c */
    public static final float f8980c;

    /* renamed from: d */
    public static final float f8981d;

    static {
        float f = 24;
        float f2 = 8;
        new C13273tk1(f, f2, f, f2);
        float f3 = 16;
        H02.m2930c(f3, f2, f, f2);
        float f4 = 12;
        f8978a = new C13273tk1(f4, f2, f4, f2);
        H02.m2930c(f4, f2, f3, f2);
        f8979b = 58;
        f8980c = 40;
        int i = J70.f6845a;
        f8981d = f2;
    }

    /* renamed from: a */
    public static C0729Kr m4555a(C0737Kz c0737Kz) {
        C0729Kr c0729Kr = c0737Kz.f8320K;
        if (c0729Kr != null) {
            return c0729Kr;
        }
        long j = C8604zz.f62153f;
        C0729Kr c0729Kr2 = new C0729Kr(j, AbstractC0868Mz.m4875b(c0737Kz, 26), j, C8604zz.m36408b(0.38f, AbstractC0868Mz.m4875b(c0737Kz, 18)));
        c0737Kz.f8320K = c0729Kr2;
        return c0729Kr2;
    }

    /* renamed from: b */
    public static C0729Kr m4556b(long j, long j2, InterfaceC1537XB interfaceC1537XB, int i) {
        long j3 = (i & 1) != 0 ? C8604zz.f62154g : j;
        long j4 = C8604zz.f62154g;
        C0729Kr m4555a = m4555a((C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(AbstractC0868Mz.f9806a));
        if (j3 == 16) {
            j3 = m4555a.f8227a;
        }
        long j5 = j3;
        long j6 = j2 != 16 ? j2 : m4555a.f8228b;
        long j7 = j4 != 16 ? j4 : m4555a.f8229c;
        if (j4 == 16) {
            j4 = m4555a.f8230d;
        }
        return new C0729Kr(j5, j6, j7, j4);
    }
}
