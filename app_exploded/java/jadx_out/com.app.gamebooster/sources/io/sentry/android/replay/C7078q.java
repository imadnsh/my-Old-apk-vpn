package io.sentry.android.replay;

import io.sentry.ThreadFactoryC6834N;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.util.ScheduledExecutorServiceC7097e;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: io.sentry.android.replay.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7078q extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f48456i;

    /* renamed from: j */
    public final /* synthetic */ ReplayIntegration f48457j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7078q(ReplayIntegration replayIntegration, int i) {
        super(0);
        this.f48456i = i;
        this.f48457j = replayIntegration;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f48456i) {
            case 0:
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC6834N(3));
                AbstractC10379bz0.m10862n(newSingleThreadScheduledExecutor);
                SentryAndroidOptions sentryAndroidOptions = this.f48457j.f48331d;
                if (sentryAndroidOptions != null) {
                    return new ScheduledExecutorServiceC7097e(newSingleThreadScheduledExecutor, sentryAndroidOptions);
                }
                AbstractC10379bz0.m10851d0("options");
                throw null;
            default:
                ScheduledExecutorService newSingleThreadScheduledExecutor2 = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC6834N(2));
                AbstractC10379bz0.m10862n(newSingleThreadScheduledExecutor2);
                SentryAndroidOptions sentryAndroidOptions2 = this.f48457j.f48331d;
                if (sentryAndroidOptions2 != null) {
                    return new ScheduledExecutorServiceC7097e(newSingleThreadScheduledExecutor2, sentryAndroidOptions2);
                }
                AbstractC10379bz0.m10851d0("options");
                throw null;
        }
    }
}
