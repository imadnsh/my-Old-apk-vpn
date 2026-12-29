package p000;

import android.graphics.drawable.Drawable;

/* renamed from: CN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0157CN extends AbstractC8565zN implements InterfaceC1720Zy {

    /* renamed from: d */
    public Drawable f1823d;

    /* renamed from: e */
    public boolean f1824e;

    @Override // p000.InterfaceC1458Vy
    /* renamed from: E */
    public final int mo522E() {
        return getHeight() * getWidth() * 4;
    }

    @Override // p000.InterfaceC1458Vy, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f1823d = null;
        this.f1824e = true;
    }

    @Override // p000.InterfaceC1458Vy, p000.InterfaceC11497ir0
    public final int getHeight() {
        Drawable drawable = this.f1823d;
        if (drawable == null) {
            return 0;
        }
        Integer valueOf = Integer.valueOf(drawable.getIntrinsicHeight());
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // p000.InterfaceC1458Vy, p000.InterfaceC11497ir0
    public final int getWidth() {
        Drawable drawable = this.f1823d;
        if (drawable == null) {
            return 0;
        }
        Integer valueOf = Integer.valueOf(drawable.getIntrinsicWidth());
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // p000.InterfaceC1458Vy
    public final boolean isClosed() {
        return this.f1824e;
    }
}
