package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class E10 implements InterfaceC11213h50 {
    @Override // p000.InterfaceC11213h50
    /* renamed from: a */
    public final int mo1718a() {
        return 2;
    }

    @Override // p000.InterfaceC11213h50
    /* renamed from: b */
    public final int mo1719b(InterfaceC7564kt interfaceC7564kt, InterfaceC7564kt interfaceC7564kt2, InterfaceC6464dx interfaceC6464dx) {
        AbstractC10379bz0.m10865q(interfaceC7564kt, "superDescriptor");
        AbstractC10379bz0.m10865q(interfaceC7564kt2, "subDescriptor");
        if (!(interfaceC7564kt2 instanceof C12369oA0)) {
            return 3;
        }
        C12369oA0 c12369oA0 = (C12369oA0) interfaceC7564kt2;
        if (!c12369oA0.getTypeParameters().isEmpty()) {
            return 3;
        }
        C14246zj1 m281i = C8673Aj1.m281i(interfaceC7564kt, interfaceC7564kt2);
        if ((m281i != null ? m281i.m36350b() : 0) != 0) {
            return 3;
        }
        List mo1413z = c12369oA0.mo1413z();
        AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
        Pd2 m34898o0 = AbstractC13386uQ1.m34898o0(AbstractC8207tz.m34787I0(mo1413z), C10.f1512b);
        AbstractC13206tI0 abstractC13206tI0 = c12369oA0.f18718h;
        AbstractC10379bz0.m10862n(abstractC13206tI0);
        U80 m34894k0 = AbstractC13386uQ1.m34894k0(AbstractC7626li.m32283b0(new InterfaceC12571pQ1[]{m34898o0, new C7826oi(abstractC13206tI0, 5)}));
        C11251hK0 c11251hK0 = c12369oA0.f18720j;
        C0840MX c0840mx = new C0840MX(AbstractC13386uQ1.m34894k0(AbstractC7626li.m32283b0(new InterfaceC12571pQ1[]{m34894k0, AbstractC8207tz.m34787I0(Uv2.m7485T(c11251hK0 != null ? c11251hK0.getType() : null))})));
        while (c0840mx.hasNext()) {
            AbstractC13206tI0 abstractC13206tI02 = (AbstractC13206tI0) c0840mx.next();
            if (!abstractC13206tI02.mo360l0().isEmpty() && !(abstractC13206tI02.mo6344v0() instanceof C12334ny1)) {
                return 3;
            }
        }
        InterfaceC7564kt interfaceC7564kt3 = (InterfaceC7564kt) interfaceC7564kt.mo910c(new Qg2(new C12171my1()));
        if (interfaceC7564kt3 == null) {
            return 3;
        }
        if (interfaceC7564kt3 instanceof AU1) {
            AU1 au1 = (AU1) interfaceC7564kt3;
            if (!au1.getTypeParameters().isEmpty()) {
                interfaceC7564kt3 = au1.mo192m0().mo7704r().build();
                AbstractC10379bz0.m10862n(interfaceC7564kt3);
            }
        }
        int m36350b = C8673Aj1.f475c.m293n(interfaceC7564kt3, interfaceC7564kt2, false).m36350b();
        AbstractC8432xM.m35737w(m36350b, "getResult(...)");
        return D10.f2359a[AbstractC0804Lz.m4582A(m36350b)] == 1 ? 1 : 3;
    }
}
