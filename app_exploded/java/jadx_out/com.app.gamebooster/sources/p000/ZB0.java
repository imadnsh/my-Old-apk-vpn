package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZB0 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final ZB0 f19073a = new ZB0();

    /* renamed from: b */
    public static final C9823Vr1 f19074b;

    static {
        C9553Qr1 c9553Qr1 = C9553Qr1.f12733n;
        if (AbstractC13814x12.m35599K0("kotlinx.serialization.json.JsonLiteral")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Object it = ((IV0) AbstractC9985Yr1.f18854a.values()).iterator();
        while (((FV0) it).hasNext()) {
            InterfaceC14014yF0 interfaceC14014yF0 = (InterfaceC14014yF0) ((DV0) it).next();
            if ("kotlinx.serialization.json.JsonLiteral".equals(interfaceC14014yF0.getDescriptor().mo113i())) {
                throw new IllegalArgumentException(AbstractC13977y12.m35973e0("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists " + IF1.f6249a.mo3768b(interfaceC14014yF0.getClass()).mo8168i() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
        f19074b = new C9823Vr1("kotlinx.serialization.json.JsonLiteral", c9553Qr1);
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        OB0 mo3752g = QF0.m5982n(interfaceC0415GM).mo3752g();
        if (mo3752g instanceof YB0) {
            return (YB0) mo3752g;
        }
        StringBuilder sb = new StringBuilder("Unexpected JSON element, expected JsonLiteral, had ");
        throw C10987fk0.m29563f(mo3752g.toString(), AbstractC8323vk.m35199j(IF1.f6249a, mo3752g.getClass(), sb), -1);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f19074b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        YB0 yb0 = (YB0) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(yb0, "value");
        String str = yb0.f18338c;
        QF0.m5983o(i00);
        if (yb0.f18336a) {
            i00.mo3395E(str);
            return;
        }
        AQ1 aq1 = yb0.f18337b;
        if (aq1 != null) {
            i00.mo3400i(aq1).mo3395E(str);
            return;
        }
        Long m1737x0 = E12.m1737x0(str);
        if (m1737x0 != null) {
            i00.mo3402r(m1737x0.longValue());
            return;
        }
        C11798ki2 m8920T = AbstractC1676ZI.m8920T(str);
        if (m8920T != null) {
            i00.mo3400i(C12452oi2.f54234b).mo3402r(m8920T.f51079a);
            return;
        }
        Double m1439h0 = D12.m1439h0(str);
        if (m1439h0 != null) {
            i00.mo3398f(m1439h0.doubleValue());
            return;
        }
        Boolean m35627m1 = AbstractC13814x12.m35627m1(str);
        if (m35627m1 != null) {
            i00.mo3407x(m35627m1.booleanValue());
        } else {
            i00.mo3395E(str);
        }
    }
}
