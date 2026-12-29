package p000;

import android.graphics.Bitmap;

/* renamed from: Wq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1514Wq extends AbstractC0116Bm implements InterfaceC0580Io {
    public C1514Wq(Y81 y81, C12310nq1 c12310nq1, Z81 z81) {
        super(y81, c12310nq1, z81);
        y81.getClass();
        z81.getClass();
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: b */
    public final Object mo837b(int i) {
        return Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: d */
    public final void mo839d(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        bitmap.recycle();
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: f */
    public final int mo841f(int i) {
        return i;
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: g */
    public final int mo842g(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return bitmap.getAllocationByteCount();
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: h */
    public final int mo843h(int i) {
        return i;
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: i */
    public final Object mo844i(C1381Uq c1381Uq) {
        Bitmap bitmap = (Bitmap) super.mo844i(c1381Uq);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: k */
    public final boolean mo846k(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return !bitmap.isRecycled() && bitmap.isMutable();
    }
}
