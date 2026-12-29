package p000;

import androidx.glance.appwidget.protobuf.AbstractC1838e;

/* renamed from: Df0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8826Df0 implements VZ0 {

    /* renamed from: b */
    public static final C8826Df0 f2808b = new C8826Df0(0);

    /* renamed from: a */
    public final /* synthetic */ int f2809a;

    public /* synthetic */ C8826Df0(int i) {
        this.f2809a = i;
    }

    @Override // p000.VZ0
    /* renamed from: a */
    public final C11519iy1 mo1573a(Class cls) {
        switch (this.f2809a) {
            case 0:
                if (!AbstractC1838e.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C11519iy1) AbstractC1838e.m9953c(cls.asSubclass(AbstractC1838e.class)).mo4926b(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // p000.VZ0
    /* renamed from: b */
    public final boolean mo1574b(Class cls) {
        switch (this.f2809a) {
            case 0:
                return AbstractC1838e.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
