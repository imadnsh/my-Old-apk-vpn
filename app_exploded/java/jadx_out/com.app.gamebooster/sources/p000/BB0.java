package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class BB0 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final BB0 f899a = new BB0();

    /* renamed from: b */
    public static final AB0 f900b = AB0.f102b;

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        QF0.m5982n(interfaceC0415GM);
        return new C14005yB0((List) AbstractC10379bz0.m10844a(TB0.f14540a).deserialize(interfaceC0415GM));
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f900b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C14005yB0 c14005yB0 = (C14005yB0) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c14005yB0, "value");
        QF0.m5983o(i00);
        AbstractC10379bz0.m10844a(TB0.f14540a).serialize(i00, c14005yB0);
    }
}
