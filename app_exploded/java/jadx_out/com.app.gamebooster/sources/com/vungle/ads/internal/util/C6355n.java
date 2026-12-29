package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.iab.omid.library.vungle.AbstractC3234d;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.LinkError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.p022ui.InterfaceC6311m;
import com.vungle.ads.internal.protos.Sdk;
import java.net.URISyntaxException;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.util.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6355n {
    /* renamed from: a */
    public static /* synthetic */ boolean m28538a(String str, String str2, Context context, C6362u c6362u, InterfaceC6311m interfaceC6311m, boolean z, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            c6362u = null;
        }
        if ((i & 16) != 0) {
            interfaceC6311m = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        return m28537a(str, str2, context, c6362u, interfaceC6311m, z);
    }

    /* renamed from: a */
    public static boolean m28537a(String str, String str2, Context context, C6362u c6362u, InterfaceC6311m interfaceC6311m, boolean z) {
        C6362u c6362u2;
        Intent m28536a;
        AbstractC10379bz0.m10865q(context, "context");
        if ((str != null && str.length() != 0) || (str2 != null && str2.length() != 0)) {
            boolean z2 = true;
            boolean z3 = !(context instanceof Activity);
            InterfaceC6311m c6354m = (str == null || str.length() == 0) ? interfaceC6311m : new C6354m(c6362u, interfaceC6311m);
            try {
                m28536a = m28536a(str, z3, z);
            } catch (Exception e) {
                e = e;
                z2 = false;
            }
            try {
                if (str != null && str.length() != 0 && m28536a == null) {
                    AnalyticsClient.INSTANCE.m27575c(Sdk.SDKMetric.SDKMetricType.DEEPLINK_OPEN_ATTEMPTED, 0L, c6362u, "result=failed");
                    Intent m28536a2 = m28536a(str2, z3, z);
                    C6345d c6345d = C6345d.f42751f;
                    return AbstractC6339a.m28498a(context, m28536a, m28536a2, c6354m);
                }
                Intent m28536a22 = m28536a(str2, z3, z);
                C6345d c6345d2 = C6345d.f42751f;
                return AbstractC6339a.m28498a(context, m28536a, m28536a22, c6354m);
            } catch (Exception e2) {
                e = e2;
                if (str == null || str.length() == 0) {
                    new LinkError(Sdk.SDKError.Reason.LINK_COMMAND_OPEN_FAILED, z ? "Fail to open url" : AbstractC3234d.m17210a("Fail to open ", str2)).setLogEntry$vungle_ads_release(c6362u).logErrorNoReturnValue$vungle_ads_release();
                } else {
                    if (z2) {
                        c6362u2 = c6362u;
                    } else {
                        c6362u2 = c6362u;
                        AnalyticsClient.INSTANCE.m27575c(Sdk.SDKMetric.SDKMetricType.DEEPLINK_OPEN_ATTEMPTED, 0L, c6362u2, AbstractC3234d.m17210a("result=", "failed"));
                    }
                    new LinkError(Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED, z ? "Fail to open deeplink" : AbstractC3234d.m17210a("Fail to open ", str)).setLogEntry$vungle_ads_release(c6362u2).logErrorNoReturnValue$vungle_ads_release();
                }
                boolean z4 = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("Error while opening url ");
                m17298a.append(z ? e.getClass().getSimpleName() : e.getLocalizedMessage());
                AbstractC6363v.m28588b("ExternalRouter", m17298a.toString());
                AbstractC6363v.m28583a("ExternalRouter", z ? "Cannot open url" : AbstractC3234d.m17210a("Cannot open url ", str2));
                return false;
            }
            z2 = false;
        }
        return false;
    }

    /* renamed from: a */
    public static Intent m28536a(String str, boolean z, boolean z2) {
        Intent intent = null;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    intent = Intent.parseUri(str, 0);
                }
            } catch (URISyntaxException e) {
                boolean z3 = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("url format is not correct ");
                m17298a.append(z2 ? e.getClass().getSimpleName() : e.getLocalizedMessage());
                AbstractC6363v.m28588b("ExternalRouter", m17298a.toString());
            }
        }
        if (intent != null && z) {
            intent.setFlags(268435456);
            return intent;
        }
        return intent;
    }
}
