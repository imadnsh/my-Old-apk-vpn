package p000;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.C6362u;
import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.android.replay.C7070i;
import io.sentry.android.replay.C7115y;
import io.sentry.android.replay.capture.AbstractC7052c;
import io.sentry.android.replay.capture.AbstractC7059j;
import io.sentry.android.replay.capture.C7057h;
import io.sentry.android.replay.capture.C7062m;
import java.util.Date;

/* renamed from: H7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0471H7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f5468a = 0;

    /* renamed from: b */
    public final /* synthetic */ long f5469b;

    /* renamed from: c */
    public final /* synthetic */ Object f5470c;

    /* renamed from: d */
    public final /* synthetic */ Object f5471d;

    /* renamed from: e */
    public final /* synthetic */ Object f5472e;

    public /* synthetic */ RunnableC0471H7(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j, C6362u c6362u, String str) {
        this.f5470c = sDKMetricType;
        this.f5469b = j;
        this.f5471d = c6362u;
        this.f5472e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5468a) {
            case 0:
                AnalyticsClient.m27569b((Sdk.SDKMetric.SDKMetricType) this.f5470c, this.f5469b, (C6362u) this.f5471d, (String) this.f5472e);
                break;
            default:
                C7062m c7062m = (C7062m) this.f5470c;
                C6406d3 c6406d3 = (C6406d3) this.f5471d;
                C7115y c7115y = (C7115y) this.f5472e;
                C7070i c7070i = c7062m.f48375h;
                C6864U2 c6864u2 = c7062m.f48399v;
                long j = this.f5469b;
                if (c7070i != null) {
                    c6406d3.invoke(c7070i, Long.valueOf(j));
                }
                Date date = (Date) c7062m.f48377j.getValue(c7062m, AbstractC7052c.f48367u[1]);
                if (date != null) {
                    if (!c7062m.f48374g.get()) {
                        if (c7115y != null) {
                            if (j - date.getTime() >= c6864u2.getSessionReplay().f47605k) {
                                AbstractC7059j m30914g = AbstractC7052c.m30914g(c7062m, c6864u2.getSessionReplay().f47605k, date, c7062m.m30917h(), c7062m.m30918i(), c7115y.f48568b, c7115y.f48567a, c7115y.f48571e, c7115y.f48572f);
                                if (m30914g instanceof C7057h) {
                                    C7057h c7057h = (C7057h) m30914g;
                                    C7057h.m30929a(c7057h, c7062m.f48400w);
                                    c7062m.m30920k(c7062m.m30918i() + 1);
                                    c7062m.m30922m(c7057h.f48394a.f47573u);
                                }
                            }
                            if (j - c7062m.f48378k.get() >= c6864u2.getSessionReplay().f47606l) {
                                c6864u2.getReplayController().stop();
                                c6864u2.getLogger().mo30505i(EnumC7361t2.INFO, "Session replay deadline exceeded (1h), stopping recording", new Object[0]);
                                break;
                            }
                        } else {
                            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Recorder config is not set, not capturing a segment", new Object[0]);
                            break;
                        }
                    } else {
                        c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Not capturing segment, because the app is terminating, will be captured on next launch", new Object[0]);
                        break;
                    }
                } else {
                    c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Segment timestamp is not set, not recording frame", new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC0471H7(C7062m c7062m, C6406d3 c6406d3, long j, C7115y c7115y) {
        this.f5470c = c7062m;
        this.f5471d = c6406d3;
        this.f5469b = j;
        this.f5472e = c7115y;
    }
}
