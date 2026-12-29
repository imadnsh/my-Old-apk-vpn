package com.vungle.ads.internal;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.ViewTreeObserverOnPreDrawListenerC6715hm;

/* renamed from: com.vungle.ads.internal.f1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5943f1 {

    /* renamed from: a */
    public final Map f41808a;

    /* renamed from: b */
    public final Handler f41809b;

    /* renamed from: c */
    public final Rect f41810c;

    /* renamed from: d */
    public final ViewTreeObserver.OnPreDrawListener f41811d;

    /* renamed from: e */
    public final RunnableC5893e1 f41812e;

    /* renamed from: f */
    public boolean f41813f;

    public C5943f1(WeakHashMap weakHashMap, Handler handler) {
        AbstractC10379bz0.m10865q(weakHashMap, "trackedViews");
        AbstractC10379bz0.m10865q(handler, "visibilityHandler");
        this.f41808a = weakHashMap;
        this.f41809b = handler;
        this.f41810c = new Rect();
        this.f41811d = new ViewTreeObserverOnPreDrawListenerC6715hm(this, 2);
        this.f41812e = new RunnableC5893e1(this);
    }

    /* renamed from: b */
    public static final void m27790b(C5943f1 c5943f1, View view) {
        ViewTreeObserver viewTreeObserver;
        C5868d1 c5868d1 = (C5868d1) c5943f1.f41808a.get(view);
        if (c5868d1 == null || (viewTreeObserver = c5868d1.f41645d) == null) {
            return;
        }
        c5868d1.f41645d = null;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(c5943f1.f41811d);
        }
    }

    /* renamed from: d */
    public static final boolean m27792d(C5943f1 c5943f1) {
        AbstractC10379bz0.m10865q(c5943f1, "this$0");
        if (!c5943f1.f41813f) {
            c5943f1.f41813f = true;
            c5943f1.f41809b.postDelayed(c5943f1.f41812e, 100L);
        }
        return true;
    }

    /* renamed from: a */
    public static final boolean m27788a(C5943f1 c5943f1, View view, int i) {
        c5943f1.getClass();
        if (view != null && view.getVisibility() == 0 && view.getParent() != null) {
            ViewParent parent = view.getParent();
            while (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.getVisibility() != 0) {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28589c("ImpressionTracker", "Parent visibility is not visible: " + parent);
                    return false;
                }
                parent = viewGroup.getParent();
            }
            if (view.getGlobalVisibleRect(c5943f1.f41810c)) {
                long height = c5943f1.f41810c.height() * c5943f1.f41810c.width();
                long height2 = view.getHeight() * view.getWidth();
                if (height2 > 0 && 100 * height >= i * height2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final void m27789b(C5943f1 c5943f1) {
        if (c5943f1.f41813f) {
            return;
        }
        c5943f1.f41813f = true;
        c5943f1.f41809b.postDelayed(c5943f1.f41812e, 100L);
    }

    public C5943f1() {
        this(new WeakHashMap(10), new Handler(Looper.getMainLooper()));
    }

    /* renamed from: a */
    public final void m27795a(View view, InterfaceC5864c1 interfaceC5864c1) {
        C5868d1 c5868d1;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C5868d1 c5868d12 = (C5868d1) this.f41808a.get(view);
        if (c5868d12 == null) {
            c5868d12 = new C5868d1(new ViewOnAttachStateChangeListenerC5853b1(this));
            this.f41808a.put(view, c5868d12);
            view.addOnAttachStateChangeListener(c5868d12.m27638a());
            if (view.isAttachedToWindow() && (c5868d1 = (C5868d1) this.f41808a.get(view)) != null && c5868d1.m27643d() != (viewTreeObserver = view.getViewTreeObserver())) {
                C5868d1 c5868d13 = (C5868d1) this.f41808a.get(view);
                if (c5868d13 != null && (viewTreeObserver2 = c5868d13.f41645d) != null) {
                    c5868d13.f41645d = null;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.removeOnPreDrawListener(this.f41811d);
                    }
                }
                if (!viewTreeObserver.isAlive()) {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28583a("f1", "ViewTreeObserver of the tracked view's window is not alive, falling back to polling");
                } else {
                    viewTreeObserver.addOnPreDrawListener(this.f41811d);
                    c5868d1.m27639a(viewTreeObserver);
                }
            }
            if (!this.f41813f) {
                this.f41813f = true;
                this.f41809b.postDelayed(this.f41812e, 100L);
            }
        }
        c5868d12.m27644e();
        c5868d12.m27640a(interfaceC5864c1);
    }

    /* renamed from: a */
    public static final void m27787a(C5943f1 c5943f1, View view) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        if (c5943f1.f41808a.get(view) != null) {
            C5868d1 c5868d1 = (C5868d1) c5943f1.f41808a.get(view);
            if (c5868d1 != null && c5868d1.m27643d() != (viewTreeObserver = view.getViewTreeObserver())) {
                C5868d1 c5868d12 = (C5868d1) c5943f1.f41808a.get(view);
                if (c5868d12 != null && (viewTreeObserver2 = c5868d12.f41645d) != null) {
                    c5868d12.f41645d = null;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.removeOnPreDrawListener(c5943f1.f41811d);
                    }
                }
                if (!viewTreeObserver.isAlive()) {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28583a("f1", "ViewTreeObserver of the tracked view's window is not alive, falling back to polling");
                } else {
                    viewTreeObserver.addOnPreDrawListener(c5943f1.f41811d);
                    c5868d1.m27639a(viewTreeObserver);
                }
            }
            if (c5943f1.f41813f) {
                return;
            }
            c5943f1.f41813f = true;
            c5943f1.f41809b.postDelayed(c5943f1.f41812e, 100L);
        }
    }

    /* renamed from: a */
    public final void m27794a(View view) {
        ViewTreeObserver viewTreeObserver;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C5868d1 c5868d1 = (C5868d1) this.f41808a.get(view);
        if (c5868d1 != null && (viewTreeObserver = c5868d1.f41645d) != null) {
            c5868d1.f41645d = null;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f41811d);
            }
        }
        C5868d1 c5868d12 = (C5868d1) this.f41808a.remove(view);
        if (c5868d12 != null) {
            view.removeOnAttachStateChangeListener(c5868d12.m27638a());
        }
    }

    /* renamed from: a */
    public final void m27793a() {
        Iterator it = AbstractC8207tz.m34825u1(this.f41808a.keySet()).iterator();
        while (it.hasNext()) {
            m27794a((View) it.next());
        }
        this.f41809b.removeCallbacks(this.f41812e);
        this.f41813f = false;
    }
}
