package p000;

import android.graphics.Bitmap;

/* renamed from: BN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0091BN extends AbstractC6779im implements InterfaceC1654Yy {

    /* renamed from: i */
    public static final /* synthetic */ int f1010i = 0;

    /* renamed from: d */
    public C0025AN f1011d;

    /* renamed from: e */
    public volatile Bitmap f1012e;

    /* renamed from: f */
    public final InterfaceC9345Mv1 f1013f;

    /* renamed from: g */
    public final int f1014g;

    /* renamed from: h */
    public final int f1015h;

    public C0091BN(Bitmap bitmap, YH1 yh1, InterfaceC9345Mv1 interfaceC9345Mv1) {
        this.f1012e = bitmap;
        Bitmap bitmap2 = this.f1012e;
        yh1.getClass();
        this.f1011d = C0025AN.m162G(bitmap2, yh1, C0025AN.f204f);
        this.f1013f = interfaceC9345Mv1;
        this.f1014g = 0;
        this.f1015h = 0;
    }

    @Override // p000.InterfaceC1458Vy
    /* renamed from: E */
    public final int mo522E() {
        return AbstractC0922No.m5035d(this.f1012e);
    }

    @Override // p000.AbstractC6779im, p000.InterfaceC1458Vy
    /* renamed from: W */
    public final InterfaceC9345Mv1 mo523W() {
        return this.f1013f;
    }

    @Override // p000.InterfaceC1458Vy, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C0025AN c0025an;
        synchronized (this) {
            c0025an = this.f1011d;
            this.f1011d = null;
            this.f1012e = null;
        }
        if (c0025an != null) {
            c0025an.close();
        }
    }

    public final void finalize() {
        if (isClosed()) {
            return;
        }
        AbstractC13498v50.m35075u("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", C0091BN.class.getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // p000.InterfaceC1458Vy, p000.InterfaceC11497ir0
    public final int getHeight() {
        int i;
        if (this.f1014g % 180 != 0 || (i = this.f1015h) == 5 || i == 7) {
            Bitmap bitmap = this.f1012e;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getWidth();
        }
        Bitmap bitmap2 = this.f1012e;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getHeight();
    }

    @Override // p000.InterfaceC1458Vy, p000.InterfaceC11497ir0
    public final int getWidth() {
        int i;
        if (this.f1014g % 180 != 0 || (i = this.f1015h) == 5 || i == 7) {
            Bitmap bitmap = this.f1012e;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getHeight();
        }
        Bitmap bitmap2 = this.f1012e;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getWidth();
    }

    @Override // p000.InterfaceC1458Vy
    public final synchronized boolean isClosed() {
        return this.f1011d == null;
    }

    public C0091BN(C0025AN c0025an, InterfaceC9345Mv1 interfaceC9345Mv1, int i, int i2) {
        C0025AN m168e = c0025an.m168e();
        m168e.getClass();
        this.f1011d = m168e;
        this.f1012e = (Bitmap) m168e.m169p();
        this.f1013f = interfaceC9345Mv1;
        this.f1014g = i;
        this.f1015h = i2;
    }
}
