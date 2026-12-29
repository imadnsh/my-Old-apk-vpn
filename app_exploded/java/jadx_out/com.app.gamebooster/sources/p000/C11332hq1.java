package p000;

import kotlinx.serialization.SerializationException;

/* renamed from: hq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11332hq1 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public final XD0 f46622a;

    /* renamed from: b */
    public final Object f46623b;

    public C11332hq1(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "baseClass");
        this.f46622a = xd0;
        this.f46623b = AbstractC13019s81.m34079V(OM0.f10862b, new C6552fG(this, 23));
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(getDescriptor());
        String str = null;
        while (true) {
            int mo4084x = mo2187c.mo4084x(getDescriptor());
            if (mo4084x == -1) {
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Polymorphic value has not been read for class ", str).toString());
            }
            if (mo4084x != 0) {
                if (mo4084x == 1) {
                    if (str == null) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    R81.m6248y(this, mo2187c, str);
                    throw null;
                }
                StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                if (str == null) {
                    str = "unknown class";
                }
                sb.append(str);
                sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                sb.append(mo4084x);
                throw new SerializationException(sb.toString());
            }
            str = mo2187c.mo2194i(getDescriptor(), mo4084x);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return (AQ1) this.f46623b.getValue();
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(obj, "value");
        R81.m6249z(this, i00, obj);
        throw null;
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f46622a + ')';
    }
}
