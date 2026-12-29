package p000;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: fl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10992fl2 {

    /* renamed from: a */
    public static final char[] f45181a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    public static final char[] f45182b = new char[64];

    /* renamed from: c */
    public static volatile Handler f45183c;

    /* renamed from: a */
    public static void m29623a() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: b */
    public static boolean m29624b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: c */
    public static int m29625c(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + C5126m4.j.f36037d + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    /* renamed from: d */
    public static int m29626d(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = AbstractC10666dl2.f43599a[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                return i != 4 ? 4 : 8;
            }
        }
        return i2;
    }

    /* renamed from: e */
    public static ArrayList m29627e(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static Handler m29628f() {
        if (f45183c == null) {
            synchronized (AbstractC10992fl2.class) {
                try {
                    if (f45183c == null) {
                        f45183c = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f45183c;
    }

    /* renamed from: g */
    public static int m29629g(int i, int i2) {
        return (i2 * 31) + i;
    }

    /* renamed from: h */
    public static int m29630h(int i, Object obj) {
        return m29629g(obj == null ? 0 : obj.hashCode(), i);
    }

    /* renamed from: i */
    public static boolean m29631i(int i, int i2) {
        if (i > 0 || i == Integer.MIN_VALUE) {
            return i2 > 0 || i2 == Integer.MIN_VALUE;
        }
        return false;
    }
}
