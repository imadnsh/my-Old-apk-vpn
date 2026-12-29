package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.RunnableC7004o0;
import io.sentry.android.core.internal.gestures.WindowCallbackC6961b;
import io.sentry.android.core.performance.C7015i;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.sentry.android.core.internal.util.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewTreeObserverOnDrawListenerC6984h implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a */
    public final Handler f48081a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final AtomicReference f48082b;

    /* renamed from: c */
    public final Runnable f48083c;

    public ViewTreeObserverOnDrawListenerC6984h(View view, Runnable runnable) {
        this.f48082b = new AtomicReference(view);
        this.f48083c = runnable;
    }

    /* renamed from: a */
    public static void m30841a(Activity activity, Runnable runnable, C6926T c6926t) {
        Window window = activity.getWindow();
        if (window != null) {
            View peekDecorView = window.peekDecorView();
            if (peekDecorView == null) {
                Window.Callback callback = window.getCallback();
                window.setCallback(new C7015i(callback != null ? callback : new WindowCallbackC6961b(), new RunnableC7004o0(window, callback, runnable, c6926t, 2)));
            } else {
                ViewTreeObserverOnDrawListenerC6984h viewTreeObserverOnDrawListenerC6984h = new ViewTreeObserverOnDrawListenerC6984h(peekDecorView, runnable);
                c6926t.getClass();
                peekDecorView.getViewTreeObserver().addOnDrawListener(viewTreeObserverOnDrawListenerC6984h);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        View view = (View) this.f48082b.getAndSet(null);
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC6983g(this, view));
        this.f48081a.postAtFrontOfQueue(this.f48083c);
    }
}
