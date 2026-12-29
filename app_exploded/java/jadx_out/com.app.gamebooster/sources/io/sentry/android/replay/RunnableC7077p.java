package io.sentry.android.replay;

import io.sentry.AbstractC6855S1;
import io.sentry.EnumC6853S;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.capture.AbstractC7052c;
import io.sentry.android.replay.capture.C7062m;
import io.sentry.android.replay.capture.InterfaceC7060k;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC10379bz0;
import p000.C10502cl2;
import p000.YE1;

/* renamed from: io.sentry.android.replay.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC7077p implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48453a;

    /* renamed from: b */
    public final /* synthetic */ ReplayIntegration f48454b;

    /* renamed from: c */
    public final /* synthetic */ Object f48455c;

    public /* synthetic */ RunnableC7077p(ReplayIntegration replayIntegration, Object obj, int i) {
        this.f48453a = i;
        this.f48454b = replayIntegration;
        this.f48455c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48453a) {
            case 0:
                C7074m c7074m = (C7074m) this.f48455c;
                long j = c7074m.f48440a;
                C7307w c7307w = c7074m.f48442c;
                ReplayIntegration replayIntegration = this.f48454b;
                AtomicReference atomicReference = replayIntegration.f48342o;
                C7074m c7074m2 = (C7074m) atomicReference.get();
                InterfaceC7060k interfaceC7060k = c7074m2.f48443d;
                if (!c7074m2.m30941c(j, c7307w) || interfaceC7060k == null) {
                    if (replayIntegration.f48332e != null) {
                        AbstractC6855S1.m30600c(null, new C10502cl2(c7307w, 25));
                    }
                    SentryAndroidOptions sentryAndroidOptions = replayIntegration.f48331d;
                    if (sentryAndroidOptions != null) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Replay was stopped or restarted before capture could run, not capturing replay", new Object[0]);
                        return;
                    } else {
                        AbstractC10379bz0.m10851d0("options");
                        throw null;
                    }
                }
                YE1 ye1 = new YE1();
                ye1.f18428a = interfaceC7060k;
                interfaceC7060k.mo30925c(new C7076o(replayIntegration, j, c7307w, ye1), false);
                InterfaceC7060k mo30926e = interfaceC7060k.mo30926e();
                ye1.f18428a = mo30926e;
                C7307w m30917h = ((AbstractC7052c) mo30926e).m30917h();
                if (m30917h == null) {
                    m30917h = C7307w.f49159b;
                }
                AbstractC10379bz0.m10862n(m30917h);
                atomicReference.set(C7074m.m30939a(c7074m2, null, m30917h, (InterfaceC7060k) ye1.f18428a, 3));
                return;
            case 1:
                EnumC6853S enumC6853S = (EnumC6853S) this.f48455c;
                ReplayIntegration replayIntegration2 = this.f48454b;
                replayIntegration2.f48330c = enumC6853S;
                if (((C7074m) replayIntegration2.f48342o.get()).f48443d instanceof C7062m) {
                    if (enumC6853S == EnumC6853S.DISCONNECTED) {
                        replayIntegration2.m30910j0();
                        return;
                    } else {
                        ReplayIntegration.m30905M(replayIntegration2);
                        return;
                    }
                }
                return;
            default:
                C7377p c7377p = (C7377p) this.f48455c;
                ReplayIntegration replayIntegration3 = this.f48454b;
                if (((C7074m) replayIntegration3.f48342o.get()).f48443d instanceof C7062m) {
                    if (c7377p.m31256e(EnumC7261p.All) || c7377p.m31256e(EnumC7261p.Replay)) {
                        replayIntegration3.m30910j0();
                        return;
                    } else {
                        ReplayIntegration.m30905M(replayIntegration3);
                        return;
                    }
                }
                return;
        }
    }
}
