package p000;

/* renamed from: qB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12703qB2 implements InterfaceC12866rB2 {

    /* renamed from: c */
    public static final Object f55390c = new Object();

    /* renamed from: a */
    public volatile InterfaceC12866rB2 f55391a;

    /* renamed from: b */
    public volatile Object f55392b;

    /* renamed from: a */
    public static InterfaceC12866rB2 m33501a(InterfaceC12866rB2 interfaceC12866rB2) {
        if (interfaceC12866rB2 instanceof C12703qB2) {
            return interfaceC12866rB2;
        }
        C12703qB2 c12703qB2 = new C12703qB2();
        c12703qB2.f55392b = f55390c;
        c12703qB2.f55391a = interfaceC12866rB2;
        return c12703qB2;
    }

    @Override // p000.InterfaceC12866rB2
    public final Object zza() {
        Object obj;
        Object obj2 = this.f55392b;
        Object obj3 = f55390c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f55392b;
                if (obj == obj3) {
                    obj = this.f55391a.zza();
                    Object obj4 = this.f55392b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f55392b = obj;
                    this.f55391a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
