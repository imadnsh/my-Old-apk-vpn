package p000;

import kotlinx.serialization.json.internal.JsonDecodingException;

/* renamed from: dC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10582dC0 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C10582dC0 f43237a = new C10582dC0();

    /* renamed from: b */
    public static final CQ1 f43238b = AbstractC9028Gz0.m2847E("kotlinx.serialization.json.JsonNull", FQ1.f4233g, new AQ1[0]);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        QF0.m5982n(interfaceC0415GM);
        if (interfaceC0415GM.mo2179C()) {
            throw new JsonDecodingException("Expected 'null' literal");
        }
        return C10255bC0.INSTANCE;
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f43238b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q((C10255bC0) obj, "value");
        QF0.m5983o(i00);
        i00.mo3404u();
    }
}
