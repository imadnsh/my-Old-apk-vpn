package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DL0 {

    /* renamed from: a */
    public final InterfaceC12724qL1 f2592a;

    /* renamed from: b */
    public final C1761ab f2593b;

    /* renamed from: c */
    public final O31 f2594c;

    public DL0(InterfaceC12724qL1 interfaceC12724qL1, C1761ab c1761ab) {
        this.f2592a = interfaceC12724qL1;
        this.f2593b = c1761ab;
        long[] jArr = XL1.f17624a;
        this.f2594c = new O31();
    }

    /* renamed from: a */
    public final Function2 m1493a(int i, Object obj, Object obj2) {
        O31 o31 = this.f2594c;
        CL0 cl0 = (CL0) o31.m5135g(obj);
        if (cl0 != null && cl0.f1809c == i && AbstractC10379bz0.m10859k(cl0.f1808b, obj2)) {
            C8352wB c8352wB = cl0.f1810d;
            if (c8352wB != null) {
                return c8352wB;
            }
            C8352wB c8352wB2 = new C8352wB(new C6719hq(8, cl0.f1811e, cl0), true, 818252804);
            cl0.f1810d = c8352wB2;
            return c8352wB2;
        }
        CL0 cl02 = new CL0(this, i, obj, obj2);
        o31.m5141m(obj, cl02);
        C8352wB c8352wB3 = cl02.f1810d;
        if (c8352wB3 != null) {
            return c8352wB3;
        }
        C8352wB c8352wB4 = new C8352wB(new C6719hq(8, this, cl02), true, 818252804);
        cl02.f1810d = c8352wB4;
        return c8352wB4;
    }

    /* renamed from: b */
    public final Object m1494b(Object obj) {
        if (obj == null) {
            return null;
        }
        CL0 cl0 = (CL0) this.f2594c.m5135g(obj);
        if (cl0 != null) {
            return cl0.f1808b;
        }
        EL0 el0 = (EL0) this.f2593b.invoke();
        int mo1855d = el0.mo1855d(obj);
        if (mo1855d != -1) {
            return el0.mo1854c(mo1855d);
        }
        return null;
    }
}
