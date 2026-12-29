package p000;

import kotlinx.serialization.SerializationException;

/* renamed from: Xc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9901Xc1 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public final Object f17793a = AbstractC13019s81.m34079V(OM0.f10862b, new C6552fG(this, 21));

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        AQ1 descriptor = getDescriptor();
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(descriptor);
        int mo4084x = mo2187c.mo4084x(getDescriptor());
        if (mo4084x != -1) {
            throw new SerializationException(AbstractC9327Mm1.m4805l(mo4084x, "Unexpected index "));
        }
        mo2187c.mo2186b(descriptor);
        return Ti2.f14964a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return (AQ1) this.f17793a.getValue();
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(obj, "value");
        i00.mo3397c(getDescriptor()).mo3508b(getDescriptor());
    }
}
