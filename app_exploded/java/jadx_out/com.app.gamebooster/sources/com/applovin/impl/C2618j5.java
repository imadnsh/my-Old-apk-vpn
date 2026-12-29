package com.applovin.impl;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import io.sentry.android.core.RunnableC7022t;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import p000.ViewTreeObserverOnPreDrawListenerC6715hm;

/* renamed from: com.applovin.impl.j5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2618j5 {

    /* renamed from: a */
    private final WeakHashMap f24544a = new WeakHashMap();

    /* renamed from: b */
    private final Object f24545b = new Object();

    /* renamed from: c */
    private final Handler f24546c = new Handler();

    /* renamed from: d */
    private boolean f24547d = false;

    /* renamed from: e */
    private final WeakReference f24548e;

    /* renamed from: f */
    private final ViewTreeObserver.OnPreDrawListener f24549f;

    /* renamed from: g */
    private a f24550g;

    /* renamed from: com.applovin.impl.j5$a */
    public interface a {
        /* renamed from: a */
        void mo12736a(int i, int i2);
    }

    public C2618j5(View view) {
        this.f24548e = new WeakReference(view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            this.f24549f = null;
            return;
        }
        ViewTreeObserverOnPreDrawListenerC6715hm viewTreeObserverOnPreDrawListenerC6715hm = new ViewTreeObserverOnPreDrawListenerC6715hm(this, 3);
        this.f24549f = viewTreeObserverOnPreDrawListenerC6715hm;
        viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC6715hm);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m12730c() {
        synchronized (this.f24545b) {
            try {
                this.f24547d = false;
                int i = -1;
                int i2 = -1;
                for (Map.Entry entry : this.f24544a.entrySet()) {
                    if (m12726a((View) entry.getKey())) {
                        Integer num = (Integer) entry.getValue();
                        if (i == -1 && i2 == -1) {
                            i = num.intValue();
                            i2 = num.intValue();
                        } else {
                            i = Math.min(i, ((Integer) entry.getValue()).intValue());
                            i2 = Math.max(i2, ((Integer) entry.getValue()).intValue());
                        }
                    }
                }
                a aVar = this.f24550g;
                if (aVar != null) {
                    aVar.mo12736a(i, i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    private void m12731d() {
        if (this.f24547d) {
            return;
        }
        this.f24547d = true;
        this.f24546c.postDelayed(new RunnableC7022t(this, 19), 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ boolean m12729b() {
        m12731d();
        return true;
    }

    /* renamed from: a */
    public void m12732a() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener;
        this.f24550g = null;
        View view = (View) this.f24548e.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (onPreDrawListener = this.f24549f) != null) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
            this.f24548e.clear();
        }
    }

    /* renamed from: b */
    public void m12735b(View view) {
        synchronized (this.f24545b) {
            this.f24544a.remove(view);
        }
    }

    /* renamed from: a */
    public void m12734a(a aVar) {
        this.f24550g = aVar;
    }

    /* renamed from: a */
    public void m12733a(View view, int i) {
        synchronized (this.f24545b) {
            this.f24544a.put(view, Integer.valueOf(i));
            m12731d();
        }
    }

    /* renamed from: a */
    private boolean m12726a(View view) {
        return (view == null || view.getVisibility() != 0 || view.getParent() == null) ? false : true;
    }
}
