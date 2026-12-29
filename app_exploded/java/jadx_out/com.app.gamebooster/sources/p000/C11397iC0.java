package p000;

import java.util.Map;

/* renamed from: iC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11397iC0 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C11397iC0 f46982a = new C11397iC0();

    /* renamed from: b */
    public static final C11234hC0 f46983b = C11234hC0.f46160b;

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        QF0.m5982n(interfaceC0415GM);
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new C10908fC0((Map) AbstractC10379bz0.m10848c(TB0.f14540a).deserialize(interfaceC0415GM));
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f46983b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C10908fC0 c10908fC0 = (C10908fC0) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c10908fC0, "value");
        QF0.m5983o(i00);
        C13488v12 c13488v12 = C13488v12.f58779a;
        AbstractC10379bz0.m10848c(TB0.f14540a).serialize(i00, c10908fC0);
    }
}
