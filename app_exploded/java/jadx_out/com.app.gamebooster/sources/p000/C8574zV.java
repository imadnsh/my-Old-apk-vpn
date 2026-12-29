package p000;

/* renamed from: zV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8574zV implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C8574zV f61850a = new C8574zV();

    /* renamed from: b */
    public static final C9823Vr1 f61851b = new C9823Vr1("kotlin.Double", C9553Qr1.f12728i);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return Double.valueOf(interfaceC0415GM.mo2203s());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f61851b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3398f(doubleValue);
    }
}
