package io.sentry.android.replay;

import io.sentry.C6832M1;
import io.sentry.EnumC6853S;
import io.sentry.EnumC7261p;
import io.sentry.android.replay.capture.C7062m;
import io.sentry.transport.C7377p;

/* renamed from: io.sentry.android.replay.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC7079r implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48458a;

    /* renamed from: b */
    public final /* synthetic */ ReplayIntegration f48459b;

    public /* synthetic */ RunnableC7079r(ReplayIntegration replayIntegration, int i) {
        this.f48458a = i;
        this.f48459b = replayIntegration;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6832M1 c6832m1;
        C6832M1 c6832m12;
        C7377p mo30556f;
        C7377p mo30556f2;
        int i = this.f48458a;
        ReplayIntegration replayIntegration = this.f48459b;
        switch (i) {
            case 0:
                int i2 = ReplayIntegration.f48327p;
                replayIntegration.m30910j0();
                break;
            case 1:
                int i3 = ReplayIntegration.f48327p;
                replayIntegration.m30913m0(false);
                break;
            case 2:
                if (((C7074m) replayIntegration.f48342o.get()).f48443d instanceof C7062m) {
                    if (replayIntegration.f48330c == EnumC6853S.DISCONNECTED || (((c6832m1 = replayIntegration.f48332e) != null && (mo30556f2 = c6832m1.mo30556f()) != null && mo30556f2.m31256e(EnumC7261p.All)) || ((c6832m12 = replayIntegration.f48332e) != null && (mo30556f = c6832m12.mo30556f()) != null && mo30556f.m31256e(EnumC7261p.Replay)))) {
                        replayIntegration.m30910j0();
                        break;
                    }
                }
                break;
            default:
                int i4 = ReplayIntegration.f48327p;
                replayIntegration.m30913m0(true);
                break;
        }
    }
}
