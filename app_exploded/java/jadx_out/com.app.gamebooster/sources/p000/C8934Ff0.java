package p000;

import androidx.datastore.preferences.protobuf.AbstractC1794e;

/* renamed from: Ff0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8934Ff0 implements XZ0 {

    /* renamed from: b */
    public static final C8934Ff0 f4446b = new C8934Ff0(0);

    /* renamed from: a */
    public final /* synthetic */ int f4447a;

    public /* synthetic */ C8934Ff0(int i) {
        this.f4447a = i;
    }

    @Override // p000.XZ0
    /* renamed from: a */
    public final C11845ky1 mo2329a(Class cls) {
        switch (this.f4447a) {
            case 0:
                if (!AbstractC1794e.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C11845ky1) AbstractC1794e.m9684d(cls.asSubclass(AbstractC1794e.class)).mo9688c(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // p000.XZ0
    /* renamed from: b */
    public final boolean mo2330b(Class cls) {
        switch (this.f4447a) {
            case 0:
                return AbstractC1794e.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
