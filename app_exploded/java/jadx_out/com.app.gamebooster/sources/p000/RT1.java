package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RT1 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final RT1 f13137a = new RT1();

    /* renamed from: b */
    public static final C9823Vr1 f13138b = new C9823Vr1("kotlin.Short", C9553Qr1.f12732m);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return Short.valueOf(interfaceC0415GM.mo2200p());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f13138b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        short shortValue = ((Number) obj).shortValue();
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3406w(shortValue);
    }
}
