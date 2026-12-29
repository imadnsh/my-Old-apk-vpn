package io.sentry;

import java.util.concurrent.Future;

/* renamed from: io.sentry.g1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7178g1 implements InterfaceC7233l0 {

    /* renamed from: a */
    public static final C7178g1 f48734a = new C7178g1();

    @Override // io.sentry.InterfaceC7233l0
    /* renamed from: a */
    public final Future mo31123a(long j, Runnable runnable) {
        return new FutureC7181h();
    }

    @Override // io.sentry.InterfaceC7233l0
    /* renamed from: b */
    public final void mo31124b(long j) {
    }

    @Override // io.sentry.InterfaceC7233l0
    public final boolean isClosed() {
        return false;
    }

    @Override // io.sentry.InterfaceC7233l0
    public final Future submit(Runnable runnable) {
        return new FutureC7181h();
    }
}
