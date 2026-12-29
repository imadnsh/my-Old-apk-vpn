package p000;

/* renamed from: ww0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13797ww0 extends Al2 {

    /* renamed from: a */
    public final C12352o41 f60024a;

    /* renamed from: b */
    public final InterfaceC10108aJ1 f60025b;

    public C13797ww0(C12352o41 c12352o41, InterfaceC10108aJ1 interfaceC10108aJ1) {
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "underlyingType");
        this.f60024a = c12352o41;
        this.f60025b = interfaceC10108aJ1;
    }

    @Override // p000.Al2
    /* renamed from: a */
    public final boolean mo298a(C12352o41 c12352o41) {
        return this.f60024a.equals(c12352o41);
    }

    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f60024a + ", underlyingType=" + this.f60025b + ')';
    }
}
