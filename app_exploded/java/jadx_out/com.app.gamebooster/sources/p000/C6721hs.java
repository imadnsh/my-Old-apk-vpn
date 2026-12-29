package p000;

/* renamed from: hs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6721hs implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C6721hs f46633a = new C6721hs();

    /* renamed from: b */
    public static final C9823Vr1 f46634b = new C9823Vr1("kotlin.Byte", C9553Qr1.f12726g);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return Byte.valueOf(interfaceC0415GM.mo2181E());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f46634b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        byte byteValue = ((Number) obj).byteValue();
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3399h(byteValue);
    }
}
