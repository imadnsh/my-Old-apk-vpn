package p000;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Ft2 extends Mt2 {

    /* renamed from: i */
    public static boolean f4606i;

    /* renamed from: j */
    public static Method f4607j;

    /* renamed from: k */
    public static Class f4608k;

    /* renamed from: l */
    public static Field f4609l;

    /* renamed from: m */
    public static Field f4610m;

    /* renamed from: c */
    public final WindowInsets f4611c;

    /* renamed from: d */
    public C9670Sw0[] f4612d;

    /* renamed from: e */
    public C9670Sw0 f4613e;

    /* renamed from: f */
    public Qt2 f4614f;

    /* renamed from: g */
    public C9670Sw0 f4615g;

    /* renamed from: h */
    public int f4616h;

    public Ft2(Qt2 qt2, WindowInsets windowInsets) {
        super(qt2);
        this.f4613e = null;
        this.f4611c = windowInsets;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: B */
    private static void m2437B() {
        try {
            f4607j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f4608k = cls;
            f4609l = cls.getDeclaredField("mVisibleInsets");
            f4610m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f4609l.setAccessible(true);
            f4610m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            AbstractC6925S.m30752i("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        f4606i = true;
    }

    /* renamed from: C */
    public static boolean m2438C(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: w */
    private C9670Sw0 m2439w(int i, boolean z) {
        C9670Sw0 c9670Sw0 = C9670Sw0.f14251e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                c9670Sw0 = C9670Sw0.m6811a(c9670Sw0, m2455x(i2, z));
            }
        }
        return c9670Sw0;
    }

    /* renamed from: y */
    private C9670Sw0 m2440y() {
        Qt2 qt2 = this.f4614f;
        return qt2 != null ? qt2.f12764a.mo2807j() : C9670Sw0.f14251e;
    }

    /* renamed from: z */
    private C9670Sw0 m2441z(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f4606i) {
            m2437B();
        }
        Method method = f4607j;
        if (method != null && f4608k != null && f4609l != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    AbstractC6925S.m30742A("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f4609l.get(f4610m.get(invoke));
                if (rect != null) {
                    return C9670Sw0.m6813c(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e) {
                AbstractC6925S.m30752i("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    /* renamed from: A */
    public boolean m2442A(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !m2455x(i, false).equals(C9670Sw0.f14251e);
    }

    @Override // p000.Mt2
    /* renamed from: d */
    public void mo2443d(View view) {
        C9670Sw0 m2441z = m2441z(view);
        if (m2441z == null) {
            m2441z = C9670Sw0.f14251e;
        }
        mo2452s(m2441z);
    }

    @Override // p000.Mt2
    /* renamed from: e */
    public void mo2444e(Qt2 qt2) {
        qt2.f12764a.mo2453t(this.f4614f);
        C9670Sw0 c9670Sw0 = this.f4615g;
        Mt2 mt2 = qt2.f12764a;
        mt2.mo2452s(c9670Sw0);
        mt2.mo2454v(this.f4616h);
    }

    @Override // p000.Mt2
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        Ft2 ft2 = (Ft2) obj;
        return Objects.equals(this.f4615g, ft2.f4615g) && m2438C(this.f4616h, ft2.f4616h);
    }

    @Override // p000.Mt2
    /* renamed from: g */
    public C9670Sw0 mo2445g(int i) {
        return m2439w(i, false);
    }

    @Override // p000.Mt2
    /* renamed from: h */
    public C9670Sw0 mo2446h(int i) {
        return m2439w(i, true);
    }

    @Override // p000.Mt2
    /* renamed from: l */
    public final C9670Sw0 mo2447l() {
        if (this.f4613e == null) {
            WindowInsets windowInsets = this.f4611c;
            this.f4613e = C9670Sw0.m6813c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f4613e;
    }

    @Override // p000.Mt2
    /* renamed from: n */
    public Qt2 mo2448n(int i, int i2, int i3, int i4) {
        Qt2 m6113g = Qt2.m6113g(null, this.f4611c);
        int i5 = Build.VERSION.SDK_INT;
        Et2 dt2 = i5 >= 34 ? new Dt2(m6113g) : i5 >= 31 ? new Ct2(m6113g) : i5 >= 30 ? new Bt2(m6113g) : i5 >= 29 ? new At2(m6113g) : new C14115yt2(m6113g);
        dt2.mo357g(Qt2.m6112e(mo2447l(), i, i2, i3, i4));
        dt2.mo355e(Qt2.m6112e(mo2807j(), i, i2, i3, i4));
        return dt2.mo353b();
    }

    @Override // p000.Mt2
    /* renamed from: p */
    public boolean mo2449p() {
        return this.f4611c.isRound();
    }

    @Override // p000.Mt2
    @SuppressLint({"WrongConstant"})
    /* renamed from: q */
    public boolean mo2450q(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !m2442A(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.Mt2
    /* renamed from: r */
    public void mo2451r(C9670Sw0[] c9670Sw0Arr) {
        this.f4612d = c9670Sw0Arr;
    }

    @Override // p000.Mt2
    /* renamed from: s */
    public void mo2452s(C9670Sw0 c9670Sw0) {
        this.f4615g = c9670Sw0;
    }

    @Override // p000.Mt2
    /* renamed from: t */
    public void mo2453t(Qt2 qt2) {
        this.f4614f = qt2;
    }

    @Override // p000.Mt2
    /* renamed from: v */
    public void mo2454v(int i) {
        this.f4616h = i;
    }

    /* renamed from: x */
    public C9670Sw0 m2455x(int i, boolean z) {
        C9670Sw0 mo2807j;
        int i2;
        C9670Sw0 c9670Sw0 = C9670Sw0.f14251e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    C9670Sw0[] c9670Sw0Arr = this.f4612d;
                    mo2807j = c9670Sw0Arr != null ? c9670Sw0Arr[Nt2.m5059f(8)] : null;
                    if (mo2807j != null) {
                        return mo2807j;
                    }
                    C9670Sw0 mo2447l = mo2447l();
                    C9670Sw0 m2440y = m2440y();
                    int i3 = mo2447l.f14255d;
                    if (i3 > m2440y.f14255d) {
                        return C9670Sw0.m6813c(0, 0, 0, i3);
                    }
                    C9670Sw0 c9670Sw02 = this.f4615g;
                    if (c9670Sw02 != null && !c9670Sw02.equals(c9670Sw0) && (i2 = this.f4615g.f14255d) > m2440y.f14255d) {
                        return C9670Sw0.m6813c(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return mo3693k();
                    }
                    if (i == 32) {
                        return mo3692i();
                    }
                    if (i == 64) {
                        return mo3694m();
                    }
                    if (i == 128) {
                        Qt2 qt2 = this.f4614f;
                        C0706KU mo3332f = qt2 != null ? qt2.f12764a.mo3332f() : mo3332f();
                        if (mo3332f != null) {
                            int i4 = Build.VERSION.SDK_INT;
                            return C9670Sw0.m6813c(i4 >= 28 ? AbstractC7595lF.m32175k(mo3332f.f7975a) : 0, i4 >= 28 ? AbstractC7595lF.m32177m(mo3332f.f7975a) : 0, i4 >= 28 ? AbstractC7595lF.m32176l(mo3332f.f7975a) : 0, i4 >= 28 ? AbstractC7595lF.m32174j(mo3332f.f7975a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    C9670Sw0 m2440y2 = m2440y();
                    C9670Sw0 mo2807j2 = mo2807j();
                    return C9670Sw0.m6813c(Math.max(m2440y2.f14252a, mo2807j2.f14252a), 0, Math.max(m2440y2.f14254c, mo2807j2.f14254c), Math.max(m2440y2.f14255d, mo2807j2.f14255d));
                }
                if ((this.f4616h & 2) == 0) {
                    C9670Sw0 mo2447l2 = mo2447l();
                    Qt2 qt22 = this.f4614f;
                    mo2807j = qt22 != null ? qt22.f12764a.mo2807j() : null;
                    int i5 = mo2447l2.f14255d;
                    if (mo2807j != null) {
                        i5 = Math.min(i5, mo2807j.f14255d);
                    }
                    return C9670Sw0.m6813c(mo2447l2.f14252a, 0, mo2447l2.f14254c, i5);
                }
            }
        } else {
            if (z) {
                return C9670Sw0.m6813c(0, Math.max(m2440y().f14253b, mo2447l().f14253b), 0, 0);
            }
            if ((this.f4616h & 4) == 0) {
                return C9670Sw0.m6813c(0, mo2447l().f14253b, 0, 0);
            }
        }
        return c9670Sw0;
    }

    public Ft2(Qt2 qt2, Ft2 ft2) {
        this(qt2, new WindowInsets(ft2.f4611c));
    }
}
