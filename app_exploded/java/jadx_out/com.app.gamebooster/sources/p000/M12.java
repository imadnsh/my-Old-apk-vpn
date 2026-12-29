package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class M12 {

    /* renamed from: a */
    public static final C0707KV f9133a;

    static {
        float f = 40;
        float f2 = 10;
        f9133a = new C0707KV(f2, f, f2, f);
    }

    /* renamed from: a */
    public static final InterfaceC11202h11 m4613a(boolean z, boolean z2, InterfaceC13254te0 interfaceC13254te0) {
        InterfaceC11202h11 interfaceC11202h11 = C10713e11.f43760a;
        if (!z || !P12.f11317a) {
            return interfaceC11202h11;
        }
        if (z2) {
            interfaceC11202h11 = new Q12(f9133a);
        }
        return interfaceC11202h11.then(new L12(interfaceC13254te0));
    }
}
