package com.vungle.ads.internal.ilrd;

import android.content.Context;
import com.applovin.sdk.AppLovinMediationProvider;
import com.iab.omid.library.vungle.AbstractC3234d;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC9327Mm1;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.ilrd.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5965i {

    /* renamed from: a */
    public static final C5965i f41849a = new C5965i();

    /* renamed from: b */
    public static final AtomicBoolean f41850b = new AtomicBoolean(false);

    /* renamed from: c */
    public static final AtomicBoolean f41851c = new AtomicBoolean(false);

    /* renamed from: d */
    public static final HashSet f41852d = new HashSet();

    /* renamed from: a */
    public final synchronized void m27815a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        m27813a(f41850b, AppLovinMediationProvider.MAX, C5959c.f41843a, new C5960d(context), C5961e.f41845a);
        m27813a(f41851c, "levelplay", C5962f.f41846a, C5963g.f41847a, C5964h.f41848a);
    }

    /* renamed from: a */
    public static void m27813a(AtomicBoolean atomicBoolean, String str, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, InterfaceC13254te0 interfaceC13254te03) {
        Object m34972o;
        Object m34972o2;
        AbstractC10379bz0.m10865q(atomicBoolean, "subscribed");
        AbstractC10379bz0.m10865q(str, "sourceName");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "verifyAvailable");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "subscribe");
        AbstractC10379bz0.m10865q(interfaceC13254te03, "unsubscribe");
        ConfigManager.INSTANCE.getClass();
        if (!ConfigManager.m27590c(str)) {
            if (atomicBoolean.compareAndSet(true, false)) {
                try {
                    interfaceC13254te03.invoke();
                    boolean z = AbstractC6364w.f42790a;
                    m34972o2 = Integer.valueOf(AbstractC6363v.m28583a("MediationRevenueSubscriber", "ILRD disabled by config; unsubscribed from ".concat(str)));
                } catch (Throwable th) {
                    m34972o2 = AbstractC13426uh0.m34972o(th);
                }
                Throwable m31478a = C11574jI1.m31478a(m34972o2);
                if (m31478a != null) {
                    boolean z2 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28585a("MediationRevenueSubscriber", "Failed to unsubscribe from ".concat(str), m31478a);
                    return;
                }
                return;
            }
            return;
        }
        if (atomicBoolean.get()) {
            return;
        }
        HashSet hashSet = f41852d;
        if (hashSet.contains(str)) {
            return;
        }
        if (!((Boolean) interfaceC13254te0.invoke()).booleanValue()) {
            hashSet.add(str);
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("MediationRevenueSubscriber", str.concat(" not present; skipping revenue subscription"));
            AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.ILRD_SUBSCRIPTION_RESULT, 0L, null, AbstractC3234d.m17210a(str, ":sdk_absent"), 6);
            return;
        }
        try {
            interfaceC13254te02.invoke();
            atomicBoolean.set(true);
            boolean z4 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("MediationRevenueSubscriber", "Subscribed to " + str + " revenue events");
            AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.ILRD_SUBSCRIPTION_RESULT, 0L, null, str.concat(":success"), 6);
            m34972o = Ti2.f14964a;
        } catch (Throwable th2) {
            m34972o = AbstractC13426uh0.m34972o(th2);
        }
        Throwable m31478a2 = C11574jI1.m31478a(m34972o);
        if (m31478a2 != null) {
            boolean z5 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("MediationRevenueSubscriber", "Failed to subscribe to " + str + " revenue events", m31478a2);
            f41852d.add(str);
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.ILRD_SUBSCRIPTION_RESULT;
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, ":failed:");
            m4816w.append(m31478a2.getMessage());
            AnalyticsClient.m27565a(analyticsClient, sDKMetricType, 0L, null, m4816w.toString(), 6);
        }
    }

    /* renamed from: a */
    public static boolean m27814a(String... strArr) {
        Object m34972o;
        try {
            for (String str : strArr) {
                Class.forName(str, false, C5965i.class.getClassLoader());
            }
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return !(m34972o instanceof C11411iI1);
    }
}
