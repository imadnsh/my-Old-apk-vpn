package com.vungle.ads.internal;

import android.view.View;
import android.view.ViewTreeObserver;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.d1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5868d1 {

    /* renamed from: a */
    public final View.OnAttachStateChangeListener f41642a;

    /* renamed from: b */
    public int f41643b;

    /* renamed from: c */
    public InterfaceC5864c1 f41644c;

    /* renamed from: d */
    public ViewTreeObserver f41645d;

    public C5868d1(ViewOnAttachStateChangeListenerC5853b1 viewOnAttachStateChangeListenerC5853b1) {
        AbstractC10379bz0.m10865q(viewOnAttachStateChangeListenerC5853b1, "attachListener");
        this.f41642a = viewOnAttachStateChangeListenerC5853b1;
    }

    /* renamed from: a */
    public final View.OnAttachStateChangeListener m27638a() {
        return this.f41642a;
    }

    /* renamed from: b */
    public final InterfaceC5864c1 m27641b() {
        return this.f41644c;
    }

    /* renamed from: c */
    public final int m27642c() {
        return this.f41643b;
    }

    /* renamed from: d */
    public final ViewTreeObserver m27643d() {
        return this.f41645d;
    }

    /* renamed from: e */
    public final void m27644e() {
        this.f41643b = 1;
    }

    /* renamed from: a */
    public final void m27640a(InterfaceC5864c1 interfaceC5864c1) {
        this.f41644c = interfaceC5864c1;
    }

    /* renamed from: a */
    public final void m27639a(ViewTreeObserver viewTreeObserver) {
        this.f41645d = viewTreeObserver;
    }
}
