package p000;

/* renamed from: Bc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8713Bc1 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public final InterfaceC14014yF0 f1175a;

    /* renamed from: b */
    public final BQ1 f1176b;

    public C8713Bc1(InterfaceC14014yF0 interfaceC14014yF0) {
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        this.f1175a = interfaceC14014yF0;
        this.f1176b = new BQ1(interfaceC14014yF0.getDescriptor());
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        if (interfaceC0415GM.mo2179C()) {
            return interfaceC0415GM.mo2204t(this.f1175a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C8713Bc1.class == obj.getClass() && AbstractC10379bz0.m10859k(this.f1175a, ((C8713Bc1) obj).f1175a);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return this.f1176b;
    }

    public final int hashCode() {
        return this.f1175a.hashCode();
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        if (obj != null) {
            i00.mo3405v(this.f1175a, obj);
        } else {
            i00.mo3404u();
        }
    }
}
