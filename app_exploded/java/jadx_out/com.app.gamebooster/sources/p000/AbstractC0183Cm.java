package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.imagepipeline.nativecode.Bitmaps;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: Cm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0183Cm implements InterfaceC8849Dq1 {

    /* renamed from: a */
    public static final Bitmap.Config f2212a = Bitmap.Config.ARGB_8888;

    /* renamed from: b */
    public static Method f2213b;

    @Override // p000.InterfaceC8849Dq1
    /* renamed from: a */
    public C0025AN mo1387a(Bitmap bitmap, AbstractC12141mo1 abstractC12141mo1) {
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (config == null) {
            config = f2212a;
        }
        C0025AN mo32539a = abstractC12141mo1.mo32539a(width, height, config);
        try {
            m1390d((Bitmap) mo32539a.m169p(), bitmap);
            return mo32539a.clone();
        } finally {
            mo32539a.close();
        }
    }

    @Override // p000.InterfaceC8849Dq1
    /* renamed from: b */
    public InterfaceC0993Os mo1388b() {
        return null;
    }

    /* renamed from: c */
    public void mo1389c(Bitmap bitmap) {
    }

    /* renamed from: d */
    public final void m1390d(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap.getConfig() == bitmap2.getConfig()) {
            try {
                if (f2213b == null) {
                    int i = Bitmaps.f26736a;
                    f2213b = Bitmaps.class.getDeclaredMethod("copyBitmap", Bitmap.class, Bitmap.class);
                }
                f2213b.invoke(null, bitmap, bitmap2);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("Wrong Native code setup, reflection failed.", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("Wrong Native code setup, reflection failed.", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("Wrong Native code setup, reflection failed.", e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Wrong Native code setup, reflection failed.", e4);
            }
        } else {
            new Canvas(bitmap).drawBitmap(bitmap2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (Paint) null);
        }
        mo1389c(bitmap);
    }

    @Override // p000.InterfaceC8849Dq1
    public final String getName() {
        return "Unknown postprocessor";
    }
}
