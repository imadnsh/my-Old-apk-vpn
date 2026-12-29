package p000;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* renamed from: Ke */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0716Ke implements InterfaceC9255Ld1 {

    /* renamed from: a */
    public final /* synthetic */ int f8089a;

    /* renamed from: b */
    public final Object f8090b;

    public /* synthetic */ C0716Ke(Object obj, int i) {
        this.f8089a = i;
        this.f8090b = obj;
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        int i;
        int i2;
        boolean z;
        Qt2 qt22;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3 = this.f8089a;
        Object obj = this.f8090b;
        switch (i3) {
            case 0:
                C0977Oe c0977Oe = (C0977Oe) obj;
                Qt2 qt23 = c0977Oe.getFitsSystemWindows() ? qt2 : null;
                if (!Objects.equals(c0977Oe.f11018g, qt23)) {
                    c0977Oe.f11018g = qt23;
                    c0977Oe.setWillNotDraw(!(c0977Oe.f11034w != null && c0977Oe.getTopInset() > 0));
                    c0977Oe.requestLayout();
                    break;
                }
                break;
            case 1:
                int m6117d = qt2.m6117d();
                LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) obj;
                Context context = layoutInflaterFactory2C7823of.f54164k;
                int m6117d2 = qt2.m6117d();
                ActionBarContextView actionBarContextView = layoutInflaterFactory2C7823of.f54175v;
                if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    i = 0;
                    i2 = 8;
                    z = false;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C7823of.f54175v.getLayoutParams();
                    if (layoutInflaterFactory2C7823of.f54175v.isShown()) {
                        if (layoutInflaterFactory2C7823of.f54158d0 == null) {
                            layoutInflaterFactory2C7823of.f54158d0 = new Rect();
                            layoutInflaterFactory2C7823of.f54159e0 = new Rect();
                        }
                        Rect rect = layoutInflaterFactory2C7823of.f54158d0;
                        Rect rect2 = layoutInflaterFactory2C7823of.f54159e0;
                        rect.set(qt2.m6115b(), qt2.m6117d(), qt2.m6116c(), qt2.m6114a());
                        ViewGroup viewGroup = layoutInflaterFactory2C7823of.f54130B;
                        if (Build.VERSION.SDK_INT >= 29) {
                            AbstractC10678dp2.m28919a(viewGroup, rect, rect2);
                        } else {
                            if (!AbstractC11656jp2.f50386a) {
                                AbstractC11656jp2.f50386a = true;
                                try {
                                    Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                                    AbstractC11656jp2.f50387b = declaredMethod;
                                    if (!declaredMethod.isAccessible()) {
                                        AbstractC11656jp2.f50387b.setAccessible(true);
                                    }
                                } catch (NoSuchMethodException unused) {
                                    Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                                }
                            }
                            Method method = AbstractC11656jp2.f50387b;
                            if (method != null) {
                                try {
                                    method.invoke(viewGroup, rect, rect2);
                                } catch (Exception e) {
                                    Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                                }
                            }
                        }
                        int i4 = rect.top;
                        int i5 = rect.left;
                        int i6 = rect.right;
                        ViewGroup viewGroup2 = layoutInflaterFactory2C7823of.f54130B;
                        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                        Qt2 m33688a = AbstractC12794qn2.m33688a(viewGroup2);
                        int m6115b = m33688a == null ? 0 : m33688a.m6115b();
                        int m6116c = m33688a == null ? 0 : m33688a.m6116c();
                        if (marginLayoutParams.topMargin == i4 && marginLayoutParams.leftMargin == i5 && marginLayoutParams.rightMargin == i6) {
                            z3 = false;
                        } else {
                            marginLayoutParams.topMargin = i4;
                            marginLayoutParams.leftMargin = i5;
                            marginLayoutParams.rightMargin = i6;
                            z3 = true;
                        }
                        if (i4 <= 0 || layoutInflaterFactory2C7823of.f54132D != null) {
                            z4 = true;
                            i2 = 8;
                            View view2 = layoutInflaterFactory2C7823of.f54132D;
                            if (view2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                                int i7 = marginLayoutParams2.height;
                                int i8 = marginLayoutParams.topMargin;
                                if (i7 != i8 || marginLayoutParams2.leftMargin != m6115b || marginLayoutParams2.rightMargin != m6116c) {
                                    marginLayoutParams2.height = i8;
                                    marginLayoutParams2.leftMargin = m6115b;
                                    marginLayoutParams2.rightMargin = m6116c;
                                    layoutInflaterFactory2C7823of.f54132D.setLayoutParams(marginLayoutParams2);
                                }
                            }
                        } else {
                            View view3 = new View(context);
                            layoutInflaterFactory2C7823of.f54132D = view3;
                            i2 = 8;
                            view3.setVisibility(8);
                            z4 = true;
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                            layoutParams.leftMargin = m6115b;
                            layoutParams.rightMargin = m6116c;
                            layoutInflaterFactory2C7823of.f54130B.addView(layoutInflaterFactory2C7823of.f54132D, -1, layoutParams);
                        }
                        View view4 = layoutInflaterFactory2C7823of.f54132D;
                        boolean z5 = view4 != null ? z4 : false;
                        if (z5 && view4.getVisibility() != 0) {
                            View view5 = layoutInflaterFactory2C7823of.f54132D;
                            view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(2131099654) : context.getColor(2131099653));
                        }
                        if (!layoutInflaterFactory2C7823of.f54137I && z5) {
                            m6117d2 = 0;
                        }
                        z = z5;
                        z2 = z3;
                        i = 0;
                    } else {
                        z2 = true;
                        i2 = 8;
                        i = 0;
                        if (marginLayoutParams.topMargin != 0) {
                            marginLayoutParams.topMargin = 0;
                            z = false;
                        } else {
                            z = false;
                            z2 = false;
                        }
                    }
                    if (z2) {
                        layoutInflaterFactory2C7823of.f54175v.setLayoutParams(marginLayoutParams);
                    }
                }
                View view6 = layoutInflaterFactory2C7823of.f54132D;
                if (view6 != null) {
                    if (!z) {
                        i = i2;
                    }
                    view6.setVisibility(i);
                }
                if (m6117d != m6117d2) {
                    int m6115b2 = qt2.m6115b();
                    int m6116c2 = qt2.m6116c();
                    int m6114a = qt2.m6114a();
                    qt2.getClass();
                    int i9 = Build.VERSION.SDK_INT;
                    Et2 dt2 = i9 >= 34 ? new Dt2(qt2) : i9 >= 31 ? new Ct2(qt2) : i9 >= 30 ? new Bt2(qt2) : i9 >= 29 ? new At2(qt2) : new C14115yt2(qt2);
                    dt2.mo357g(C9670Sw0.m6813c(m6115b2, m6117d2, m6116c2, m6114a));
                    qt22 = dt2.mo353b();
                } else {
                    qt22 = qt2;
                }
                break;
            case 2:
                AbstractC10379bz0.m10865q(view, "v");
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((InterfaceC9255Ld1) it.next()).mo1405j(view, qt2);
                }
                break;
            default:
                Mt2 mt2 = qt2.f12764a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                if (!Objects.equals(coordinatorLayout.f20817m, qt2)) {
                    coordinatorLayout.f20817m = qt2;
                    boolean z6 = qt2.m6117d() > 0;
                    coordinatorLayout.f20818n = z6;
                    coordinatorLayout.setWillNotDraw(!z6 && coordinatorLayout.getBackground() == null);
                    if (!mt2.mo2808o()) {
                        int childCount = coordinatorLayout.getChildCount();
                        for (int i10 = 0; i10 < childCount; i10++) {
                            View childAt = coordinatorLayout.getChildAt(i10);
                            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                            if (!childAt.getFitsSystemWindows() || ((C1017PF) childAt.getLayoutParams()).f11431a == null || !mt2.mo2808o()) {
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                    break;
                }
                break;
        }
        return qt2;
    }

    public C0716Ke() {
        this.f8089a = 2;
        this.f8090b = new ArrayList();
    }
}
