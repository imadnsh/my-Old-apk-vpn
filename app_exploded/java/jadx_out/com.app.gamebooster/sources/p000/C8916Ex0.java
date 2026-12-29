package p000;

/* renamed from: Ex0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8916Ex0 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C8916Ex0 f3867a = new C8916Ex0();

    /* renamed from: b */
    public static final C9823Vr1 f3868b = new C9823Vr1("kotlin.Int", C9553Qr1.f12730k);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return Integer.valueOf(interfaceC0415GM.mo2195j());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f3868b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        int intValue = ((Number) obj).intValue();
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3394D(intValue);
    }
}
