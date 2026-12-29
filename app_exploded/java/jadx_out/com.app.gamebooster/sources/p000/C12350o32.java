package p000;

/* renamed from: o32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12350o32 implements InterfaceC11861l32 {

    /* renamed from: c */
    public static final C8486yC f53715c = new C8486yC(3);

    /* renamed from: a */
    public volatile InterfaceC11861l32 f53716a;

    /* renamed from: b */
    public Object f53717b;

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        InterfaceC11861l32 interfaceC11861l32 = this.f53716a;
        C8486yC c8486yC = f53715c;
        if (interfaceC11861l32 != c8486yC) {
            synchronized (this) {
                try {
                    if (this.f53716a != c8486yC) {
                        Object obj = this.f53716a.get();
                        this.f53717b = obj;
                        this.f53716a = c8486yC;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f53717b;
    }

    public final String toString() {
        Object obj = this.f53716a;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == f53715c) {
            obj = "<supplier that returned " + this.f53717b + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
