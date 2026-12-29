package com.vungle.ads.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.BaseFullscreenAd$play$2;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.p022ui.AbstractActivityC6310l;
import com.vungle.ads.internal.p022ui.C6299a;
import com.vungle.ads.internal.presenter.C6204a;
import com.vungle.ads.internal.presenter.InterfaceC6213e0;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6339a;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6345d;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.a1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC5848a1 extends AbstractC6295u {

    /* renamed from: q */
    public WeakReference f41618q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC5848a1(Context context) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: a */
    public final boolean mo27623a(VungleAdSize vungleAdSize) {
        return true;
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: b */
    public final VungleAdSize mo27624b() {
        return null;
    }

    /* renamed from: k */
    public InterfaceC6213e0 mo27625k() {
        return null;
    }

    /* renamed from: a */
    public final void m27622a(Context context, BaseFullscreenAd$play$2 baseFullscreenAd$play$2) {
        AbstractC10379bz0.m10865q(baseFullscreenAd$play$2, "adPlayCallback");
        m28402g().mo28077e();
        this.f41618q = context != null ? new WeakReference(context) : null;
        VungleError m28390a = m28390a(true);
        if (m28390a != null) {
            baseFullscreenAd$play$2.onFailure(m28390a);
            if (m28395a(m28390a.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String())) {
                m28392a(EnumC5949h.f41823g);
                return;
            }
            return;
        }
        C6071m0 m28397c = m28397c();
        C6124w3 m28401f = m28401f();
        if (m28397c != null && m28401f != null) {
            C6385z0 c6385z0 = new C6385z0(baseFullscreenAd$play$2, this);
            m28391a();
            Handler handler = AbstractC6340a0.f42746a;
            AbstractC6340a0.m28500a(new C6381y0(this, c6385z0, m28397c, m28401f));
            return;
        }
        baseFullscreenAd$play$2.onFailure(new AdNotLoadedCantPlay("Ad or Placement is null: pl=" + m28401f + " adv=" + m28397c).setLogEntry$vungle_ads_release(m28400e()).logError$vungle_ads_release());
    }

    /* renamed from: a */
    public static final void m27621a(AbstractC5848a1 abstractC5848a1, C6385z0 c6385z0, C6071m0 c6071m0, C6124w3 c6124w3) {
        Context m28399d;
        WeakReference weakReference = abstractC5848a1.f41618q;
        if (weakReference == null || (m28399d = (Context) weakReference.get()) == null) {
            m28399d = abstractC5848a1.m28399d();
        }
        AbstractC10379bz0.m10864p(m28399d, "playContext?.get() ?: context");
        C6204a c6204a = new C6204a(c6385z0, c6124w3);
        C6377x0 c6377x0 = new C6377x0(c6071m0, c6124w3, abstractC5848a1.mo27625k());
        C6377x0 c6377x02 = AbstractActivityC6310l.f42642i;
        C6299a.m28411a(c6377x0);
        C6299a.m28410a(c6204a);
        Intent m28408a = C6299a.m28408a(m28399d, c6124w3.m28047b(), c6071m0.m27955h());
        C6345d c6345d = C6345d.f42751f;
        if (!AbstractC6339a.m28497a()) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("FullscreenAdInternal", "The ad activity is in background on play, log AD_VISIBILITY_INVISIBLE.");
            m28408a.putExtra("ad_invisible_logged", true);
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
            c6003m2.m27871a((Long) 1L);
            AnalyticsClient.m27563a(analyticsClient, c6003m2, abstractC5848a1.m28400e(), 4);
        }
        abstractC5848a1.m28402g().mo28076d();
        AnalyticsClient.m27566a(AnalyticsClient.INSTANCE, abstractC5848a1.m28402g(), abstractC5848a1.m28400e());
        abstractC5848a1.m28403h().mo28077e();
        AbstractC6339a.m28498a(m28399d, null, m28408a, null);
    }
}
