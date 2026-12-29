package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.InvalidBidPayloadError;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.InterfaceC5883n;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.model.C6050i;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6111u0;
import com.vungle.ads.internal.network.C6171p;
import com.vungle.ads.internal.network.C6173r;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.C6188c;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.PathProvider;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.OM0;

/* renamed from: com.vungle.ads.internal.load.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5998p extends AbstractC5991i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5998p(Context context, VungleApiClient vungleApiClient, C5934d c5934d, C6188c c6188c, InterfaceC5883n interfaceC5883n, PathProvider pathProvider, C5984b c5984b) {
        super(context, vungleApiClient, c5934d, c6188c, interfaceC5883n, pathProvider, c5984b);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(vungleApiClient, "vungleApiClient");
        AbstractC10379bz0.m10865q(c5934d, "sdkExecutors");
        AbstractC10379bz0.m10865q(c6188c, "omInjector");
        AbstractC10379bz0.m10865q(interfaceC5883n, "downloader");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        AbstractC10379bz0.m10865q(c5984b, "adRequest");
    }

    @Override // com.vungle.ads.internal.load.AbstractC5991i
    /* renamed from: i */
    public final void mo27857i() {
        C6050i m27958k;
        C6071m0 c6071m0 = this.f41916p;
        List list = (c6071m0 == null || (m27958k = c6071m0.m27958k()) == null) ? null : m27958k.f42028q;
        if (list == null || !list.isEmpty()) {
            Lazy m34079V = AbstractC13019s81.m34079V(OM0.f10861a, new C5997o(m27852d()));
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C6173r) m34079V.getValue()).m28159a(new C6171p((String) it.next()).m28143b("win-notification").m28138a(m27853e()).m28142a(), false);
                }
            }
        }
    }

    @Override // com.vungle.ads.internal.load.AbstractC5991i
    /* renamed from: k */
    public final void mo27859k() {
        C6111u0 m27825a = m27850b().m27825a();
        if (m27825a == null) {
            m27846a(new InvalidBidPayloadError().setLogEntry$vungle_ads_release(m27853e()).logError$vungle_ads_release());
            return;
        }
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m27609u()) {
            try {
                String m28039b = m27825a.m28039b();
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("RTA_DEBUGGER", String.valueOf(m28039b));
                Lazy m34079V = AbstractC13019s81.m34079V(OM0.f10861a, new C5996n(m27852d()));
                if (m28039b != null) {
                    new C5995m((VungleApiClient) m34079V.getValue()).m27867a(m28039b);
                }
            } catch (Throwable unused) {
            }
        }
        C6071m0 m28038a = m27825a.m28038a();
        Integer m28040c = m27825a.m28040c();
        if (m28040c == null || m28040c.intValue() != 2 || m28038a == null) {
            m27846a(new AdMarkupInvalidError("The ad response did not contain valid ad markup").setLogEntry$vungle_ads_release(m27853e()).logError$vungle_ads_release());
        } else {
            m27848a(m28038a, new C6003m2(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_ADM_LOAD));
        }
    }
}
