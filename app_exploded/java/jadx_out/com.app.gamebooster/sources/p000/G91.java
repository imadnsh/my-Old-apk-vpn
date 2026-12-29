package p000;

import kotlinx.serialization.SerializationException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class G91 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final G91 f4800a = new G91();

    /* renamed from: b */
    public static final F91 f4801b = F91.f4058a;

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        throw new SerializationException("'kotlin.Nothing' does not have instances");
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f4801b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q((Void) obj, "value");
        throw new SerializationException("'kotlin.Nothing' cannot be serialized");
    }
}
