package com.vungle.ads.internal.ilrd;

import com.google.protobuf.AbstractC3086e;
import com.iab.omid.library.vungle.AbstractC3234d;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.executor.ThreadFactoryC5933c;
import com.vungle.ads.internal.model.C6084o3;
import com.vungle.ads.internal.model.C6089p3;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Ilrd;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8272uz;
import p000.AbstractC9327Mm1;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.InterfaceC13254te0;
import p000.RunnableC0399G6;
import p000.RunnableC10508cn2;
import p000.RunnableC1772ah;
import p000.Ti2;
import p000.Zn2;

/* renamed from: com.vungle.ads.internal.ilrd.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5958b {

    /* renamed from: c */
    public static volatile VungleApiClient f41837c;

    /* renamed from: d */
    public static volatile C5940j f41838d;

    /* renamed from: f */
    public static long f41840f;

    /* renamed from: g */
    public static ScheduledExecutorService f41841g;

    /* renamed from: h */
    public static ScheduledFuture f41842h;

    /* renamed from: a */
    public static final C5958b f41835a = new C5958b();

    /* renamed from: b */
    public static final LinkedBlockingQueue f41836b = new LinkedBlockingQueue();

    /* renamed from: e */
    public static int f41839e = 1;

    /* renamed from: c */
    public static final void m27809c() {
        f41835a.m27812b();
    }

    /* renamed from: a */
    public final synchronized void m27811a(VungleApiClient vungleApiClient, C5940j c5940j, boolean z, int i, long j) {
        try {
            AbstractC10379bz0.m10865q(vungleApiClient, "vungleApiClient");
            AbstractC10379bz0.m10865q(c5940j, "executor");
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("IlrdClient", "initOrUpdate enabled=" + z);
            f41837c = vungleApiClient;
            f41838d = c5940j;
            int i2 = 1;
            if (i >= 1) {
                i2 = i;
            }
            f41839e = i2;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long j2 = 1;
            if (j >= 1) {
                j2 = j;
            }
            long millis = timeUnit.toMillis(j2);
            if (z) {
                ScheduledFuture scheduledFuture = f41842h;
                if (scheduledFuture == null || millis != f41840f) {
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    ScheduledExecutorService scheduledExecutorService = f41841g;
                    if (scheduledExecutorService == null) {
                        scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC5933c("vng_ilrd"));
                        f41841g = scheduledExecutorService;
                    }
                    f41842h = scheduledExecutorService.scheduleWithFixedDelay(new Zn2(this, 11), millis, millis, TimeUnit.MILLISECONDS);
                }
            } else {
                int size = f41836b.size();
                if (size > 0) {
                    AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.ILRD_DELIVERY_RESULT, size, null, "config_disabled", 4);
                }
                m27810a();
            }
            f41840f = millis;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public final void m27812b() {
        Object m34972o;
        VungleApiClient vungleApiClient = f41837c;
        if (vungleApiClient == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            f41836b.drainTo(arrayList);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            m34972o = m27803a(arrayList, vungleApiClient.m28082a(false)).toByteArray();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("IlrdClient", "Cannot build ILRD batch", m31478a);
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.ILRD_DELIVERY_RESULT;
            long size = arrayList.size();
            StringBuilder m17298a = AbstractC3251l.m17298a("build_failed:");
            m17298a.append(m31478a.getMessage());
            AnalyticsClient.m27565a(analyticsClient, sDKMetricType, size, null, m17298a.toString(), 4);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        byte[] bArr = (byte[]) m34972o;
        if (bArr == null) {
            return;
        }
        vungleApiClient.m28091a(bArr, new C5957a(arrayList));
    }

    /* renamed from: a */
    public static final void m27805a(C5958b c5958b) {
        AbstractC10379bz0.m10865q(c5958b, "this$0");
        C5940j c5940j = f41838d;
        if (c5940j != null) {
            c5940j.execute(new RunnableC0399G6(12));
        }
    }

    /* renamed from: a */
    public final synchronized void m27810a() {
        try {
            ScheduledFuture scheduledFuture = f41842h;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            f41842h = null;
            ScheduledExecutorService scheduledExecutorService = f41841g;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
            f41841g = null;
            f41836b.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public static Ilrd.IlrdEvent.Builder m27804a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "source");
        AbstractC10379bz0.m10865q(str2, "mediationSdkVersion");
        Ilrd.IlrdEvent.Builder sourceSdkVersion = Ilrd.IlrdEvent.newBuilder().setEventUuid(UUID.randomUUID().toString()).setSource(str).setSourceSdkVersion(str2);
        AbstractC10379bz0.m10864p(sourceSdkVersion, "newBuilder()\n           …sion(mediationSdkVersion)");
        return sourceSdkVersion;
    }

    /* renamed from: a */
    public static void m27807a(String str, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(str, "source");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "parse");
        C5940j c5940j = f41838d;
        if (c5940j == null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("IlrdClient", "ILRD not initialized; dropping " + str + " event");
            return;
        }
        c5940j.m27785a(new RunnableC10508cn2(interfaceC13254te0, System.currentTimeMillis(), str, 2), new RunnableC1772ah(str, 1));
    }

    /* renamed from: a */
    public static final void m27808a(InterfaceC13254te0 interfaceC13254te0, long j, String str) {
        Object m34972o;
        Object m34972o2;
        AbstractC10379bz0.m10865q(interfaceC13254te0, "$parse");
        AbstractC10379bz0.m10865q(str, "$source");
        try {
            m34972o = ((Ilrd.IlrdEvent.Builder) interfaceC13254te0.invoke()).setTsMs(j);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (!(m34972o instanceof C11411iI1)) {
            Ilrd.IlrdEvent.Builder builder = (Ilrd.IlrdEvent.Builder) m34972o;
            C5958b c5958b = f41835a;
            AbstractC10379bz0.m10864p(builder, "it");
            synchronized (c5958b) {
                try {
                    f41836b.put(builder);
                    m34972o2 = Ti2.f14964a;
                } catch (Throwable th2) {
                    m34972o2 = AbstractC13426uh0.m34972o(th2);
                }
                Throwable m31478a = C11574jI1.m31478a(m34972o2);
                if (m31478a != null) {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28585a("IlrdClient", "Cannot capture ILRD event", m31478a);
                    AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.ILRD_CALLBACK_RESULT, 0L, null, builder.getSource() + ":capture_failed", 6);
                } else {
                    boolean z2 = f41836b.size() >= f41839e;
                    AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.ILRD_CALLBACK_RESULT, 0L, null, builder.getSource() + ":accepted", 6);
                    if (z2) {
                        c5958b.m27812b();
                    }
                }
            }
        }
        Throwable m31478a2 = C11574jI1.m31478a(m34972o);
        if (m31478a2 != null) {
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("IlrdClient", "Failed to parse " + str + " revenue event", m31478a2);
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.ILRD_CALLBACK_RESULT;
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, ":parse_failed:");
            m4816w.append(m31478a2.getMessage());
            AnalyticsClient.m27565a(analyticsClient, sDKMetricType, 0L, null, m4816w.toString(), 6);
        }
    }

    /* renamed from: a */
    public static final void m27806a(String str) {
        AbstractC10379bz0.m10865q(str, "$source");
        AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.ILRD_CALLBACK_RESULT, 0L, null, AbstractC3234d.m17210a(str, ":capture_failed"), 6);
    }

    /* renamed from: a */
    public static Ilrd.IlrdBatch m27803a(ArrayList arrayList, C6089p3 c6089p3) {
        String m27997c;
        Integer m27991b;
        String m27984a;
        AbstractC10379bz0.m10865q(arrayList, "events");
        AbstractC10379bz0.m10865q(c6089p3, C5126m4.i.f35930J);
        Ilrd.IlrdBatch.Builder newBuilder = Ilrd.IlrdBatch.newBuilder();
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((Ilrd.IlrdEvent) ((Ilrd.IlrdEvent.Builder) it.next()).build());
        }
        Ilrd.IlrdBatch.Builder os = newBuilder.addAllEvents(arrayList2).setOs(c6089p3.m28022d());
        Integer m28021c = c6089p3.m28021c();
        if (m28021c == null || m28021c.intValue() != 1) {
            String m28018b = c6089p3.m28018b();
            if (m28018b != null) {
                os.setIfa(m28018b);
            }
            C6084o3 m28013a = c6089p3.m28013a();
            if (m28013a != null && (m27997c = m28013a.m27997c()) != null) {
                os.setGaid(m27997c);
            }
        }
        C6084o3 m28013a2 = c6089p3.m28013a();
        if (m28013a2 != null && (m27984a = m28013a2.m27984a()) != null) {
            os.setAppSetId(m27984a);
        }
        C6084o3 m28013a3 = c6089p3.m28013a();
        if (m28013a3 != null && (m27991b = m28013a3.m27991b()) != null) {
            os.setAppSetIdScope(m27991b.intValue());
        }
        AbstractC3086e build = os.build();
        AbstractC10379bz0.m10864p(build, "batch.build()");
        return (Ilrd.IlrdBatch) build;
    }
}
