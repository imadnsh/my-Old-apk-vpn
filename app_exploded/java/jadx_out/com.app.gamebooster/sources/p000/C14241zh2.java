package p000;

/* renamed from: zh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14241zh2 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C14241zh2 f61945a = new C14241zh2();

    /* renamed from: b */
    public static final C12493ow0 f61946b = QF0.m5969a(C6721hs.f46633a, "kotlin.UByte");

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return new C13591vh2(interfaceC0415GM.mo2196k(f61946b).mo2181E());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f61946b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        byte b = ((C13591vh2) obj).f59283a;
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3400i(f61946b).mo3399h(b);
    }
}
