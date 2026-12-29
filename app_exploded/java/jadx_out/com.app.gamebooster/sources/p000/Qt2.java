package p000;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Qt2 {

    /* renamed from: b */
    public static final Qt2 f12763b;

    /* renamed from: a */
    public final Mt2 f12764a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            f12763b = Lt2.f9003s;
        } else if (i >= 30) {
            f12763b = Jt2.f7498r;
        } else {
            f12763b = Mt2.f9733b;
        }
    }

    public Qt2(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.f12764a = new Lt2(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.f12764a = new Kt2(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.f12764a = new Jt2(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f12764a = new It2(this, windowInsets);
        } else if (i >= 28) {
            this.f12764a = new Ht2(this, windowInsets);
        } else {
            this.f12764a = new Gt2(this, windowInsets);
        }
    }

    /* renamed from: e */
    public static C9670Sw0 m6112e(C9670Sw0 c9670Sw0, int i, int i2, int i3, int i4) {
        int max = Math.max(0, c9670Sw0.f14252a - i);
        int max2 = Math.max(0, c9670Sw0.f14253b - i2);
        int max3 = Math.max(0, c9670Sw0.f14254c - i3);
        int max4 = Math.max(0, c9670Sw0.f14255d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? c9670Sw0 : C9670Sw0.m6813c(max, max2, max3, max4);
    }

    /* renamed from: g */
    public static Qt2 m6113g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        Qt2 qt2 = new Qt2(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            Qt2 m33688a = AbstractC12794qn2.m33688a(view);
            Mt2 mt2 = qt2.f12764a;
            mt2.mo2453t(m33688a);
            mt2.mo2443d(view.getRootView());
            mt2.mo2454v(view.getWindowSystemUiVisibility());
        }
        return qt2;
    }

    /* renamed from: a */
    public final int m6114a() {
        return this.f12764a.mo2447l().f14255d;
    }

    /* renamed from: b */
    public final int m6115b() {
        return this.f12764a.mo2447l().f14252a;
    }

    /* renamed from: c */
    public final int m6116c() {
        return this.f12764a.mo2447l().f14254c;
    }

    /* renamed from: d */
    public final int m6117d() {
        return this.f12764a.mo2447l().f14253b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Qt2) {
            return Objects.equals(this.f12764a, ((Qt2) obj).f12764a);
        }
        return false;
    }

    /* renamed from: f */
    public final WindowInsets m6118f() {
        Mt2 mt2 = this.f12764a;
        if (mt2 instanceof Ft2) {
            return ((Ft2) mt2).f4611c;
        }
        return null;
    }

    public final int hashCode() {
        Mt2 mt2 = this.f12764a;
        if (mt2 == null) {
            return 0;
        }
        return mt2.hashCode();
    }

    public Qt2(Qt2 qt2) {
        if (qt2 != null) {
            Mt2 mt2 = qt2.f12764a;
            int i = Build.VERSION.SDK_INT;
            if (i >= 34 && (mt2 instanceof Lt2)) {
                this.f12764a = new Lt2(this, (Lt2) mt2);
            } else if (i >= 31 && (mt2 instanceof Kt2)) {
                this.f12764a = new Kt2(this, (Kt2) mt2);
            } else if (i >= 30 && (mt2 instanceof Jt2)) {
                this.f12764a = new Jt2(this, (Jt2) mt2);
            } else if (i >= 29 && (mt2 instanceof It2)) {
                this.f12764a = new It2(this, (It2) mt2);
            } else if (i >= 28 && (mt2 instanceof Ht2)) {
                this.f12764a = new Ht2(this, (Ht2) mt2);
            } else if (mt2 instanceof Gt2) {
                this.f12764a = new Gt2(this, (Gt2) mt2);
            } else if (mt2 instanceof Ft2) {
                this.f12764a = new Ft2(this, (Ft2) mt2);
            } else {
                this.f12764a = new Mt2(this);
            }
            mt2.mo2444e(this);
            return;
        }
        this.f12764a = new Mt2(this);
    }
}
