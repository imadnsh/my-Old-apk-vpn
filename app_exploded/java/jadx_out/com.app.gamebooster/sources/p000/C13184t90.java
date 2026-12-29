package p000;

/* renamed from: t90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13184t90 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C13184t90 f57583a = new C13184t90();

    /* renamed from: b */
    public static final C9823Vr1 f57584b = new C9823Vr1("kotlin.Float", C9553Qr1.f12729j);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return Float.valueOf(interfaceC0415GM.mo2201q());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f57584b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        float floatValue = ((Number) obj).floatValue();
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3408z(floatValue);
    }
}
