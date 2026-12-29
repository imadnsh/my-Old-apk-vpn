package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Ef0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8880Ef0 implements WZ0 {

    /* renamed from: b */
    public static final C8880Ef0 f3556b = new C8880Ef0(0);

    /* renamed from: a */
    public final /* synthetic */ int f3557a;

    public /* synthetic */ C8880Ef0(int i) {
        this.f3557a = i;
    }

    @Override // p000.WZ0
    /* renamed from: a */
    public final C11682jy1 mo1936a(Class cls) {
        switch (this.f3557a) {
            case 0:
                if (!AbstractC3086e.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C11682jy1) AbstractC3086e.getDefaultInstance(cls.asSubclass(AbstractC3086e.class)).buildMessageInfo();
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // p000.WZ0
    /* renamed from: b */
    public final boolean mo1937b(Class cls) {
        switch (this.f3557a) {
            case 0:
                return AbstractC3086e.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
