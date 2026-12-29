package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Qd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1108Qd implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f12559a;

    /* renamed from: b */
    public final AbstractC11247hI0 f12560b;

    public /* synthetic */ C1108Qd(AbstractC11247hI0 abstractC11247hI0, int i) {
        this.f12559a = i;
        this.f12560b = abstractC11247hI0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f12559a;
        AbstractC11247hI0 abstractC11247hI0 = this.f12560b;
        switch (i) {
            case 0:
                InterfaceC12998s11 interfaceC12998s11 = (InterfaceC12998s11) obj;
                AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
                AbstractC11247hI0 mo3720e = interfaceC12998s11.mo3720e();
                Rl2 rl2 = Rl2.f13333c;
                return mo3720e.m30012h(abstractC11247hI0.m30022v());
            default:
                C12352o41 c12352o41 = (C12352o41) obj;
                C13161t11 m30016l = abstractC11247hI0.m30016l();
                C9576Rc0 c9576Rc0 = GZ1.f5082l;
                DM0 dm0 = ((BM0) m30016l.mo3719L(c9576Rc0)).f1004h;
                if (dm0 == null) {
                    AbstractC11247hI0.m30002a(11);
                    throw null;
                }
                InterfaceC8602zx mo388e = dm0.mo388e(c12352o41, T81.f14491a);
                if (mo388e == null) {
                    throw new AssertionError("Built-in class " + c9576Rc0.m6438a(c12352o41) + " is not found");
                }
                if (mo388e instanceof InterfaceC6464dx) {
                    return (InterfaceC6464dx) mo388e;
                }
                throw new AssertionError("Must be a class descriptor " + c12352o41 + ", but was " + mo388e);
        }
    }
}
