package p000;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.ironsource.C5126m4;

/* renamed from: Ao */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0054Ao implements NH1 {

    /* renamed from: a */
    public final /* synthetic */ int f515a;

    /* renamed from: b */
    public final InterfaceC0655Jo f516b;

    public C0054Ao() {
        this.f515a = 0;
        this.f516b = new U81(13);
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        switch (this.f515a) {
            case 0:
                AbstractC1004P2.m5512v(obj);
                break;
            default:
                break;
        }
        return true;
    }

    @Override // p000.NH1
    /* renamed from: b */
    public final JH1 mo226b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        switch (this.f515a) {
            case 0:
                return m314c(AbstractC1004P2.m5494d(obj), i, i2, c8721Bg1);
            default:
                return C0726Ko.m4190b(this.f516b, ((DZ1) obj).m1529b());
        }
    }

    /* renamed from: c */
    public C0726Ko m314c(ImageDecoder.Source source, int i, int i2, C8721Bg1 c8721Bg1) {
        Bitmap decodeBitmap;
        decodeBitmap = ImageDecoder.decodeBitmap(source, new C7673mP(i, i2, c8721Bg1));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + decodeBitmap.getWidth() + "x" + decodeBitmap.getHeight() + "] for [" + i + "x" + i2 + C5126m4.j.f36039e);
        }
        return new C0726Ko((U81) this.f516b, decodeBitmap);
    }

    public C0054Ao(InterfaceC0655Jo interfaceC0655Jo) {
        this.f515a = 1;
        this.f516b = interfaceC0655Jo;
    }
}
