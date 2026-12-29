package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.hints.AbstractC7188c;
import io.sentry.hints.InterfaceC7187b;
import io.sentry.hints.InterfaceC7192g;
import io.sentry.protocol.C7307w;

/* renamed from: io.sentry.android.core.R0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6924R0 extends AbstractC7188c implements InterfaceC7187b, InterfaceC7192g {

    /* renamed from: d */
    public final long f47786d;

    /* renamed from: e */
    public final boolean f47787e;

    public C6924R0(long j, ILogger iLogger, long j2, boolean z) {
        super(j, iLogger);
        this.f47786d = j2;
        this.f47787e = z;
    }

    @Override // io.sentry.hints.InterfaceC7187b
    /* renamed from: a */
    public final boolean mo30701a() {
        return this.f47787e;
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
