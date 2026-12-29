package p000;

/* renamed from: tV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13232tV0 implements VZ0 {

    /* renamed from: a */
    public VZ0[] f57778a;

    @Override // p000.VZ0
    /* renamed from: a */
    public final C11519iy1 mo1573a(Class cls) {
        for (VZ0 vz0 : this.f57778a) {
            if (vz0.mo1574b(cls)) {
                return vz0.mo1573a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // p000.VZ0
    /* renamed from: b */
    public final boolean mo1574b(Class cls) {
        for (VZ0 vz0 : this.f57778a) {
            if (vz0.mo1574b(cls)) {
                return true;
            }
        }
        return false;
    }
}
