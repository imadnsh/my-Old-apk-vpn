package io.sentry;

import io.sentry.hints.AbstractC7188c;
import io.sentry.hints.InterfaceC7194i;
import io.sentry.hints.InterfaceC7197l;
import io.sentry.protocol.C7307w;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.sentry.r3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7320r3 extends AbstractC7188c implements InterfaceC7194i, InterfaceC7197l {

    /* renamed from: d */
    public final AtomicReference f49210d;

    public C7320r3(long j, ILogger iLogger) {
        super(j, iLogger);
        this.f49210d = new AtomicReference();
    }

    @Override // io.sentry.hints.AbstractC7188c
    /* renamed from: f */
    public final boolean mo30702f(C7307w c7307w) {
        C7307w c7307w2 = (C7307w) this.f49210d.get();
        return c7307w2 != null && c7307w2.equals(c7307w);
    }

    @Override // io.sentry.hints.AbstractC7188c
    /* renamed from: g */
    public final void mo30703g(C7307w c7307w) {
        this.f49210d.set(c7307w);
    }
}
