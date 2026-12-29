package p000;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C2920a;

/* renamed from: Lo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0792Lo implements Id2 {
    @Override // p000.Id2
    public final JH1 transform(Context context, JH1 jh1, int i, int i2) {
        if (!AbstractC10992fl2.m29631i(i, i2)) {
            throw new IllegalArgumentException(GD0.m2525g(i, "Cannot apply transformation on width: ", i2, " or height: ", " less than or equal to zero and not Target.SIZE_ORIGINAL"));
        }
        InterfaceC0655Jo interfaceC0655Jo = ComponentCallbacks2C2920a.m16008a(context).f26585a;
        Bitmap bitmap = (Bitmap) jh1.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap transform = transform(interfaceC0655Jo, bitmap, i, i2);
        return bitmap.equals(transform) ? jh1 : C0726Ko.m4190b(interfaceC0655Jo, transform);
    }

    public abstract Bitmap transform(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap, int i, int i2);
}
