package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PU1 extends AbstractC11189gx0 {

    /* renamed from: b */
    public Object f11596b;

    @Override // p000.AbstractC11189gx0
    /* renamed from: a */
    public final Object mo5642a(Xx2 xx2) {
        Object obj = this.f11596b;
        if (obj == null) {
            return super.mo5642a(xx2);
        }
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Single instance created couldn't return value");
    }

    @Override // p000.AbstractC11189gx0
    /* renamed from: b */
    public final Object mo1463b(Xx2 xx2) {
        synchronized (this) {
            if (this.f11596b == null) {
                this.f11596b = mo5642a(xx2);
            }
        }
        Object obj = this.f11596b;
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Single instance created couldn't return value");
    }
}
