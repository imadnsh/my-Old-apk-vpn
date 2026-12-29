package com.vungle.ads.internal;

import android.view.View;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.b1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewOnAttachStateChangeListenerC5853b1 implements View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final WeakReference f41622a;

    public ViewOnAttachStateChangeListenerC5853b1(C5943f1 c5943f1) {
        AbstractC10379bz0.m10865q(c5943f1, "tracker");
        this.f41622a = new WeakReference(c5943f1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AbstractC10379bz0.m10865q(view, "v");
        C5943f1 c5943f1 = (C5943f1) this.f41622a.get();
        if (c5943f1 != null) {
            C5943f1.m27787a(c5943f1, view);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AbstractC10379bz0.m10865q(view, "v");
        C5943f1 c5943f1 = (C5943f1) this.f41622a.get();
        if (c5943f1 != null) {
            C5943f1.m27790b(c5943f1, view);
        }
    }
}
