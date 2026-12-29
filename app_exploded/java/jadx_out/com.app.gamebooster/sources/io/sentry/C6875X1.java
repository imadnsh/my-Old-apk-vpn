package io.sentry;

import io.sentry.util.AbstractC7395k;

/* renamed from: io.sentry.X1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6875X1 implements InterfaceC7128c2 {

    /* renamed from: a */
    public final InterfaceC7128c2 f47581a;

    public C6875X1() {
        if (AbstractC7395k.f49425a || !AbstractC7395k.f49426b) {
            this.f47581a = new C7314q2(1);
        } else {
            this.f47581a = new C7314q2(0);
        }
    }

    @Override // io.sentry.InterfaceC7128c2
    public final AbstractC7120b2 now() {
        return this.f47581a.now();
    }
}
