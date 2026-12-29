package p000;

/* renamed from: ji2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11635ji2 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C11635ji2 f50276a = new C11635ji2();

    /* renamed from: b */
    public static final C12493ow0 f50277b = QF0.m5969a(C8916Ex0.f3867a, "kotlin.UInt");

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return new C10983fi2(interfaceC0415GM.mo2196k(f50277b).mo2195j());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f50277b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        int i = ((C10983fi2) obj).f45133a;
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3400i(f50277b).mo3394D(i);
    }
}
