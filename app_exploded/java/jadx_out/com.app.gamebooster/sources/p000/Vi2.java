package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Vi2 implements InterfaceC14014yF0 {

    /* renamed from: b */
    public static final Vi2 f16451b = new Vi2();

    /* renamed from: a */
    public final /* synthetic */ C9901Xc1 f16452a = new C9901Xc1();

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        this.f16452a.deserialize(interfaceC0415GM);
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return this.f16452a.getDescriptor();
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        Ti2 ti2 = (Ti2) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(ti2, "value");
        this.f16452a.serialize(i00, ti2);
    }
}
