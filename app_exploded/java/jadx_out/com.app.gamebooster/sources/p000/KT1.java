package p000;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class KT1 implements PN0, InterfaceC9255Ld1 {

    /* renamed from: a */
    public final DM1 f7965a;

    /* renamed from: b */
    public boolean f7966b;

    /* renamed from: c */
    public AbstractC1676ZI f7967c;

    /* renamed from: d */
    public boolean f7968d;

    /* renamed from: e */
    public int f7969e;

    /* renamed from: f */
    public int f7970f;

    /* renamed from: g */
    public int f7971g;

    /* renamed from: h */
    public final IT1 f7972h;

    /* renamed from: i */
    public final IT1 f7973i;

    /* renamed from: j */
    public View f7974j;

    public KT1(DM1 dm1) {
        AbstractC10379bz0.m10865q(dm1, "screen");
        this.f7965a = dm1;
        this.f7967c = CG0.f1756n;
        this.f7971g = dm1.getSheetInitialDetentIndex();
        dm1.getSheetDetents().m4737e(dm1.getSheetInitialDetentIndex());
        IT1 it1 = new IT1(this, 1);
        this.f7972h = it1;
        this.f7973i = new IT1(this, 0);
        dm1.getFragment();
        AbstractComponentCallbacksC1822o fragment = dm1.getFragment();
        AbstractC10379bz0.m10862n(fragment);
        fragment.getLifecycle().mo3078a(this);
        BottomSheetBehavior<DM1> sheetBehavior = dm1.getSheetBehavior();
        if (sheetBehavior == null) {
            throw new IllegalStateException("[RNScreens] Sheet delegate accepts screen with initialized sheet behaviour only.");
        }
        sheetBehavior.m16399t(it1);
    }

    /* renamed from: b */
    public static void m4127b(KT1 kt1, BottomSheetBehavior bottomSheetBehavior, AbstractC1676ZI abstractC1676ZI, int i) {
        int m4736c;
        int m4736c2;
        if ((i & 2) != 0) {
            abstractC1676ZI = CG0.f1756n;
        }
        int i2 = kt1.f7971g;
        IT1 it1 = kt1.f7973i;
        DM1 dm1 = kt1.f7965a;
        Integer m4131e = kt1.m4131e();
        if (m4131e == null) {
            throw new IllegalStateException("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
        }
        if (!bottomSheetBehavior.f26979J) {
            bottomSheetBehavior.f26979J = true;
            bottomSheetBehavior.m16394N();
        }
        bottomSheetBehavior.f26981L = true;
        bottomSheetBehavior.m16399t(kt1.f7972h);
        NM1 footer = dm1.getFooter();
        if (footer != null) {
            footer.m4968n(bottomSheetBehavior);
        }
        if (abstractC1676ZI instanceof CG0) {
            int size = dm1.getSheetDetents().f9369a.size();
            if (size == 1) {
                if (Cg2.m1316c0(dm1)) {
                    dm1.getSheetDetents().getClass();
                    m4736c2 = MT1.m4733d(dm1);
                } else {
                    m4736c2 = dm1.getSheetDetents().m4736c(m4131e.intValue());
                }
                AbstractC6490eM.m29091u0(bottomSheetBehavior, Integer.valueOf(m4736c2), true, Boolean.valueOf(dm1.getSheetShouldOverflowTopInset()));
                return;
            }
            if (size == 2) {
                AbstractC6490eM.m29097x0(bottomSheetBehavior, Integer.valueOf(dm1.getSheetDetents().m4737e(i2)), Integer.valueOf(dm1.getSheetDetents().m4735b(0, m4131e.intValue())), Integer.valueOf(dm1.getSheetDetents().m4736c(m4131e.intValue())), Boolean.valueOf(dm1.getSheetShouldOverflowTopInset()));
                return;
            }
            if (size != 3) {
                throw new IllegalStateException(GD0.m2526h(dm1.getSheetDetents().f9369a.size(), "[RNScreens] Invalid detent count ", ". Expected at most 3."));
            }
            int m4737e = dm1.getSheetDetents().m4737e(i2);
            int m4735b = dm1.getSheetDetents().m4735b(0, m4131e.intValue());
            List list = dm1.getSheetDetents().f9369a;
            if (list.size() < 3) {
                throw new IllegalStateException("[RNScreens] At least 3 detents required for halfExpandedRatio.");
            }
            AbstractC6490eM.m29093v0(bottomSheetBehavior, Integer.valueOf(m4737e), Integer.valueOf(m4735b), Integer.valueOf(dm1.getSheetDetents().m4736c(m4131e.intValue())), Float.valueOf((float) (((Number) list.get(1)).doubleValue() / ((Number) list.get(2)).doubleValue())), Integer.valueOf(dm1.getSheetDetents().m4734a(m4131e.intValue(), kt1.f7969e, dm1.getSheetShouldOverflowTopInset())), Boolean.valueOf(dm1.getSheetShouldOverflowTopInset()));
            return;
        }
        if (abstractC1676ZI instanceof KG0) {
            boolean z = ((KG0) abstractC1676ZI).f7803n != 0;
            int size2 = dm1.getSheetDetents().f9369a.size();
            if (size2 == 1) {
                bottomSheetBehavior.m16399t(it1);
                return;
            }
            if (size2 == 2) {
                if (z) {
                    AbstractC6490eM.m29099y0(bottomSheetBehavior, null, null, null, 14);
                } else {
                    AbstractC6490eM.m29099y0(bottomSheetBehavior, null, null, null, 15);
                }
                bottomSheetBehavior.m16399t(it1);
                return;
            }
            if (size2 != 3) {
                throw new IllegalStateException(GD0.m2526h(dm1.getSheetDetents().f9369a.size(), "[RNScreens] Invalid detent count ", ". Expected at most 3."));
            }
            if (z) {
                AbstractC6490eM.m29095w0(bottomSheetBehavior, null, null, null, null, null, 62);
            } else {
                AbstractC6490eM.m29095w0(bottomSheetBehavior, null, null, null, null, null, 63);
            }
            bottomSheetBehavior.m16399t(it1);
            return;
        }
        if (!(abstractC1676ZI instanceof C13691wG0)) {
            throw new NoWhenBranchMatchedException();
        }
        bottomSheetBehavior.f26995Z.remove(it1);
        int size3 = dm1.getSheetDetents().f9369a.size();
        if (size3 == 1) {
            if (Cg2.m1316c0(dm1)) {
                dm1.getSheetDetents().getClass();
                m4736c = MT1.m4733d(dm1);
            } else {
                m4736c = dm1.getSheetDetents().m4736c(m4131e.intValue());
            }
            AbstractC6490eM.m29091u0(bottomSheetBehavior, Integer.valueOf(m4736c), false, Boolean.valueOf(dm1.getSheetShouldOverflowTopInset()));
            return;
        }
        if (size3 == 2) {
            AbstractC6490eM.m29099y0(bottomSheetBehavior, Integer.valueOf(dm1.getSheetDetents().m4735b(0, m4131e.intValue())), Integer.valueOf(dm1.getSheetDetents().m4736c(m4131e.intValue())), Boolean.valueOf(dm1.getSheetShouldOverflowTopInset()), 1);
            return;
        }
        if (size3 != 3) {
            throw new IllegalStateException(GD0.m2526h(dm1.getSheetDetents().f9369a.size(), "[RNScreens] Invalid detent count ", ". Expected at most 3."));
        }
        int m4735b2 = dm1.getSheetDetents().m4735b(0, m4131e.intValue());
        List list2 = dm1.getSheetDetents().f9369a;
        if (list2.size() < 3) {
            throw new IllegalStateException("[RNScreens] At least 3 detents required for halfExpandedRatio.");
        }
        AbstractC6490eM.m29095w0(bottomSheetBehavior, Integer.valueOf(m4735b2), Integer.valueOf(dm1.getSheetDetents().m4736c(m4131e.intValue())), Float.valueOf((float) (((Number) list2.get(1)).doubleValue() / ((Number) list2.get(2)).doubleValue())), Integer.valueOf(dm1.getSheetDetents().m4734a(m4131e.intValue(), kt1.f7969e, dm1.getSheetShouldOverflowTopInset())), Boolean.valueOf(dm1.getSheetShouldOverflowTopInset()), 1);
    }

    /* renamed from: a */
    public final void m4128a(AnimatorSet animatorSet, boolean z, C10116aN1 c10116aN1) {
        DM1 dm1 = this.f7965a;
        AbstractC10379bz0.m10865q(dm1, "screen");
        Ow2 ow2 = new Ow2();
        ow2.f11278a = dm1;
        animatorSet.addListener(new GM1(c10116aN1, ow2, z ? EM1.f3313a : EM1.f3314b));
        animatorSet.addListener(new C8277v3(this, 5));
    }

    /* renamed from: c */
    public final InputMethodManager m4129c() {
        Object systemService = this.f7965a.getReactContext().getSystemService("input_method");
        if (systemService instanceof InputMethodManager) {
            return (InputMethodManager) systemService;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        r0 = r0.getCurrentWindowMetrics();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        r0 = r0.getBounds();
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer m4130d() {
        /*
            r4 = this;
            DM1 r0 = r4.f7965a
            HM1 r1 = r0.getContainer()
            if (r1 == 0) goto L11
            int r0 = r1.getHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L11:
            S92 r0 = r0.getReactContext()
            android.content.res.Resources r1 = r0.getResources()
            if (r1 == 0) goto L28
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            if (r1 == 0) goto L28
            int r0 = r1.heightPixels
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L28:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            r3 = 0
            if (r1 < r2) goto L54
            java.lang.String r1 = "window"
            java.lang.Object r0 = r0.getSystemService(r1)
            boolean r1 = r0 instanceof android.view.WindowManager
            if (r1 == 0) goto L3c
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            goto L3d
        L3c:
            r0 = r3
        L3d:
            if (r0 == 0) goto L54
            android.view.WindowMetrics r0 = p000.AbstractC1204S2.m6587k(r0)
            if (r0 == 0) goto L54
            android.graphics.Rect r0 = p000.AbstractC12537pA2.m33151d(r0)
            if (r0 == 0) goto L54
            int r0 = r0.height()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.KT1.m4130d():java.lang.Integer");
    }

    /* renamed from: e */
    public final Integer m4131e() {
        if (this.f7965a.getSheetShouldOverflowTopInset()) {
            return m4130d();
        }
        Integer m4130d = m4130d();
        if (m4130d != null) {
            return Integer.valueOf(m4130d.intValue() - this.f7969e);
        }
        return null;
    }

    /* renamed from: f */
    public final void m4132f(float f) {
        int min;
        int i = this.f7970f;
        Integer m4131e = m4131e();
        if (m4131e == null) {
            throw new IllegalStateException("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
        }
        DM1 dm1 = this.f7965a;
        if (Cg2.m1316c0(dm1)) {
            KM1 contentWrapper = dm1.getContentWrapper();
            min = Math.min(Math.max(m4131e.intValue() - (contentWrapper != null ? contentWrapper.getHeight() : 0), 0), i);
        } else {
            min = Math.min(m4131e.intValue() - ((int) (C10987fk0.m29583p(((Number) AbstractC8207tz.m34804Z0(dm1.getSheetDetents().f9369a)).doubleValue(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d) * m4131e.intValue())), i);
        }
        dm1.setTranslationY(f - min);
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        CG0 cg0 = CG0.f1756n;
        AbstractC10379bz0.m10865q(view, "v");
        Mt2 mt2 = qt2.f12764a;
        boolean mo2450q = mt2.mo2450q(8);
        C9670Sw0 mo2445g = mt2.mo2445g(8);
        AbstractC10379bz0.m10864p(mo2445g, "getInsets(...)");
        C9670Sw0 mo2445g2 = mt2.mo2445g(519);
        AbstractC10379bz0.m10864p(mo2445g2, "getInsets(...)");
        C9670Sw0 mo2445g3 = mt2.mo2445g(128);
        AbstractC10379bz0.m10864p(mo2445g3, "getInsets(...)");
        int i = mo2445g2.f14253b;
        this.f7969e = Math.max(i, mo2445g3.f14253b);
        DM1 dm1 = this.f7965a;
        if (mo2450q) {
            this.f7966b = true;
            this.f7967c = new KG0(mo2445g.f14255d);
            BottomSheetBehavior<DM1> sheetBehavior = dm1.getSheetBehavior();
            if (sheetBehavior != null) {
                m4127b(this, sheetBehavior, this.f7967c, 4);
            }
        } else {
            BottomSheetBehavior<DM1> sheetBehavior2 = dm1.getSheetBehavior();
            if (sheetBehavior2 != null) {
                if (this.f7966b) {
                    m4127b(this, sheetBehavior2, C13691wG0.f59619n, 4);
                } else if (!this.f7967c.equals(cg0)) {
                    m4127b(this, sheetBehavior2, cg0, 4);
                }
            }
            this.f7967c = cg0;
            this.f7966b = false;
        }
        int i2 = mo2450q ? 0 : mo2445g2.f14255d;
        int i3 = Build.VERSION.SDK_INT;
        Et2 dt2 = i3 >= 34 ? new Dt2(qt2) : i3 >= 31 ? new Ct2(qt2) : i3 >= 30 ? new Bt2(qt2) : i3 >= 29 ? new At2(qt2) : new C14115yt2(qt2);
        dt2.mo920c(519, C9670Sw0.m6813c(mo2445g2.f14252a, i, mo2445g2.f14254c, i2));
        Qt2 mo353b = dt2.mo353b();
        AbstractC10379bz0.m10864p(mo353b, "build(...)");
        return mo353b;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        View currentFocus;
        View decorView;
        int i = JT1.f7175a[en0.ordinal()];
        DM1 dm1 = this.f7965a;
        if (i == 1) {
            Activity currentActivity = dm1.getReactContext().f13719a.getCurrentActivity();
            if (currentActivity == null || (currentFocus = currentActivity.getCurrentFocus()) == null) {
                return;
            }
            Window window = currentActivity.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                Qt2 m33688a = AbstractC12794qn2.m33688a(decorView);
                if (AbstractC10379bz0.m10859k(m33688a != null ? Boolean.valueOf(m33688a.f12764a.mo2450q(8)) : null, Boolean.TRUE)) {
                    this.f7974j = currentFocus;
                }
            }
            dm1.requestFocus();
            InputMethodManager m4129c = m4129c();
            if (m4129c != null) {
                m4129c.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                return;
            }
            return;
        }
        if (i == 2) {
            C9994Yw0 c9994Yw0 = C9994Yw0.f18916a;
            Activity currentActivity2 = dm1.getReactContext().f13719a.getCurrentActivity();
            if (currentActivity2 == null) {
                throw new IllegalStateException("[RNScreens] Attempt to access activity on detached context");
            }
            View decorView2 = currentActivity2.getWindow().getDecorView();
            AbstractC10379bz0.m10864p(decorView2, "getDecorView(...)");
            if (!C9994Yw0.f18919d || C9994Yw0.f18918c.get() == null) {
                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                AbstractC12631pn2.m33424m(decorView2, c9994Yw0);
                C9994Yw0.f18918c = new WeakReference(decorView2);
                C9994Yw0.f18919d = true;
                return;
            }
            return;
        }
        if (i == 3) {
            C9994Yw0 c9994Yw02 = C9994Yw0.f18916a;
            C9994Yw0.f18917b.add(this);
            return;
        }
        if (i == 4) {
            C9994Yw0.f18917b.remove(this);
            return;
        }
        if (i != 5) {
            return;
        }
        View view = this.f7974j;
        if (view != null) {
            view.requestFocus();
            InputMethodManager m4129c2 = m4129c();
            if (m4129c2 != null) {
                m4129c2.showSoftInput(view, 0);
            }
        }
        this.f7974j = null;
    }
}
