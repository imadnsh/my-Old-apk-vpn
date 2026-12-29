package p000;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: Fd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8930Fd0 {
    /* renamed from: f */
    public static void m2310f(View view, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i) == view) {
                return;
            }
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        if (AbstractC12631pn2.m33417f(view) != null) {
            list.add(view);
        }
        for (int i2 = size; i2 < list.size(); i2++) {
            View view2 = (View) list.get(i2);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            if (list.get(i4) == childAt) {
                                break;
                            } else {
                                i4++;
                            }
                        } else if (AbstractC12631pn2.m33417f(childAt) != null) {
                            list.add(childAt);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public static void m2311j(View view, Rect rect) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r1[0], r1[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* renamed from: k */
    public static boolean m2312k(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: a */
    public abstract void mo1552a(View view, Object obj);

    /* renamed from: b */
    public abstract void mo1553b(Object obj, ArrayList arrayList);

    /* renamed from: c */
    public void mo2313c(Object obj) {
    }

    /* renamed from: d */
    public void mo2314d(Object obj, RunnableC1614YN runnableC1614YN) {
    }

    /* renamed from: e */
    public abstract void mo1554e(ViewGroup viewGroup, Object obj);

    /* renamed from: g */
    public abstract boolean mo1555g(Object obj);

    /* renamed from: h */
    public abstract Object mo1556h(Object obj);

    /* renamed from: i */
    public Object mo2315i(ViewGroup viewGroup, Object obj) {
        return null;
    }

    /* renamed from: l */
    public abstract boolean mo1557l();

    /* renamed from: m */
    public abstract boolean mo1558m(Object obj);

    /* renamed from: n */
    public abstract Object mo1559n(Object obj, Object obj2, Object obj3);

    /* renamed from: o */
    public abstract Object mo1560o(Object obj, Object obj2);

    /* renamed from: p */
    public abstract void mo1561p(Object obj, View view, ArrayList arrayList);

    /* renamed from: q */
    public abstract void mo1562q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2);

    /* renamed from: r */
    public void mo2316r(Object obj, float f) {
    }

    /* renamed from: s */
    public abstract void mo1563s(View view, Object obj);

    /* renamed from: t */
    public abstract void mo1564t(Object obj, Rect rect);

    /* renamed from: u */
    public abstract void mo1565u(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Object obj, C7923pu c7923pu, Runnable runnable);

    /* renamed from: v */
    public void mo2317v(Object obj, C7923pu c7923pu, RunnableC7512k5 runnableC7512k5, Runnable runnable) {
        ((RunnableC0896NP) runnable).run();
    }

    /* renamed from: w */
    public abstract void mo1566w(Object obj, View view, ArrayList arrayList);

    /* renamed from: x */
    public abstract void mo1567x(Object obj, ArrayList arrayList, ArrayList arrayList2);

    /* renamed from: y */
    public abstract Object mo1568y(Object obj);
}
