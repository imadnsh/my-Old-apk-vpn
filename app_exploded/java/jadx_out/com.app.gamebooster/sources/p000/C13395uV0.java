package p000;

/* renamed from: uV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13395uV0 implements WZ0 {

    /* renamed from: a */
    public WZ0[] f58486a;

    @Override // p000.WZ0
    /* renamed from: a */
    public final C11682jy1 mo1936a(Class cls) {
        for (WZ0 wz0 : this.f58486a) {
            if (wz0.mo1937b(cls)) {
                return wz0.mo1936a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // p000.WZ0
    /* renamed from: b */
    public final boolean mo1937b(Class cls) {
        for (WZ0 wz0 : this.f58486a) {
            if (wz0.mo1937b(cls)) {
                return true;
            }
        }
        return false;
    }
}
