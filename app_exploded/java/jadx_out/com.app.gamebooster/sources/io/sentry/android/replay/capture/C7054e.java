package io.sentry.android.replay.capture;

import android.view.MotionEvent;
import io.sentry.C6832M1;
import io.sentry.C6864U2;
import io.sentry.EnumC6868V2;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7182h0;
import io.sentry.android.core.RunnableC6909J0;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.C7070i;
import io.sentry.android.replay.C7071j;
import io.sentry.android.replay.C7115y;
import io.sentry.android.replay.util.RunnableC7098f;
import io.sentry.android.replay.util.ScheduledExecutorServiceC7097e;
import io.sentry.clientreport.EnumC7149d;
import io.sentry.rrweb.AbstractC7341b;
import io.sentry.transport.C7365d;
import io.sentry.transport.C7377p;
import io.sentry.transport.InterfaceC7367f;
import io.sentry.util.C7385a;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C6406d3;
import p000.C6471e3;
import p000.IK1;
import p000.M41;
import p000.RunnableC10508cn2;

/* renamed from: io.sentry.android.replay.capture.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7054e extends AbstractC7052c {

    /* renamed from: v */
    public final C6864U2 f48390v;

    /* renamed from: w */
    public final InterfaceC7182h0 f48391w;

    /* renamed from: x */
    public final InterfaceC7367f f48392x;

    /* renamed from: y */
    public final ArrayList f48393y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7054e(SentryAndroidOptions sentryAndroidOptions, C6832M1 c6832m1, C7365d c7365d, ScheduledExecutorServiceC7097e scheduledExecutorServiceC7097e, ScheduledExecutorServiceC7097e scheduledExecutorServiceC7097e2) {
        super(sentryAndroidOptions, c6832m1, c7365d, scheduledExecutorServiceC7097e, scheduledExecutorServiceC7097e2);
        AbstractC10379bz0.m10865q(sentryAndroidOptions, "options");
        AbstractC10379bz0.m10865q(c7365d, "dateProvider");
        AbstractC10379bz0.m10865q(scheduledExecutorServiceC7097e, "executor");
        AbstractC10379bz0.m10865q(scheduledExecutorServiceC7097e2, "persistingExecutor");
        this.f48390v = sentryAndroidOptions;
        this.f48391w = c6832m1;
        this.f48392x = c7365d;
        this.f48393y = new ArrayList();
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: a */
    public final void mo30923a(C7115y c7115y) {
        m30927n("configuration_changed", new C7053d(this, 0));
        m30921l(c7115y);
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: b */
    public final void mo30924b(C6406d3 c6406d3) {
        this.f48371d.submit(new RunnableC7098f(new RunnableC10508cn2(this, c6406d3, this.f48392x.mo30437a(), 4), "BufferCaptureStrategy.add_frame"));
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: c */
    public final void mo30925c(Function1 function1, boolean z) {
        C7377p mo30556f;
        AbstractC10379bz0.m10865q(function1, "onSegmentSent");
        C6864U2 c6864u2 = this.f48390v;
        if (z) {
            this.f48374g.set(true);
            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
            return;
        }
        InterfaceC7182h0 interfaceC7182h0 = this.f48391w;
        if (interfaceC7182h0 == null || (mo30556f = interfaceC7182h0.mo30556f()) == null || !(mo30556f.m31256e(EnumC7261p.All) || mo30556f.m31256e(EnumC7261p.Replay))) {
            m30927n("capture_replay", new C6471e3(25, this, function1));
        } else {
            c6864u2.getLogger().mo30505i(EnumC7361t2.INFO, "Replay is rate-limited, not capturing for event", new Object[0]);
            c6864u2.getClientReportRecorder().mo31010a(EnumC7149d.RATELIMIT_BACKOFF, EnumC7261p.Replay);
        }
    }

    @Override // io.sentry.android.replay.capture.AbstractC7052c, io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: d */
    public final void mo30915d(MotionEvent motionEvent) {
        super.mo30915d(motionEvent);
        long mo30437a = this.f48392x.mo30437a() - this.f48390v.getSessionReplay().f47604j;
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f48384q;
        AbstractC10379bz0.m10865q(concurrentLinkedDeque, "events");
        Iterator it = concurrentLinkedDeque.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            if (((AbstractC7341b) it.next()).f49275b < mo30437a) {
                it.remove();
            }
        }
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: e */
    public final InterfaceC7060k mo30926e() {
        C7377p mo30556f;
        boolean z = this.f48374g.get();
        C6864U2 c6864u2 = this.f48390v;
        if (z) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        InterfaceC7182h0 interfaceC7182h0 = this.f48391w;
        if (interfaceC7182h0 != null && (mo30556f = interfaceC7182h0.mo30556f()) != null && (mo30556f.m31256e(EnumC7261p.All) || mo30556f.m31256e(EnumC7261p.Replay))) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Not converting to session mode, because replay is rate-limited", new Object[0]);
            return this;
        }
        C7062m c7062m = new C7062m(this.f48390v, this.f48391w, this.f48392x, this.f48371d, this.f48372e);
        c7062m.m30921l(m30919j());
        c7062m.mo30916f(m30918i(), m30917h(), EnumC6868V2.BUFFER);
        return c7062m;
    }

    /* renamed from: n */
    public final void m30927n(String str, Function1 function1) {
        Date date;
        C7115y m30919j = m30919j();
        C6864U2 c6864u2 = this.f48390v;
        if (m30919j == null) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        long j = c6864u2.getSessionReplay().f47604j;
        long mo30437a = this.f48392x.mo30437a();
        C7070i c7070i = this.f48375h;
        if (c7070i != null) {
            C7385a c7385a = c7070i.f48429e;
            c7385a.m31259c();
            try {
                C7071j c7071j = (C7071j) AbstractC8207tz.m34797S0(c7070i.f48432h);
                Long valueOf = c7071j != null ? Long.valueOf(c7071j.f48436b) : null;
                IK1.m3472U(c7385a, null);
                if (valueOf != null) {
                    date = new Date(valueOf.longValue());
                    this.f48371d.submit(new RunnableC7098f(new M41(this, mo30437a - date.getTime(), date, m30917h(), m30919j, function1), "BufferCaptureStrategy.".concat(str)));
                }
            } finally {
            }
        }
        date = new Date(mo30437a - j);
        this.f48371d.submit(new RunnableC7098f(new M41(this, mo30437a - date.getTime(), date, m30917h(), m30919j, function1), "BufferCaptureStrategy.".concat(str)));
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    public final void pause() {
        m30927n("pause", new C7053d(this, 1));
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    public final void stop() {
        C7070i c7070i = this.f48375h;
        RunnableC7098f runnableC7098f = new RunnableC7098f(new RunnableC6909J0(8, c7070i != null ? c7070i.m30936g() : null, this), "BufferCaptureStrategy.stop");
        ScheduledExecutorService scheduledExecutorService = this.f48371d;
        scheduledExecutorService.submit(runnableC7098f);
        scheduledExecutorService.submit(new RunnableC7098f(new RunnableC7022t(this, 13), "CaptureStrategy.stop"));
    }
}
