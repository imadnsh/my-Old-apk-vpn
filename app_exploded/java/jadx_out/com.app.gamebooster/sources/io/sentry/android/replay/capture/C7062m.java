package io.sentry.android.replay.capture;

import io.sentry.C6787B0;
import io.sentry.C6864U2;
import io.sentry.EnumC6868V2;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7182h0;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.replay.C7070i;
import io.sentry.android.replay.C7115y;
import io.sentry.android.replay.util.RunnableC7098f;
import io.sentry.protocol.C7307w;
import io.sentry.transport.InterfaceC7367f;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C10502cl2;
import p000.C6406d3;
import p000.C6471e3;
import p000.RunnableC0471H7;
import p000.Uz2;

/* renamed from: io.sentry.android.replay.capture.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7062m extends AbstractC7052c {

    /* renamed from: v */
    public final C6864U2 f48399v;

    /* renamed from: w */
    public final InterfaceC7182h0 f48400w;

    /* renamed from: x */
    public final InterfaceC7367f f48401x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7062m(C6864U2 c6864u2, InterfaceC7182h0 interfaceC7182h0, InterfaceC7367f interfaceC7367f, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2) {
        super(c6864u2, interfaceC7182h0, interfaceC7367f, scheduledExecutorService, scheduledExecutorService2);
        AbstractC10379bz0.m10865q(c6864u2, "options");
        AbstractC10379bz0.m10865q(interfaceC7367f, "dateProvider");
        AbstractC10379bz0.m10865q(scheduledExecutorService, "executor");
        AbstractC10379bz0.m10865q(scheduledExecutorService2, "persistingExecutor");
        this.f48399v = c6864u2;
        this.f48400w = interfaceC7182h0;
        this.f48401x = interfaceC7367f;
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: a */
    public final void mo30923a(C7115y c7115y) {
        m30930n("onConfigurationChanged", new C7061l(this, 0));
        m30921l(c7115y);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: b */
    public final void mo30924b(C6406d3 c6406d3) {
        this.f48371d.submit(new RunnableC7098f(new RunnableC0471H7(this, c6406d3, this.f48401x.mo30437a(), m30919j()), "SessionCaptureStrategy.add_frame"));
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: c */
    public final void mo30925c(Function1 function1, boolean z) {
        AbstractC10379bz0.m10865q(function1, "onSegmentSent");
        C6864U2 c6864u2 = this.f48399v;
        if (c6864u2.getSessionReplay().f47609o) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Replay is already running in 'session' mode, not capturing for event", new Object[0]);
        }
        this.f48374g.set(z);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: e */
    public final InterfaceC7060k mo30926e() {
        return this;
    }

    @Override // io.sentry.android.replay.capture.AbstractC7052c, io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: f */
    public final void mo30916f(int i, C7307w c7307w, EnumC6868V2 enumC6868V2) {
        AbstractC10379bz0.m10865q(c7307w, "replayId");
        super.mo30916f(i, c7307w, enumC6868V2);
        InterfaceC7182h0 interfaceC7182h0 = this.f48400w;
        if (interfaceC7182h0 != null) {
            interfaceC7182h0.mo30566q(null, new C10502cl2(this, 26));
        }
    }

    /* renamed from: n */
    public final void m30930n(String str, Function1 function1) {
        C7115y m30919j = m30919j();
        if (m30919j == null) {
            this.f48399v.getLogger().mo30505i(EnumC7361t2.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        long mo30437a = this.f48401x.mo30437a();
        C7307w m30917h = m30917h();
        this.f48371d.submit(new RunnableC7098f(new Uz2(this, mo30437a, m30917h, m30919j, function1), "SessionCaptureStrategy.".concat(str)));
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    public final void pause() {
        m30930n("pause", new C7061l(this, 1));
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    public final void stop() {
        C7070i c7070i = this.f48375h;
        m30930n("stop", new C6471e3(27, this, c7070i != null ? c7070i.m30936g() : null));
        InterfaceC7182h0 interfaceC7182h0 = this.f48400w;
        if (interfaceC7182h0 != null) {
            interfaceC7182h0.mo30566q(null, new C6787B0(17));
        }
        this.f48371d.submit(new RunnableC7098f(new RunnableC7022t(this, 13), "CaptureStrategy.stop"));
    }
}
