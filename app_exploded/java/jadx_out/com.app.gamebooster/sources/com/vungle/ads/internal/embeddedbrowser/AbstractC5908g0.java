package com.vungle.ads.internal.embeddedbrowser;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6143n2;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.C6362u;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.g0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC5908g0 {
    /* renamed from: a */
    public static void m27728a(Sdk.SDKMetric.SDKMetricType sDKMetricType, EnumC5906f0 enumC5906f0, C6362u c6362u, String str) {
        AbstractC10379bz0.m10865q(sDKMetricType, "type");
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        AnalyticsClient.INSTANCE.m27570a(new C6003m2(sDKMetricType), c6362u, m27720a(enumC5906f0, str));
    }

    /* renamed from: a */
    public static void m27726a(C6143n2 c6143n2, EnumC5906f0 enumC5906f0, C6362u c6362u, String str) {
        AbstractC10379bz0.m10865q(c6143n2, "metric");
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        AbstractC10379bz0.m10865q(str, "detail");
        AnalyticsClient.INSTANCE.m27571a(c6143n2, c6362u, m27720a(enumC5906f0, str));
    }

    /* renamed from: a */
    public static void m27727a(Sdk.SDKError.Reason reason, EnumC5906f0 enumC5906f0, C6362u c6362u, String str) {
        AbstractC10379bz0.m10865q(reason, "reason");
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        AbstractC10379bz0.m10865q(str, "detail");
        AnalyticsClient.INSTANCE.m27574c(reason, m27720a(enumC5906f0, str), c6362u);
    }

    /* renamed from: a */
    public static void m27723a(EnumC5906f0 enumC5906f0, C6362u c6362u, EnumC5903e enumC5903e, EnumC5907g enumC5907g, boolean z) {
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        AbstractC10379bz0.m10865q(enumC5903e, "trigger");
        AbstractC10379bz0.m10865q(enumC5907g, "target");
        Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_APP_OPENED;
        StringBuilder m17298a = AbstractC3251l.m17298a("trigger=");
        m17298a.append(enumC5903e.m27708a());
        m17298a.append(";target=");
        m17298a.append(enumC5907g.m27718a());
        m17298a.append(";page_shown=");
        m17298a.append(z);
        m27728a(sDKMetricType, enumC5906f0, c6362u, m17298a.toString());
    }

    /* renamed from: a */
    public static void m27722a(EnumC5906f0 enumC5906f0, C6362u c6362u, long j) {
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_FIRST_PAGE);
        c6003m2.m27871a(Long.valueOf(j));
        AnalyticsClient.INSTANCE.m27570a(c6003m2, c6362u, m27720a(enumC5906f0, (String) null));
    }

    /* renamed from: a */
    public static void m27721a(EnumC5906f0 enumC5906f0, C6362u c6362u) {
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        m27728a(Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_DOWNLOAD_BLOCKED, enumC5906f0, c6362u, (String) null);
    }

    /* renamed from: a */
    public static void m27724a(EnumC5906f0 enumC5906f0, C6362u c6362u, String str) {
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        AbstractC10379bz0.m10865q(str, "reason");
        m27728a(Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_FALLBACK, enumC5906f0, c6362u, "reason=".concat(str));
    }

    /* renamed from: a */
    public static C5928x m27719a(AbstractC5902d0 abstractC5902d0, EnumC5906f0 enumC5906f0, C6362u c6362u) {
        AbstractC10379bz0.m10865q(abstractC5902d0, "resolution");
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        if (abstractC5902d0.equals(C5900c0.f41722a)) {
            return null;
        }
        if (abstractC5902d0.equals(C5930z.f41785a)) {
            m27728a(Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_REQUEST, enumC5906f0, c6362u, (String) null);
            m27724a(enumC5906f0, c6362u, "disabled_config");
            return null;
        }
        if (abstractC5902d0 instanceof C5898b0) {
            m27728a(Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_REQUEST, enumC5906f0, c6362u, (String) null);
            Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.EMBEDDED_BROWSER_INVALID_INDEX;
            StringBuilder m17298a = AbstractC3251l.m17298a("reason=");
            m17298a.append(((C5898b0) abstractC5902d0).m27707a());
            m27727a(reason, enumC5906f0, c6362u, m17298a.toString());
            m27724a(enumC5906f0, c6362u, "invalid_index");
            return null;
        }
        if (!(abstractC5902d0 instanceof C5896a0)) {
            throw new NoWhenBranchMatchedException();
        }
        m27728a(Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_REQUEST, enumC5906f0, c6362u, (String) null);
        return ((C5896a0) abstractC5902d0).m27706a();
    }

    /* renamed from: a */
    public static void m27725a(C5928x c5928x, EnumC5906f0 enumC5906f0, C6362u c6362u) {
        String str;
        AbstractC10379bz0.m10865q(c5928x, "policy");
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        if (c5928x.m27769e() != null) {
            str = "invalid_pattern";
        } else if (c5928x.m27768d() == null || c5928x.m27766b() != null) {
            return;
        } else {
            str = "missing_ii_url";
        }
        m27727a(Sdk.SDKError.Reason.EMBEDDED_BROWSER_INVALID_STORE_RULE, enumC5906f0, c6362u, "mode=inline_install;reason=".concat(str));
    }

    /* renamed from: a */
    public static String m27720a(EnumC5906f0 enumC5906f0, String str) {
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        if (str != null && str.length() != 0) {
            StringBuilder m17298a = AbstractC3251l.m17298a("source=");
            m17298a.append(enumC5906f0.m27717a());
            m17298a.append(';');
            m17298a.append(str);
            return m17298a.toString();
        }
        StringBuilder m17298a2 = AbstractC3251l.m17298a("source=");
        m17298a2.append(enumC5906f0.m27717a());
        return m17298a2.toString();
    }
}
