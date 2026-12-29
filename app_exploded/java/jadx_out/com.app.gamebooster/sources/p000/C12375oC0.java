package p000;

/* renamed from: oC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12375oC0 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C12375oC0 f53832a = new C12375oC0();

    /* renamed from: b */
    public static final CQ1 f53833b = AbstractC9028Gz0.m2847E("kotlinx.serialization.json.JsonPrimitive", C9553Qr1.f12733n, new AQ1[0]);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        OB0 mo3752g = QF0.m5982n(interfaceC0415GM).mo3752g();
        if (mo3752g instanceof AbstractC11723kC0) {
            return (AbstractC11723kC0) mo3752g;
        }
        StringBuilder sb = new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had ");
        throw C10987fk0.m29563f(mo3752g.toString(), AbstractC8323vk.m35199j(IF1.f6249a, mo3752g.getClass(), sb), -1);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f53833b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(abstractC11723kC0, "value");
        QF0.m5983o(i00);
        if (abstractC11723kC0 instanceof C10255bC0) {
            i00.mo3405v(C10582dC0.f43237a, C10255bC0.INSTANCE);
        } else {
            i00.mo3405v(ZB0.f19073a, (YB0) abstractC11723kC0);
        }
    }
}
