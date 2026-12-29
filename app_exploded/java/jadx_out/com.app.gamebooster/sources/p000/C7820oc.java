package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: oc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7820oc extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f54089i;

    /* renamed from: j */
    public final /* synthetic */ C7901pc f54090j;

    /* renamed from: k */
    public final /* synthetic */ long f54091k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7820oc(C7901pc c7901pc, long j, int i) {
        super(1);
        this.f54089i = i;
        this.f54090j = c7901pc;
        this.f54091k = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        InterfaceC10896f80 interfaceC10896f80;
        long j2;
        switch (this.f54089i) {
            case 0:
                Xd2 xd2 = (Xd2) obj;
                Object mo8232c = xd2.mo8232c();
                C7901pc c7901pc = this.f54090j;
                if (AbstractC10379bz0.m10859k(mo8232c, c7901pc.f54934d.mo8232c())) {
                    j = C9024Gx0.m2832a(c7901pc.f54935e, AbstractC6575fc.f45069a) ? this.f54091k : c7901pc.f54935e;
                } else {
                    InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) c7901pc.f54934d.f55691c.m5135g(xd2.mo8232c());
                    j = interfaceC10548d02 != null ? ((C9024Gx0) interfaceC10548d02.getValue()).f5379a : 0L;
                }
                InterfaceC10548d02 interfaceC10548d022 = (InterfaceC10548d02) c7901pc.f54934d.f55691c.m5135g(xd2.mo8230a());
                long j3 = interfaceC10548d022 != null ? ((C9024Gx0) interfaceC10548d022.getValue()).f5379a : 0L;
                BV1 bv1 = (BV1) c7901pc.f54933c.getValue();
                return (bv1 == null || (interfaceC10896f80 = (InterfaceC10896f80) bv1.f1109a.invoke(new C9024Gx0(j), new C9024Gx0(j3))) == null) ? AbstractC0677K8.m4049x0(400.0f, 5, null) : interfaceC10896f80;
            default:
                C7901pc c7901pc2 = this.f54090j;
                if (AbstractC10379bz0.m10859k(obj, c7901pc2.f54934d.mo8232c())) {
                    j2 = C9024Gx0.m2832a(c7901pc2.f54935e, AbstractC6575fc.f45069a) ? this.f54091k : c7901pc2.f54935e;
                } else {
                    InterfaceC10548d02 interfaceC10548d023 = (InterfaceC10548d02) c7901pc2.f54934d.f55691c.m5135g(obj);
                    j2 = interfaceC10548d023 != null ? ((C9024Gx0) interfaceC10548d023.getValue()).f5379a : 0L;
                }
                return new C9024Gx0(j2);
        }
    }
}
