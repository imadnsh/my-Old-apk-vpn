package com.vungle.ads.internal;

import android.content.Context;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.model.C6059j3;
import com.vungle.ads.internal.network.C6170o;
import com.vungle.ads.internal.network.InterfaceC6144a;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.functions.Function1;

/* renamed from: com.vungle.ads.internal.u0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6296u0 implements InterfaceC6144a {

    /* renamed from: a */
    public final /* synthetic */ Function1 f42626a;

    /* renamed from: b */
    public final /* synthetic */ Context f42627b;

    public C6296u0(Context context, C6257s2 c6257s2) {
        this.f42626a = c6257s2;
        this.f42627b = context;
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27864a(C6170o c6170o) {
        if (C6297u1.m28405b() == null) {
            this.f42626a.invoke(Boolean.FALSE);
            return;
        }
        if (c6170o != null && c6170o.m28134c() && c6170o.m28132a() != null) {
            ConfigManager.INSTANCE.m27612a(this.f42627b, (C6059j3) c6170o.m28132a(), EnumC6255s0.INIT_FRESH, new C6003m2(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_INIT));
            this.f42626a.invoke(Boolean.TRUE);
        } else {
            StringBuilder m17298a = AbstractC3251l.m17298a("config API: ");
            m17298a.append(c6170o != null ? Integer.valueOf(c6170o.m28133b()) : null);
            new APIFailedStatusCodeError(m17298a.toString()).logErrorNoReturnValue$vungle_ads_release();
            this.f42626a.invoke(Boolean.FALSE);
        }
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27865a(Throwable th) {
        if (C6297u1.m28405b() == null) {
            this.f42626a.invoke(Boolean.FALSE);
            return;
        }
        StringBuilder m17298a = AbstractC3251l.m17298a("Error while fetching config: ");
        m17298a.append(th != null ? th.getMessage() : null);
        new NetworkUnreachable(m17298a.toString()).logErrorNoReturnValue$vungle_ads_release();
        this.f42626a.invoke(Boolean.FALSE);
    }
}
