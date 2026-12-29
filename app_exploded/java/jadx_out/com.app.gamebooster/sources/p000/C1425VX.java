package p000;

import android.graphics.Bitmap;

/* renamed from: VX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1425VX implements InterfaceC0580Io {
    @Override // p000.YH1
    /* renamed from: a */
    public final void mo836a(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        AbstractC10379bz0.m10865q(bitmap, "value");
        bitmap.recycle();
    }

    @Override // p000.InterfaceC11984lq1
    public final Object get(int i) {
        Bitmap createBitmap = Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
        AbstractC10379bz0.m10864p(createBitmap, "createBitmap(...)");
        return createBitmap;
    }
}
