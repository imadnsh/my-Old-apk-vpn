package p000;

import android.graphics.Bitmap;

/* renamed from: Bo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0118Bo implements InterfaceC8796Cr0 {

    /* renamed from: a */
    public final Bitmap f1298a;

    public C0118Bo(Bitmap bitmap) {
        this.f1298a = bitmap;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapImageProvider(bitmap=Bitmap(");
        Bitmap bitmap = this.f1298a;
        sb.append(bitmap.getWidth());
        sb.append("px x ");
        sb.append(bitmap.getHeight());
        sb.append("px))");
        return sb.toString();
    }
}
