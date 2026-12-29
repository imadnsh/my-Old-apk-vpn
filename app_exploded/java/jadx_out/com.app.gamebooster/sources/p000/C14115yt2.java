package p000;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* renamed from: yt2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14115yt2 extends Et2 {

    /* renamed from: e */
    public static Field f61478e;

    /* renamed from: f */
    public static boolean f61479f;

    /* renamed from: g */
    public static Constructor f61480g;

    /* renamed from: h */
    public static boolean f61481h;

    /* renamed from: c */
    public WindowInsets f61482c;

    /* renamed from: d */
    public C9670Sw0 f61483d;

    public C14115yt2() {
        this.f61482c = m36226i();
    }

    /* renamed from: i */
    private static WindowInsets m36226i() {
        if (!f61479f) {
            try {
                f61478e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
            }
            f61479f = true;
        }
        Field field = f61478e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e2);
            }
        }
        if (!f61481h) {
            try {
                f61480g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
            }
            f61481h = true;
        }
        Constructor constructor = f61480g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
            }
        }
        return null;
    }

    @Override // p000.Et2
    /* renamed from: b */
    public Qt2 mo353b() {
        m2022a();
        Qt2 m6113g = Qt2.m6113g(null, this.f61482c);
        C9670Sw0[] c9670Sw0Arr = this.f3793b;
        Mt2 mt2 = m6113g.f12764a;
        mt2.mo2451r(c9670Sw0Arr);
        mt2.mo2809u(this.f61483d);
        return m6113g;
    }

    @Override // p000.Et2
    /* renamed from: e */
    public void mo355e(C9670Sw0 c9670Sw0) {
        this.f61483d = c9670Sw0;
    }

    @Override // p000.Et2
    /* renamed from: g */
    public void mo357g(C9670Sw0 c9670Sw0) {
        WindowInsets windowInsets = this.f61482c;
        if (windowInsets != null) {
            this.f61482c = windowInsets.replaceSystemWindowInsets(c9670Sw0.f14252a, c9670Sw0.f14253b, c9670Sw0.f14254c, c9670Sw0.f14255d);
        }
    }

    public C14115yt2(Qt2 qt2) {
        super(qt2);
        this.f61482c = qt2.m6118f();
    }
}
