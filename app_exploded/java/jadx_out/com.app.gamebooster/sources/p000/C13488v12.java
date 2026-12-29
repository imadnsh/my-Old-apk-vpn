package p000;

/* renamed from: v12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13488v12 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C13488v12 f58779a = new C13488v12();

    /* renamed from: b */
    public static final C9823Vr1 f58780b = new C9823Vr1("kotlin.String", C9553Qr1.f12733n);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return interfaceC0415GM.mo2177A();
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f58780b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(str, "value");
        i00.mo3395E(str);
    }
}
