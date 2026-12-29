package p000;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: qe1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewTreeObserverOnPreDrawListenerC12766qe1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final View f55699a;

    /* renamed from: b */
    public ViewTreeObserver f55700b;

    /* renamed from: c */
    public final Runnable f55701c;

    public ViewTreeObserverOnPreDrawListenerC12766qe1(View view, Runnable runnable) {
        this.f55699a = view;
        this.f55700b = view.getViewTreeObserver();
        this.f55701c = runnable;
    }

    /* renamed from: a */
    public static void m33564a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC12766qe1 viewTreeObserverOnPreDrawListenerC12766qe1 = new ViewTreeObserverOnPreDrawListenerC12766qe1(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC12766qe1);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC12766qe1);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f55700b.isAlive();
        View view = this.f55699a;
        if (isAlive) {
            this.f55700b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f55701c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f55700b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f55700b.isAlive();
        View view2 = this.f55699a;
        if (isAlive) {
            this.f55700b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
