package p000;

/* renamed from: uC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13356uC0 implements InterfaceC14014yF0 {
    private final InterfaceC14014yF0 tSerializer;

    public AbstractC13356uC0(C8726Bj0 c8726Bj0) {
        this.tSerializer = c8726Bj0;
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        JB0 m5982n = QF0.m5982n(interfaceC0415GM);
        return m5982n.mo3751d().m34607a(this.tSerializer, transformDeserialize(m5982n.mo3752g()));
    }

    @Override // p000.InterfaceC14014yF0
    public AQ1 getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(obj, "value");
        VB0 m5983o = QF0.m5983o(i00);
        AbstractC13190tB0 mo7592d = m5983o.mo7592d();
        InterfaceC14014yF0 interfaceC14014yF0 = this.tSerializer;
        AbstractC10379bz0.m10865q(mo7592d, "json");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        YE1 ye1 = new YE1();
        new C12212nC0(mo7592d, new C12479or1(ye1, 4), 1).mo3405v(interfaceC14014yF0, obj);
        Object obj2 = ye1.f18428a;
        if (obj2 != null) {
            m5983o.mo7593y(transformSerialize((OB0) obj2));
        } else {
            AbstractC10379bz0.m10851d0("result");
            throw null;
        }
    }

    public abstract OB0 transformDeserialize(OB0 ob0);

    public OB0 transformSerialize(OB0 ob0) {
        AbstractC10379bz0.m10865q(ob0, "element");
        return ob0;
    }
}
