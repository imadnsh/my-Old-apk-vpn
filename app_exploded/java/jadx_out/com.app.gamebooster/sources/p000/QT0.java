package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QT0 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final QT0 f12489a = new QT0();

    /* renamed from: b */
    public static final C9823Vr1 f12490b = new C9823Vr1("kotlin.Long", C9553Qr1.f12731l);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return Long.valueOf(interfaceC0415GM.mo2198m());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f12490b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        long longValue = ((Number) obj).longValue();
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3402r(longValue);
    }
}
