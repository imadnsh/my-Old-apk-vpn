package p000;

/* renamed from: cw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6398cw implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C6398cw f42898a = new C6398cw();

    /* renamed from: b */
    public static final C9823Vr1 f42899b = new C9823Vr1("kotlin.Char", C9553Qr1.f12727h);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return Character.valueOf(interfaceC0415GM.mo2206v());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42899b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        char charValue = ((Character) obj).charValue();
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3393A(charValue);
    }
}
