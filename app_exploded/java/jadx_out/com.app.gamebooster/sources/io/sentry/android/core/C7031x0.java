package io.sentry.android.core;

import io.sentry.InterfaceC6851R1;
import io.sentry.react.C7328g;
import io.sentry.util.C7385a;
import p000.C10502cl2;

/* renamed from: io.sentry.android.core.x0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7031x0 implements InterfaceC6851R1 {

    /* renamed from: a */
    public final /* synthetic */ int f48269a;

    public /* synthetic */ C7031x0(int i) {
        this.f48269a = i;
    }

    @Override // io.sentry.InterfaceC6851R1
    /* renamed from: a */
    public final void mo30593a(SentryAndroidOptions sentryAndroidOptions) {
        switch (this.f48269a) {
            case 0:
                C7385a c7385a = AbstractC7035z0.f48291b;
                break;
            case 1:
                sentryAndroidOptions.setLogger(C7328g.f49220q);
                break;
            default:
                sentryAndroidOptions.setBeforeSend(new C10502cl2(sentryAndroidOptions.getBeforeSend(), 29));
                break;
        }
    }
}
