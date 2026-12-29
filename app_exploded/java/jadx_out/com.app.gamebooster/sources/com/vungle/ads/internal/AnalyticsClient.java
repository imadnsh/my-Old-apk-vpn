package com.vungle.ads.internal;

import android.os.Build;
import androidx.media3.common.C1848C;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.analytics.events.CrashEvent;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.network.AbstractC6163h0;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6339a;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6345d;
import com.vungle.ads.internal.util.C6362u;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.RunnableC0399G6;
import p000.RunnableC0400G7;
import p000.RunnableC0471H7;
import p000.RunnableC0537I7;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, m32050d2 = {"Lcom/vungle/ads/internal/AnalyticsClient;", "", "<init>", "()V", "LTi2;", CrashEvent.f40716e, "com/vungle/ads/internal/y", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AnalyticsClient {

    /* renamed from: e */
    public static VungleApiClient f41596e;

    /* renamed from: f */
    public static C5940j f41597f;

    /* renamed from: g */
    public static boolean f41598g;
    public static final AnalyticsClient INSTANCE = new AnalyticsClient();

    /* renamed from: a */
    public static final LinkedBlockingQueue f41592a = new LinkedBlockingQueue();

    /* renamed from: b */
    public static final LinkedBlockingQueue f41593b = new LinkedBlockingQueue();

    /* renamed from: c */
    public static final LinkedBlockingQueue f41594c = new LinkedBlockingQueue();

    /* renamed from: d */
    public static final LinkedBlockingQueue f41595d = new LinkedBlockingQueue();

    /* renamed from: h */
    public static int f41599h = 2;

    /* renamed from: i */
    public static boolean f41600i = true;

    /* renamed from: j */
    public static final AtomicBoolean f41601j = new AtomicBoolean(false);

    private AnalyticsClient() {
    }

    /* renamed from: a */
    public static void m27566a(AnalyticsClient analyticsClient, C6256s1 c6256s1, C6362u c6362u) {
        analyticsClient.m27573a(c6256s1, c6362u, c6256s1.f41827b);
    }

    /* renamed from: b */
    public static final void m27568b(Sdk.SDKError.Reason reason, String str, C6362u c6362u) {
        AbstractC10379bz0.m10865q(reason, "$reason");
        AbstractC10379bz0.m10865q(str, "$message");
        AnalyticsClient analyticsClient = INSTANCE;
        synchronized (analyticsClient) {
            if (f41599h != 1) {
                try {
                    Sdk.SDKError.Builder m27559a = m27559a(reason, str, c6362u);
                    LinkedBlockingQueue linkedBlockingQueue = f41592a;
                    linkedBlockingQueue.put(m27559a);
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28586a("AnalyticsClient", new C5852b0(reason, str, m27559a));
                    if (linkedBlockingQueue.size() >= 20) {
                        analyticsClient.report();
                    }
                } catch (Exception e) {
                    boolean z2 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28585a("AnalyticsClient", "Cannot logError", e);
                }
            }
        }
    }

    private final synchronized void report() {
        VungleApiClient vungleApiClient;
        VungleApiClient vungleApiClient2;
        try {
            if (f41599h != 1) {
                LinkedBlockingQueue linkedBlockingQueue = f41592a;
                if (linkedBlockingQueue.size() > 0) {
                    boolean z = AbstractC6364w.f42790a;
                    StringBuilder m17298a = AbstractC3251l.m17298a("Sending ");
                    m17298a.append(linkedBlockingQueue.size());
                    m17298a.append(" errors");
                    AbstractC6363v.m28583a("AnalyticsClient", m17298a.toString());
                    LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
                    linkedBlockingQueue.drainTo(linkedBlockingQueue2);
                    if (!linkedBlockingQueue2.isEmpty() && (vungleApiClient2 = f41596e) != null) {
                        vungleApiClient2.m28090a(linkedBlockingQueue2, new C6384z(linkedBlockingQueue2));
                    }
                }
            }
            if (f41598g) {
                LinkedBlockingQueue linkedBlockingQueue3 = f41593b;
                if (linkedBlockingQueue3.size() > 0) {
                    boolean z2 = AbstractC6364w.f42790a;
                    StringBuilder m17298a2 = AbstractC3251l.m17298a("Sending ");
                    m17298a2.append(linkedBlockingQueue3.size());
                    m17298a2.append(" metrics");
                    AbstractC6363v.m28583a("AnalyticsClient", m17298a2.toString());
                    LinkedBlockingQueue linkedBlockingQueue4 = new LinkedBlockingQueue();
                    linkedBlockingQueue3.drainTo(linkedBlockingQueue4);
                    if (!linkedBlockingQueue4.isEmpty() && (vungleApiClient = f41596e) != null) {
                        vungleApiClient.m28089a(linkedBlockingQueue4, new C5847a0(linkedBlockingQueue4));
                    }
                }
            }
        } finally {
        }
    }

    /* renamed from: c */
    public final synchronized void m27574c(Sdk.SDKError.Reason reason, String str, C6362u c6362u) {
        C5940j c5940j;
        AbstractC10379bz0.m10865q(reason, "reason");
        AbstractC10379bz0.m10865q(str, "message");
        try {
            c5940j = f41597f;
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("AnalyticsClient", "Cannot logError " + reason + ", " + str + ", " + c6362u, e);
        }
        if (c5940j != null) {
            c5940j.execute(new RunnableC0400G7(reason, str, c6362u, 0));
        } else {
            f41594c.put(m27559a(reason, str, c6362u));
        }
    }

    /* renamed from: a */
    public final synchronized void m27572a(VungleApiClient vungleApiClient, C5940j c5940j, int i, boolean z) {
        try {
            AbstractC10379bz0.m10865q(vungleApiClient, "vungleApiClient");
            AbstractC10379bz0.m10865q(c5940j, "executor");
            f41599h = AbstractC6368v.m28593a(i);
            f41598g = z;
            if (i == AbstractC6372w.m28594a(3)) {
                boolean z2 = AbstractC6364w.f42790a;
                AbstractC6364w.f42790a = true;
            } else if (i == AbstractC6372w.m28594a(2)) {
                boolean z3 = AbstractC6364w.f42790a;
                AbstractC6364w.f42790a = false;
            } else if (i == AbstractC6372w.m28594a(1)) {
                boolean z4 = AbstractC6364w.f42790a;
                AbstractC6364w.f42790a = false;
            }
            f41596e = vungleApiClient;
            if (f41601j.getAndSet(true)) {
                boolean z5 = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("AnalyticsClient", "AnalyticsClient already initialized");
                return;
            }
            f41597f = c5940j;
            try {
                LinkedBlockingQueue linkedBlockingQueue = f41594c;
                if (!linkedBlockingQueue.isEmpty()) {
                    linkedBlockingQueue.drainTo(f41592a);
                }
            } catch (Exception e) {
                boolean z6 = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("AnalyticsClient", "Failed to add pendingErrors to errors queue.", e);
            }
            try {
                LinkedBlockingQueue linkedBlockingQueue2 = f41595d;
                if (!linkedBlockingQueue2.isEmpty()) {
                    linkedBlockingQueue2.drainTo(f41593b);
                }
            } catch (Exception e2) {
                boolean z7 = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("AnalyticsClient", "Failed to add pendingMetrics to metrics queue.", e2);
            }
            if (f41600i) {
                Executors.newSingleThreadScheduledExecutor().scheduleWithFixedDelay(new RunnableC0537I7(c5940j, 0), C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS, C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public final synchronized void m27575c(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j, C6362u c6362u, String str) {
        Sdk.SDKMetric.SDKMetricType sDKMetricType2;
        long j2;
        C6362u c6362u2;
        String str2;
        C5940j c5940j;
        AbstractC10379bz0.m10865q(sDKMetricType, "metricType");
        try {
            c5940j = f41597f;
        } catch (Exception e) {
            e = e;
            sDKMetricType2 = sDKMetricType;
            j2 = j;
            c6362u2 = c6362u;
            str2 = str;
        }
        if (c5940j == null) {
            f41595d.put(m27560a(sDKMetricType, j, c6362u, str));
            return;
        }
        sDKMetricType2 = sDKMetricType;
        j2 = j;
        c6362u2 = c6362u;
        str2 = str;
        try {
            c5940j.execute(new RunnableC0471H7(sDKMetricType2, j2, c6362u2, str2));
        } catch (Exception e2) {
            e = e2;
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("AnalyticsClient", "Cannot logMetric " + sDKMetricType2 + ", " + j2 + ", " + c6362u2 + ", " + str2, e);
        }
    }

    /* renamed from: b */
    public static final void m27569b(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j, C6362u c6362u, String str) {
        AbstractC10379bz0.m10865q(sDKMetricType, "$metricType");
        AnalyticsClient analyticsClient = INSTANCE;
        synchronized (analyticsClient) {
            if (f41598g) {
                try {
                    Sdk.SDKMetric.Builder m27560a = m27560a(sDKMetricType, j, c6362u, str);
                    LinkedBlockingQueue linkedBlockingQueue = f41593b;
                    linkedBlockingQueue.put(m27560a);
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28586a("AnalyticsClient", new C5863c0(sDKMetricType, j, c6362u, m27560a));
                    if (linkedBlockingQueue.size() >= 20) {
                        analyticsClient.report();
                    }
                } catch (Exception e) {
                    boolean z2 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28585a("AnalyticsClient", "Cannot logMetrics", e);
                }
            }
        }
    }

    /* renamed from: a */
    public static final void m27567a(C5940j c5940j) {
        AbstractC10379bz0.m10865q(c5940j, "$executor");
        c5940j.execute(new RunnableC0399G6(1));
    }

    /* renamed from: a */
    public static final void m27562a() {
        INSTANCE.report();
    }

    /* renamed from: a */
    public static String m27561a(C6362u c6362u) {
        Long m28559a;
        String m28570e;
        Long m28559a2;
        String str = null;
        String str2 = ((c6362u == null || (m28559a2 = c6362u.m28559a()) == null || m28559a2.longValue() != 3) && (c6362u == null || (m28559a = c6362u.m28559a()) == null || m28559a.longValue() != 4)) ? null : "csb";
        if (str2 == null) {
            if (c6362u == null || (str2 = c6362u.m28579j()) == null || AbstractC13814x12.m35599K0(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                if (c6362u == null || (str2 = c6362u.m28580k()) == null || AbstractC13814x12.m35599K0(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    if (c6362u != null && (m28570e = c6362u.m28570e()) != null && !AbstractC13814x12.m35599K0(m28570e)) {
                        str = m28570e;
                    }
                    return str == null ? AbstractC6163h0.m28123d() : str;
                }
            }
        }
        return str2;
    }

    /* renamed from: a */
    public static Sdk.SDKError.Builder m27559a(Sdk.SDKError.Reason reason, String str, C6362u c6362u) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Long m28559a;
        Boolean m28563b;
        Boolean m28572f;
        String m28570e;
        EnumC5949h m28568d;
        Sdk.SDKError.Builder newBuilder = Sdk.SDKError.newBuilder();
        String str9 = Build.MANUFACTURER;
        Sdk.SDKError.Builder at = newBuilder.setOs("Amazon".equals(str9) ? "amazon" : "android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT)).setMake(str9).setModel(Build.MODEL).setReason(reason).setMessage(str).setAt(System.currentTimeMillis());
        String str10 = "";
        if (c6362u == null || (str2 = c6362u.m28581l()) == null) {
            str2 = "";
        }
        Sdk.SDKError.Builder placementReferenceId = at.setPlacementReferenceId(str2);
        if (c6362u == null || (str3 = c6362u.m28574g()) == null) {
            str3 = "";
        }
        Sdk.SDKError.Builder creativeId = placementReferenceId.setCreativeId(str3);
        if (c6362u == null || (str4 = c6362u.m28576h()) == null) {
            str4 = "";
        }
        Sdk.SDKError.Builder eventId = creativeId.setEventId(str4);
        if (c6362u == null || (str5 = c6362u.m28566c()) == null) {
            str5 = "";
        }
        Sdk.SDKError.Builder adSource = eventId.setAdSource(str5);
        if (c6362u == null || (str6 = c6362u.m28582m()) == null) {
            str6 = "";
        }
        Sdk.SDKError.Builder mediationName = adSource.setVmVersion(str6).setMediationName(m27561a(c6362u));
        C6345d c6345d = C6345d.f42751f;
        Sdk.SDKError.Builder appState = mediationName.setAppState(AbstractC6339a.m28497a() ? 0L : 2L);
        if (c6362u == null || (m28568d = c6362u.m28568d()) == null || (str7 = m28568d.toString()) == null) {
            str7 = "";
        }
        Sdk.SDKError.Builder adState = appState.setAdState(str7);
        if (c6362u == null || (str8 = c6362u.m28578i()) == null) {
            str8 = "";
        }
        Sdk.SDKError.Builder experiments = adState.setExperiments(str8);
        if (c6362u != null && (m28570e = c6362u.m28570e()) != null) {
            str10 = m28570e;
        }
        Sdk.SDKError.Builder adapterAdFormat = experiments.setAdapterAdFormat(str10);
        if (c6362u != null && (m28572f = c6362u.m28572f()) != null) {
            adapterAdFormat.setIsAdoEnabled(m28572f.booleanValue());
        }
        if (c6362u != null && (m28563b = c6362u.m28563b()) != null) {
            adapterAdFormat.setIsAdPodding(m28563b.booleanValue());
        }
        if (c6362u != null && (m28559a = c6362u.m28559a()) != null) {
            adapterAdFormat.setAdLoadType(m28559a.longValue());
        }
        AbstractC10379bz0.m10864p(adapterAdFormat, "newBuilder()\n           …dType(it) }\n            }");
        return adapterAdFormat;
    }

    /* renamed from: a */
    public static /* synthetic */ void m27565a(AnalyticsClient analyticsClient, Sdk.SDKMetric.SDKMetricType sDKMetricType, long j, C6362u c6362u, String str, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        analyticsClient.m27575c(sDKMetricType, j, (i & 4) != 0 ? null : c6362u, (i & 8) != 0 ? null : str);
    }

    /* renamed from: a */
    public static Sdk.SDKMetric.Builder m27560a(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j, C6362u c6362u, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Long m28559a;
        Boolean m28563b;
        Boolean m28572f;
        String m28570e;
        EnumC5949h m28568d;
        Sdk.SDKMetric.Builder value = Sdk.SDKMetric.newBuilder().setType(sDKMetricType).setValue(j);
        String str9 = Build.MANUFACTURER;
        Sdk.SDKMetric.Builder osVersion = value.setMake(str9).setModel(Build.MODEL).setOs("Amazon".equals(str9) ? "amazon" : "android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT));
        String str10 = "";
        if (c6362u == null || (str2 = c6362u.m28581l()) == null) {
            str2 = "";
        }
        Sdk.SDKMetric.Builder placementReferenceId = osVersion.setPlacementReferenceId(str2);
        if (c6362u == null || (str3 = c6362u.m28574g()) == null) {
            str3 = "";
        }
        Sdk.SDKMetric.Builder creativeId = placementReferenceId.setCreativeId(str3);
        if (c6362u == null || (str4 = c6362u.m28576h()) == null) {
            str4 = "";
        }
        Sdk.SDKMetric.Builder eventId = creativeId.setEventId(str4);
        if (str == null) {
            str = "";
        }
        Sdk.SDKMetric.Builder mediationName = eventId.setMeta(str).setMediationName(m27561a(c6362u));
        if (c6362u == null || (str5 = c6362u.m28566c()) == null) {
            str5 = "";
        }
        Sdk.SDKMetric.Builder adSource = mediationName.setAdSource(str5);
        if (c6362u == null || (str6 = c6362u.m28582m()) == null) {
            str6 = "";
        }
        Sdk.SDKMetric.Builder vmVersion = adSource.setVmVersion(str6);
        C6345d c6345d = C6345d.f42751f;
        Sdk.SDKMetric.Builder appState = vmVersion.setAppState(AbstractC6339a.m28497a() ? 0L : 2L);
        if (c6362u == null || (m28568d = c6362u.m28568d()) == null || (str7 = m28568d.toString()) == null) {
            str7 = "";
        }
        Sdk.SDKMetric.Builder adState = appState.setAdState(str7);
        if (c6362u == null || (str8 = c6362u.m28578i()) == null) {
            str8 = "";
        }
        Sdk.SDKMetric.Builder experiments = adState.setExperiments(str8);
        if (c6362u != null && (m28570e = c6362u.m28570e()) != null) {
            str10 = m28570e;
        }
        Sdk.SDKMetric.Builder adapterAdFormat = experiments.setAdapterAdFormat(str10);
        if (c6362u != null && (m28572f = c6362u.m28572f()) != null) {
            adapterAdFormat.setIsAdoEnabled(m28572f.booleanValue());
        }
        if (c6362u != null && (m28563b = c6362u.m28563b()) != null) {
            adapterAdFormat.setIsAdPodding(m28563b.booleanValue());
        }
        if (c6362u != null && (m28559a = c6362u.m28559a()) != null) {
            adapterAdFormat.setAdLoadType(m28559a.longValue());
        }
        AbstractC10379bz0.m10864p(adapterAdFormat, "newBuilder()\n           …dType(it) }\n            }");
        return adapterAdFormat;
    }

    /* renamed from: a */
    public static void m27563a(AnalyticsClient analyticsClient, C6003m2 c6003m2, C6362u c6362u, int i) {
        AnalyticsClient analyticsClient2;
        C6362u c6362u2 = (i & 2) != 0 ? null : c6362u;
        String m27799a = (i & 4) != 0 ? c6003m2.m27799a() : null;
        synchronized (analyticsClient) {
            try {
                AbstractC10379bz0.m10865q(c6003m2, "singleValueMetric");
                analyticsClient2 = analyticsClient;
                try {
                    analyticsClient2.m27575c(c6003m2.m27802b(), c6003m2.m27872c(), c6362u2, m27799a);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                analyticsClient2 = analyticsClient;
            }
        }
    }

    /* renamed from: a */
    public final synchronized void m27570a(C6003m2 c6003m2, C6362u c6362u, String str) {
        try {
            try {
                AbstractC10379bz0.m10865q(c6003m2, "singleValueMetric");
                m27575c(c6003m2.m27802b(), c6003m2.m27872c(), c6362u, str);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* renamed from: a */
    public static void m27564a(AnalyticsClient analyticsClient, C6143n2 c6143n2, C6362u c6362u, int i) {
        AnalyticsClient analyticsClient2;
        C6362u c6362u2 = (i & 2) != 0 ? null : c6362u;
        String m27799a = (i & 4) != 0 ? c6143n2.m27799a() : null;
        synchronized (analyticsClient) {
            try {
                AbstractC10379bz0.m10865q(c6143n2, "timeIntervalMetric");
                analyticsClient2 = analyticsClient;
                try {
                    analyticsClient2.m27575c(c6143n2.m27802b(), c6143n2.m28075c(), c6362u2, m27799a);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                analyticsClient2 = analyticsClient;
            }
        }
    }

    /* renamed from: a */
    public final synchronized void m27571a(C6143n2 c6143n2, C6362u c6362u, String str) {
        try {
            try {
                AbstractC10379bz0.m10865q(c6143n2, "timeIntervalMetric");
                m27575c(c6143n2.m27802b(), c6143n2.m28075c(), c6362u, str);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* renamed from: a */
    public final synchronized void m27573a(C6256s1 c6256s1, C6362u c6362u, String str) {
        try {
            try {
                AbstractC10379bz0.m10865q(c6256s1, "oneShotTimeIntervalMetric");
                if (!c6256s1.m28321f()) {
                    synchronized (this) {
                        try {
                            try {
                                m27575c(c6256s1.m27802b(), c6256s1.m28075c(), c6362u, str);
                                c6256s1.m28322g();
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
    }
}
