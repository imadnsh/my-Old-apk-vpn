package io.sentry.android.core;

import io.sentry.hints.InterfaceC7186a;
import io.sentry.hints.InterfaceC7197l;

/* renamed from: io.sentry.android.core.B */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6892B implements InterfaceC7186a, InterfaceC7197l {

    /* renamed from: a */
    public final boolean f47680a;

    public C6892B(boolean z) {
        this.f47680a = z;
    }

    @Override // io.sentry.hints.InterfaceC7186a
    /* renamed from: b */
    public final Long mo30698b() {
        return null;
    }

    @Override // io.sentry.hints.InterfaceC7186a
    /* renamed from: c */
    public final boolean mo30699c() {
        return true;
    }

    @Override // io.sentry.hints.InterfaceC7186a
    /* renamed from: e */
    public final String mo30700e() {
        return this.f47680a ? "anr_background" : "anr_foreground";
    }
}
