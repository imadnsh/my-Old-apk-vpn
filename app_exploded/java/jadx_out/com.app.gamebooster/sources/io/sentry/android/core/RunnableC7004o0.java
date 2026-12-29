package io.sentry.android.core;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import io.sentry.C6864U2;
import io.sentry.C7360t1;
import io.sentry.C7383u1;
import io.sentry.InterfaceC7182h0;
import io.sentry.android.core.internal.util.ViewTreeObserverOnDrawListenerC6984h;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.sentry.android.core.o0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC7004o0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48151a;

    /* renamed from: b */
    public final /* synthetic */ Object f48152b;

    /* renamed from: c */
    public final /* synthetic */ Object f48153c;

    /* renamed from: d */
    public final /* synthetic */ Object f48154d;

    /* renamed from: e */
    public final /* synthetic */ Object f48155e;

    public /* synthetic */ RunnableC7004o0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f48151a = i;
        this.f48152b = obj;
        this.f48153c = obj2;
        this.f48154d = obj3;
        this.f48155e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48151a) {
            case 0:
                C7017q0 c7017q0 = (C7017q0) this.f48152b;
                InterfaceC7182h0 interfaceC7182h0 = (InterfaceC7182h0) this.f48153c;
                C7360t1 c7360t1 = (C7360t1) this.f48154d;
                C6864U2 c6864u2 = (C6864U2) this.f48155e;
                if (c7017q0.f48212l.get()) {
                    return;
                }
                C7383u1 c7383u1 = new C7383u1(c7360t1.f49343a, c7360t1.f49344b, c7360t1.f49346d, c7360t1.f49345c, Double.valueOf(c7360t1.f49347e), c7360t1.f49348f, c6864u2);
                c7383u1.f49401k = c7360t1.f49349g;
                interfaceC7182h0.mo30561k(c7383u1);
                return;
            case 1:
                ScreenshotEventProcessor screenshotEventProcessor = (ScreenshotEventProcessor) this.f48152b;
                AtomicReference atomicReference = (AtomicReference) this.f48153c;
                Activity activity = (Activity) this.f48154d;
                CountDownLatch countDownLatch = (CountDownLatch) this.f48155e;
                screenshotEventProcessor.getClass();
                try {
                    atomicReference.set(screenshotEventProcessor.m30770a(activity));
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            default:
                Window window = (Window) this.f48152b;
                Window.Callback callback = (Window.Callback) this.f48153c;
                Runnable runnable = (Runnable) this.f48154d;
                C6926T c6926t = (C6926T) this.f48155e;
                View peekDecorView = window.peekDecorView();
                if (peekDecorView != null) {
                    window.setCallback(callback);
                    ViewTreeObserverOnDrawListenerC6984h viewTreeObserverOnDrawListenerC6984h = new ViewTreeObserverOnDrawListenerC6984h(peekDecorView, runnable);
                    c6926t.getClass();
                    peekDecorView.getViewTreeObserver().addOnDrawListener(viewTreeObserverOnDrawListenerC6984h);
                    return;
                }
                return;
        }
    }
}
