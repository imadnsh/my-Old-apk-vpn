package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U60 implements NH1 {

    /* renamed from: a */
    public final /* synthetic */ int f15196a;

    public /* synthetic */ U60(int i) {
        this.f15196a = i;
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        switch (this.f15196a) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // p000.NH1
    /* renamed from: b */
    public final JH1 mo226b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        switch (this.f15196a) {
            case 0:
                return new C8581zc((File) obj);
            case 1:
                return new C8581zc((Bitmap) obj, 3);
            default:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new C13423ug0(1, drawable);
                }
                return null;
        }
    }
}
