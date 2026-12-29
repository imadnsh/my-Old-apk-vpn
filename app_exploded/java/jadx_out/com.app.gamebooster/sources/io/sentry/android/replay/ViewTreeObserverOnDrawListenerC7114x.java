package io.sentry.android.replay;

import android.view.View;
import android.view.ViewTreeObserver;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.screenshot.C7083c;
import io.sentry.android.replay.screenshot.InterfaceC7089i;
import io.sentry.android.replay.util.C7094b;
import io.sentry.config.AbstractC7152a;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.C0834MR;
import p000.Hu2;

/* renamed from: io.sentry.android.replay.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewTreeObserverOnDrawListenerC7114x implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a */
    public final SentryAndroidOptions f48562a;

    /* renamed from: b */
    public WeakReference f48563b;

    /* renamed from: c */
    public final AtomicBoolean f48564c;

    /* renamed from: d */
    public final AtomicBoolean f48565d;

    /* renamed from: e */
    public final InterfaceC7089i f48566e;

    public ViewTreeObserverOnDrawListenerC7114x(SentryAndroidOptions sentryAndroidOptions, ReplayIntegration replayIntegration, C7115y c7115y, C7045E c7045e) {
        InterfaceC7089i c7083c;
        AbstractC10379bz0.m10865q(c7045e, "executorProvider");
        this.f48562a = sentryAndroidOptions;
        this.f48564c = new AtomicBoolean(true);
        C7094b c7094b = new C7094b();
        this.f48565d = new AtomicBoolean(false);
        int i = AbstractC7113w.f48561a[sentryAndroidOptions.getSessionReplay().f47610p.ordinal()];
        if (i == 1) {
            c7083c = new C7083c(sentryAndroidOptions, replayIntegration, c7115y, c7045e);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            c7083c = new C0834MR(c7045e, replayIntegration, sentryAndroidOptions, c7115y, c7094b, new Hu2(this, 1));
        }
        this.f48566e = c7083c;
    }

    /* renamed from: a */
    public final void m30953a(View view) {
        AbstractC10379bz0.m10865q(view, "root");
        WeakReference weakReference = this.f48563b;
        m30955c(weakReference != null ? (View) weakReference.get() : null);
        WeakReference weakReference2 = this.f48563b;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.f48563b = new WeakReference(view);
        AbstractC7152a.m31031a(view, this);
        this.f48565d.set(true);
        this.f48566e.onContentChanged();
    }

    /* renamed from: b */
    public final void m30954b() {
        SentryAndroidOptions sentryAndroidOptions = this.f48562a;
        boolean z = sentryAndroidOptions.getSessionReplay().f47609o;
        AtomicBoolean atomicBoolean = this.f48564c;
        if (z) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Capturing screenshot, isCapturing: %s", Boolean.valueOf(atomicBoolean.get()));
        }
        if (!atomicBoolean.get()) {
            if (sentryAndroidOptions.getSessionReplay().f47609o) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "ScreenshotRecorder is paused, not capturing screenshot", new Object[0]);
                return;
            }
            return;
        }
        boolean z2 = sentryAndroidOptions.getSessionReplay().f47609o;
        InterfaceC7089i interfaceC7089i = this.f48566e;
        AtomicBoolean atomicBoolean2 = this.f48565d;
        if (z2) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Capturing screenshot, contentChanged: %s, lastCaptureSuccessful: %s", Boolean.valueOf(atomicBoolean2.get()), Boolean.valueOf(interfaceC7089i.mo4721a()));
        }
        if (!atomicBoolean2.get()) {
            interfaceC7089i.mo4722b();
            return;
        }
        WeakReference weakReference = this.f48563b;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (AbstractC7152a.m31015A(view) == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        try {
            atomicBoolean2.set(false);
            interfaceC7089i.mo4723c(view);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to capture replay recording", th);
        }
    }

    /* renamed from: c */
    public final void m30955c(View view) {
        this.f48562a.getReplayController().getClass();
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnDrawListener(this);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        if (this.f48564c.get()) {
            WeakReference weakReference = this.f48563b;
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
                this.f48562a.getLogger().mo30505i(EnumC7361t2.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            } else {
                this.f48565d.set(true);
                this.f48566e.onContentChanged();
            }
        }
    }
}
