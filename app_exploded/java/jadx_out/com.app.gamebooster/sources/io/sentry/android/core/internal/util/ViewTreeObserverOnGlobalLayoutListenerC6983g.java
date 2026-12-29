package io.sentry.android.core.internal.util;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: io.sentry.android.core.internal.util.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC6983g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a */
    public final /* synthetic */ View f48079a;

    /* renamed from: b */
    public final /* synthetic */ ViewTreeObserverOnDrawListenerC6984h f48080b;

    public ViewTreeObserverOnGlobalLayoutListenerC6983g(ViewTreeObserverOnDrawListenerC6984h viewTreeObserverOnDrawListenerC6984h, View view) {
        this.f48080b = viewTreeObserverOnDrawListenerC6984h;
        this.f48079a = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.f48079a;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        view.getViewTreeObserver().removeOnDrawListener(this.f48080b);
    }
}
