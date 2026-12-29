package p000;

/* renamed from: sp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8125sp implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C8125sp f57232a = new C8125sp();

    /* renamed from: b */
    public static final C9823Vr1 f57233b = new C9823Vr1("kotlin.Boolean", C9553Qr1.f12725f);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return Boolean.valueOf(interfaceC0415GM.mo2205u());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f57233b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3407x(booleanValue);
    }
}
