package p000;

/* renamed from: pw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12656pw0 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC14014yF0 f55210a;

    public C12656pw0(InterfaceC14014yF0 interfaceC14014yF0) {
        this.f55210a = interfaceC14014yF0;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        return new InterfaceC14014yF0[]{this.f55210a};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
