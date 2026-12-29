package p000;

/* renamed from: vV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13558vV0 implements XZ0 {

    /* renamed from: a */
    public XZ0[] f59086a;

    @Override // p000.XZ0
    /* renamed from: a */
    public final C11845ky1 mo2329a(Class cls) {
        for (XZ0 xz0 : this.f59086a) {
            if (xz0.mo2330b(cls)) {
                return xz0.mo2329a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // p000.XZ0
    /* renamed from: b */
    public final boolean mo2330b(Class cls) {
        for (XZ0 xz0 : this.f59086a) {
            if (xz0.mo2330b(cls)) {
                return true;
            }
        }
        return false;
    }
}
