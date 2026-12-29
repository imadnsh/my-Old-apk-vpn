package com.applovin.impl;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.applovin.impl.C2641l8;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.sdk.AppLovinSdkUtils;
import io.sentry.android.core.RunnableC6909J0;
import java.lang.ref.WeakReference;

/* renamed from: com.applovin.impl.l8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2641l8 {

    /* renamed from: a */
    private final C2803p f24715a;

    /* renamed from: e */
    private final Runnable f24719e;

    /* renamed from: f */
    private final ViewTreeObserver.OnPreDrawListener f24720f;

    /* renamed from: g */
    private final WeakReference f24721g;

    /* renamed from: h */
    private final long f24722h;

    /* renamed from: k */
    private int f24725k;

    /* renamed from: l */
    private float f24726l;

    /* renamed from: m */
    private float f24727m;

    /* renamed from: n */
    private long f24728n;

    /* renamed from: b */
    private final Object f24716b = new Object();

    /* renamed from: c */
    private final Rect f24717c = new Rect();

    /* renamed from: i */
    private WeakReference f24723i = new WeakReference(null);

    /* renamed from: j */
    private WeakReference f24724j = new WeakReference(null);

    /* renamed from: o */
    private long f24729o = Long.MIN_VALUE;

    /* renamed from: d */
    private final Handler f24718d = new Handler(Looper.getMainLooper());

    /* renamed from: com.applovin.impl.l8$a */
    public interface a {
        void onLogVisibilityImpression();
    }

    public C2641l8(final View view, C2782l c2782l, a aVar) {
        this.f24715a = c2782l.m14635Q();
        this.f24722h = ((Long) c2782l.m14652a(C2548c5.f23448D1)).longValue();
        this.f24721g = new WeakReference(view);
        this.f24719e = new RunnableC6909J0(23, this, new WeakReference(aVar));
        this.f24720f = new ViewTreeObserver.OnPreDrawListener() { // from class: nA2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                boolean m12946a;
                m12946a = C2641l8.this.m12946a(view);
                return m12946a;
            }
        };
    }

    /* renamed from: c */
    private void m12951c(View view) {
        View m12758b = AbstractC2621j8.m12758b((View) this.f24721g.get());
        if (m12758b == null) {
            m12758b = AbstractC2621j8.m12758b(view);
        }
        if (m12758b == null) {
            if (C2803p.m15039a()) {
                this.f24715a.m15050a("VisibilityTracker", "Unable to set view tree observer due to no root view.");
                return;
            }
            return;
        }
        ViewTreeObserver viewTreeObserver = m12758b.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f24723i = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnPreDrawListener(this.f24720f);
        } else if (C2803p.m15039a()) {
            this.f24715a.m15057k("VisibilityTracker", "Unable to set view tree observer since the view tree observer is not alive.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12945a(WeakReference weakReference) {
        View view = (View) this.f24721g.get();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View view2 = (View) this.f24724j.get();
        if (viewGroup == null || view2 == null) {
            return;
        }
        if (!m12947a(viewGroup, view2)) {
            m12943a();
            return;
        }
        if (C2803p.m15039a()) {
            this.f24715a.m15050a("VisibilityTracker", "View met visibility requirements. Logging visibility impression..");
        }
        m12954b();
        a aVar = (a) weakReference.get();
        if (aVar != null) {
            aVar.onLogVisibilityImpression();
        }
    }

    /* renamed from: b */
    public void m12954b() {
        synchronized (this.f24716b) {
            this.f24718d.removeMessages(0);
            m12948b((View) this.f24721g.get());
            this.f24729o = Long.MIN_VALUE;
            this.f24724j.clear();
        }
    }

    /* renamed from: b */
    private boolean m12949b(View view, View view2) {
        if (view2 == null || view2.getVisibility() != 0 || view.getParent() == null || view2.getWidth() <= 0 || view2.getHeight() <= 0 || !view2.getGlobalVisibleRect(this.f24717c)) {
            return false;
        }
        long pxToDp = AppLovinSdkUtils.pxToDp(view2.getContext(), this.f24717c.height()) * AppLovinSdkUtils.pxToDp(view2.getContext(), this.f24717c.width());
        if (pxToDp < this.f24725k) {
            return false;
        }
        if ((pxToDp / (AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getHeight()) * AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getWidth()))) * 100.0f < this.f24726l) {
            return false;
        }
        return (((float) ((long) (this.f24717c.height() * this.f24717c.width()))) / ((float) ((long) (view2.getHeight() * view2.getWidth())))) * 100.0f >= this.f24727m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ boolean m12946a(View view) {
        m12943a();
        m12948b(view);
        return true;
    }

    /* renamed from: a */
    public void m12953a(AbstractC2636l3 abstractC2636l3) {
        View m12490v0;
        if (abstractC2636l3 instanceof C2576f3) {
            m12490v0 = abstractC2636l3.m11966z();
        } else if (!(abstractC2636l3 instanceof C2596h3)) {
            return;
        } else {
            m12490v0 = ((C2596h3) abstractC2636l3).m12490v0();
        }
        m12952a(abstractC2636l3.m12882n0(), abstractC2636l3.m12884p0(), abstractC2636l3.m12885q0(), abstractC2636l3.m12886r0(), m12490v0);
    }

    /* renamed from: b */
    private void m12948b(View view) {
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f24723i.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f24720f);
        } else if (view != null) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnPreDrawListener(this.f24720f);
            } else if (C2803p.m15039a()) {
                this.f24715a.m15050a("VisibilityTracker", "Could not remove on pre-draw listener. View tree observer is not alive.");
            }
        } else if (C2803p.m15039a()) {
            this.f24715a.m15050a("VisibilityTracker", "Could not remove on pre-draw listener. Root view is null.");
        }
        this.f24723i.clear();
    }

    /* renamed from: a */
    public void m12952a(int i, float f, float f2, long j, View view) {
        synchronized (this.f24716b) {
            try {
                if (C2803p.m15039a()) {
                    this.f24715a.m15050a("VisibilityTracker", "Tracking visibility for " + view);
                }
                m12954b();
                WeakReference weakReference = new WeakReference(view);
                this.f24724j = weakReference;
                this.f24725k = i;
                this.f24726l = f;
                this.f24727m = f2;
                this.f24728n = j;
                m12951c((View) weakReference.get());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m12943a() {
        this.f24718d.postDelayed(this.f24719e, this.f24722h);
    }

    /* renamed from: a */
    private boolean m12947a(View view, View view2) {
        if (m12949b(view, view2)) {
            if (this.f24729o == Long.MIN_VALUE) {
                this.f24729o = SystemClock.uptimeMillis();
            }
            if (SystemClock.uptimeMillis() - this.f24729o >= this.f24728n) {
                return true;
            }
        }
        return false;
    }
}
