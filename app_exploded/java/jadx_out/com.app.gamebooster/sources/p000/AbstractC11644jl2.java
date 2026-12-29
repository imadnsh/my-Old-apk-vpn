package p000;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import com.unity3d.services.UnityAdsConstants;
import java.io.Closeable;

/* renamed from: jl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11644jl2 {

    /* renamed from: a */
    public static final Matrix f50351a = new Matrix();

    /* renamed from: b */
    public static final C6769ib f50352b = new C6769ib(5);

    /* renamed from: c */
    public static final C6769ib f50353c = new C6769ib(6);

    /* renamed from: d */
    public static final C6769ib f50354d = new C6769ib(7);

    /* renamed from: e */
    public static final C6769ib f50355e = new C6769ib(8);

    /* renamed from: f */
    public static final float f50356f = (float) (Math.sqrt(2.0d) / 2.0d);

    /* renamed from: a */
    public static void m31759a(Path path, float f, float f2, float f3) {
        PathMeasure pathMeasure = (PathMeasure) f50352b.get();
        Path path2 = (Path) f50353c.get();
        Path path3 = (Path) f50354d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (!(f == 1.0f && f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) && length >= 1.0f && Math.abs((f2 - f) - 1.0f) >= 0.01d) {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float min = Math.min(f4, f5) + f6;
            float max = Math.max(f4, f5) + f6;
            if (min >= length && max >= length) {
                min = AbstractC14135z01.m36261d(min, length);
                max = AbstractC14135z01.m36261d(max, length);
            }
            if (min < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                min = AbstractC14135z01.m36261d(min, length);
            }
            if (max < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                max = AbstractC14135z01.m36261d(max, length);
            }
            if (min == max) {
                path.reset();
                return;
            }
            if (min >= max) {
                min -= length;
            }
            path2.reset();
            pathMeasure.getSegment(min, max, path2, true);
            if (max > length) {
                path3.reset();
                pathMeasure.getSegment(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, max % length, path3, true);
                path2.addPath(path3);
            } else if (min < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                path3.reset();
                pathMeasure.getSegment(min + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
        }
    }

    /* renamed from: b */
    public static void m31760b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static float m31761c() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: d */
    public static Bitmap m31762d(int i, int i2, Bitmap bitmap) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return createScaledBitmap;
    }
}
