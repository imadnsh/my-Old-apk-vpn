package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.hints.AbstractC7188c;
import io.sentry.hints.InterfaceC7186a;
import io.sentry.hints.InterfaceC7187b;
import io.sentry.protocol.C7307w;

/* renamed from: io.sentry.android.core.C */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6894C extends AbstractC7188c implements InterfaceC7187b, InterfaceC7186a {

    /* renamed from: d */
    public final long f47681d;

    /* renamed from: e */
    public final boolean f47682e;

    /* renamed from: f */
    public final boolean f47683f;

    public C6894C(long j, ILogger iLogger, long j2, boolean z, boolean z2) {
        super(j, iLogger);
        this.f47681d = j2;
        this.f47682e = z;
        this.f47683f = z2;
    }

    @Override // io.sentry.hints.InterfaceC7187b
    /* renamed from: a */
    public final boolean mo30701a() {
        return this.f47682e;
    }

    @Override // io.sentry.hints.InterfaceC7186a
    /* renamed from: b */
    public final Long mo30698b() {
        return Long.valueOf(this.f47681d);
    }

    @Override // io.sentry.hints.InterfaceC7186a
    /* renamed from: c */
    public final boolean mo30699c() {
        return false;
    }

    @Override // io.sentry.hints.InterfaceC7186a
    /* renamed from: e */
    public final String mo30700e() {
        return this.f47683f ? "anr_background" : "anr_foreground";
    }

    @Override // io.sentry.hints.AbstractC7188c
    /* renamed from: f */
    public final boolean mo30702f(C7307w c7307w) {
        return true;
    }

    @Override // io.sentry.hints.AbstractC7188c
    /* renamed from: g */
    public final void mo30703g(C7307w c7307w) {
    }
}
