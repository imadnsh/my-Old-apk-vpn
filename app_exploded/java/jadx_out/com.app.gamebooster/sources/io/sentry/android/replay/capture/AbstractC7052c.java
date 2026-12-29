package io.sentry.android.replay.capture;

import io.sentry.C6864U2;
import io.sentry.EnumC6868V2;
import io.sentry.InterfaceC7182h0;
import io.sentry.android.replay.C7070i;
import io.sentry.android.replay.C7115y;
import io.sentry.protocol.C7307w;
import io.sentry.transport.InterfaceC7367f;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C1637Yi;
import p000.InterfaceC12711qF0;
import p000.L31;

/* renamed from: io.sentry.android.replay.capture.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC7052c implements InterfaceC7060k {

    /* renamed from: u */
    public static final /* synthetic */ InterfaceC12711qF0[] f48367u = {new L31(AbstractC7052c.class, "recorderConfig", "getRecorderConfig$sentry_android_replay_release()Lio/sentry/android/replay/ScreenshotRecorderConfig;", 0), new L31(AbstractC7052c.class, "segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;", 0), new L31(AbstractC7052c.class, "screenAtStart", "getScreenAtStart()Ljava/lang/String;", 0), new L31(AbstractC7052c.class, "currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;", 0), new L31(AbstractC7052c.class, "currentSegment", "getCurrentSegment()I", 0), new L31(AbstractC7052c.class, "replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;", 0), new L31(AbstractC7052c.class, "isFlushed", "isFlushed()Z", 0)};

    /* renamed from: a */
    public final C6864U2 f48368a;

    /* renamed from: b */
    public final InterfaceC7182h0 f48369b;

    /* renamed from: c */
    public final InterfaceC7367f f48370c;

    /* renamed from: d */
    public final ScheduledExecutorService f48371d;

    /* renamed from: e */
    public final ScheduledExecutorService f48372e;

    /* renamed from: f */
    public final C1637Yi f48373f;

    /* renamed from: g */
    public final AtomicBoolean f48374g;

    /* renamed from: h */
    public C7070i f48375h;

    /* renamed from: i */
    public final C7051b f48376i;

    /* renamed from: j */
    public final C7051b f48377j;

    /* renamed from: k */
    public final AtomicLong f48378k;

    /* renamed from: l */
    public final C7051b f48379l;

    /* renamed from: m */
    public final C7051b f48380m;

    /* renamed from: n */
    public final C7051b f48381n;

    /* renamed from: o */
    public final C7051b f48382o;

    /* renamed from: p */
    public final C7051b f48383p;

    /* renamed from: q */
    public final ConcurrentLinkedDeque f48384q;

    /* renamed from: r */
    public final Object f48385r;

    /* renamed from: s */
    public final LinkedHashSet f48386s;

    /* renamed from: t */
    public final LinkedHashSet f48387t;

    public AbstractC7052c(C6864U2 c6864u2, InterfaceC7182h0 interfaceC7182h0, InterfaceC7367f interfaceC7367f, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2) {
        AbstractC10379bz0.m10865q(c6864u2, "options");
        AbstractC10379bz0.m10865q(interfaceC7367f, "dateProvider");
        AbstractC10379bz0.m10865q(scheduledExecutorService, "replayExecutor");
        AbstractC10379bz0.m10865q(scheduledExecutorService2, "persistingExecutor");
        this.f48368a = c6864u2;
        this.f48369b = interfaceC7182h0;
        this.f48370c = interfaceC7367f;
        this.f48371d = scheduledExecutorService;
        this.f48372e = scheduledExecutorService2;
        this.f48373f = new C1637Yi(interfaceC7367f);
        this.f48374g = new AtomicBoolean(false);
        this.f48376i = new C7051b(this, this, 4);
        this.f48377j = new C7051b(this, this, 5);
        this.f48378k = new AtomicLong();
        this.f48379l = new C7051b(this, this, 6);
        this.f48380m = new C7051b(C7307w.f49159b, this, this);
        this.f48381n = new C7051b(this, this, 1);
        this.f48382o = new C7051b(this, this, 2);
        this.f48383p = new C7051b(this, this, 3);
        this.f48384q = new ConcurrentLinkedDeque();
        this.f48385r = new Object();
        this.f48386s = new LinkedHashSet();
        this.f48387t = new LinkedHashSet();
    }

    /* renamed from: g */
    public static AbstractC7059j m30914g(AbstractC7052c abstractC7052c, long j, Date date, C7307w c7307w, int i, int i2, int i3, int i4, int i5) {
        List m34825u1;
        List m34825u12;
        C7051b c7051b = abstractC7052c.f48382o;
        InterfaceC12711qF0[] interfaceC12711qF0Arr = f48367u;
        EnumC6868V2 enumC6868V2 = (EnumC6868V2) c7051b.getValue(abstractC7052c, interfaceC12711qF0Arr[5]);
        C7070i c7070i = abstractC7052c.f48375h;
        String str = (String) abstractC7052c.f48379l.getValue(abstractC7052c, interfaceC12711qF0Arr[2]);
        ConcurrentLinkedDeque concurrentLinkedDeque = abstractC7052c.f48384q;
        AbstractC10379bz0.m10865q(c7307w, "replayId");
        AbstractC10379bz0.m10865q(enumC6868V2, "replayType");
        AbstractC10379bz0.m10865q(concurrentLinkedDeque, "events");
        synchronized (abstractC7052c.f48385r) {
            m34825u1 = AbstractC8207tz.m34825u1(abstractC7052c.f48386s);
            m34825u12 = AbstractC8207tz.m34825u1(abstractC7052c.f48387t);
            abstractC7052c.f48386s.clear();
            abstractC7052c.f48387t.clear();
        }
        return C7056g.m30928a(abstractC7052c.f48369b, abstractC7052c.f48368a, j, date, c7307w, i, i2, i3, enumC6868V2, c7070i, i4, i5, str, null, concurrentLinkedDeque, m34825u1, m34825u12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r7 != 6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        if ((r14 + 50) > r12) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo30915d(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.capture.AbstractC7052c.mo30915d(android.view.MotionEvent):void");
    }

    @Override // io.sentry.android.replay.capture.InterfaceC7060k
    /* renamed from: f */
    public void mo30916f(int i, C7307w c7307w, EnumC6868V2 enumC6868V2) {
        AbstractC10379bz0.m10865q(c7307w, "replayId");
        this.f48375h = new C7070i(this.f48368a, c7307w);
        InterfaceC12711qF0[] interfaceC12711qF0Arr = f48367u;
        this.f48380m.setValue(this, interfaceC12711qF0Arr[3], c7307w);
        m30920k(i);
        if (enumC6868V2 == null) {
            enumC6868V2 = this instanceof C7062m ? EnumC6868V2.SESSION : EnumC6868V2.BUFFER;
        }
        AbstractC10379bz0.m10865q(enumC6868V2, "<set-?>");
        this.f48382o.setValue(this, interfaceC12711qF0Arr[5], enumC6868V2);
        m30922m(new Date());
        this.f48378k.set(this.f48370c.mo30437a());
    }

    /* renamed from: h */
    public final C7307w m30917h() {
        return (C7307w) this.f48380m.getValue(this, f48367u[3]);
    }

    /* renamed from: i */
    public final int m30918i() {
        return ((Number) this.f48381n.getValue(this, f48367u[4])).intValue();
    }

    /* renamed from: j */
    public final C7115y m30919j() {
        return (C7115y) this.f48376i.getValue(this, f48367u[0]);
    }

    /* renamed from: k */
    public final void m30920k(int i) {
        this.f48381n.setValue(this, f48367u[4], Integer.valueOf(i));
    }

    /* renamed from: l */
    public final void m30921l(C7115y c7115y) {
        this.f48376i.setValue(this, f48367u[0], c7115y);
    }

    /* renamed from: m */
    public final void m30922m(Date date) {
        this.f48377j.setValue(this, f48367u[1], date);
    }
}
