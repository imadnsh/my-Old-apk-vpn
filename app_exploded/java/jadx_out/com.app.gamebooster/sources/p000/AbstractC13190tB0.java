package p000;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: tB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC13190tB0 {

    /* renamed from: d */
    public static final C13027sB0 f57600d = new C13027sB0(new EB0(false, false, false, false, true, "    ", "type", true, EnumC7503jx.f50497b), AbstractC12586pY0.f54873d);

    /* renamed from: a */
    public final EB0 f57601a;

    /* renamed from: b */
    public final C14084yj1 f57602b;

    /* renamed from: c */
    public final C13893xZ1 f57603c = new C13893xZ1(14);

    public AbstractC13190tB0(EB0 eb0, C14084yj1 c14084yj1) {
        this.f57601a = eb0;
        this.f57602b = c14084yj1;
    }

    /* renamed from: a */
    public final Object m34607a(InterfaceC14014yF0 interfaceC14014yF0, OB0 ob0) {
        InterfaceC0415GM c12049mC0;
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "deserializer");
        AbstractC10379bz0.m10865q(ob0, "element");
        String str = null;
        if (ob0 instanceof C10908fC0) {
            c12049mC0 = new C13519vC0(this, (C10908fC0) ob0, str, 12);
        } else if (ob0 instanceof C14005yB0) {
            c12049mC0 = new C13682wC0(this, (C14005yB0) ob0);
        } else {
            if (!(ob0 instanceof YB0) && !ob0.equals(C10255bC0.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            c12049mC0 = new C12049mC0(this, (AbstractC11723kC0) ob0, null);
        }
        return c12049mC0.mo2204t(interfaceC14014yF0);
    }

    /* renamed from: b */
    public final Object m34608b(InterfaceC14014yF0 interfaceC14014yF0, String str) {
        AbstractC10379bz0.m10865q(str, "string");
        C12836r12 c12836r12 = new C12836r12(str);
        Object mo2204t = new C11529j12(this, Qv2.f12784c, c12836r12, interfaceC14014yF0.getDescriptor()).mo2204t(interfaceC14014yF0);
        c12836r12.m10917o();
        return mo2204t;
    }

    /* renamed from: c */
    public final String m34609c(InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        C6454dm c6454dm = new C6454dm(6, false);
        C1386Uv c1386Uv = C1386Uv.f15858c;
        c6454dm.f43602c = c1386Uv.m8279b(128);
        try {
            Y51.m8436u(this, c6454dm, interfaceC14014yF0, obj);
            String c6454dm2 = c6454dm.toString();
            char[] cArr = (char[]) c6454dm.f43602c;
            c1386Uv.getClass();
            AbstractC10379bz0.m10865q(cArr, "array");
            c1386Uv.m8278a(cArr);
            return c6454dm2;
        } catch (Throwable th) {
            C1386Uv c1386Uv2 = C1386Uv.f15858c;
            char[] cArr2 = (char[]) c6454dm.f43602c;
            c1386Uv2.getClass();
            AbstractC10379bz0.m10865q(cArr2, "array");
            c1386Uv2.m8278a(cArr2);
            throw th;
        }
    }
}
