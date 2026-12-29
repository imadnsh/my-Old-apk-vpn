package p000;

/* renamed from: ui2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13431ui2 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C13431ui2 f58621a = new C13431ui2();

    /* renamed from: b */
    public static final C12493ow0 f58622b = QF0.m5969a(RT1.f13137a, "kotlin.UShort");

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return new C12779qi2(interfaceC0415GM.mo2196k(f58622b).mo2200p());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f58622b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        short s = ((C12779qi2) obj).f55725a;
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3400i(f58622b).mo3406w(s);
    }
}
