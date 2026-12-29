package com.unity3d.ads.core.data.repository;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.core.domain.GetSharedDataTimestamps;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC12333ny0;
import p000.AbstractC8264us;
import p000.AbstractC8978Ga2;
import p000.AbstractC9042Hf0;
import p000.C11037g02;
import p000.C13157t00;
import p000.C1649Yt;
import p000.C1715Zt;
import p000.C1917au;
import p000.C1982bu;
import p000.C9737Ub2;
import p000.W31;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\b0\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidCampaignRepository;", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "getSharedDataTimestamps", "<init>", "(Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;)V", "Lus;", "opportunityId", "LZt;", "campaign", "LTi2;", "setCampaign", "(Lus;LZt;)V", "setShowTimestamp", "(Lus;)V", "getCampaign", "(Lus;)LZt;", "removeState", "setLoadTimestamp", "Lbu;", "getCampaignState", "()Lbu;", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "LW31;", "", "", "campaigns", "LW31;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AndroidCampaignRepository implements CampaignRepository {
    private final W31 campaigns;
    private final GetSharedDataTimestamps getSharedDataTimestamps;

    public AndroidCampaignRepository(GetSharedDataTimestamps getSharedDataTimestamps) {
        AbstractC10379bz0.m10865q(getSharedDataTimestamps, "getSharedDataTimestamps");
        this.getSharedDataTimestamps = getSharedDataTimestamps;
        this.campaigns = AbstractC8978Ga2.m2690d(C13157t00.f57499a);
    }

    @Override // com.unity3d.ads.core.data.repository.CampaignRepository
    public C1715Zt getCampaign(AbstractC8264us opportunityId) {
        AbstractC10379bz0.m10865q(opportunityId, "opportunityId");
        return (C1715Zt) ((Map) ((C11037g02) this.campaigns).getValue()).get(opportunityId.m35002s(AbstractC12333ny0.f53668a));
    }

    @Override // com.unity3d.ads.core.data.repository.CampaignRepository
    public C1982bu getCampaignState() {
        Collection values = ((Map) ((C11037g02) this.campaigns).getValue()).values();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : values) {
            if (((C1715Zt) obj).m9089k()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        C1917au m10760i = C1982bu.m10760i();
        AbstractC10379bz0.m10864p(m10760i, "newBuilder(...)");
        AbstractC10379bz0.m10864p(m10760i.m10479e(), "getShownCampaignsList(...)");
        m10760i.m10477c(arrayList);
        AbstractC10379bz0.m10864p(m10760i.m10478d(), "getLoadedCampaignsList(...)");
        m10760i.m10476b(arrayList2);
        AbstractC3086e build = m10760i.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C1982bu) build;
    }

    @Override // com.unity3d.ads.core.data.repository.CampaignRepository
    public void removeState(AbstractC8264us opportunityId) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(opportunityId, "opportunityId");
        W31 w31 = this.campaigns;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, AbstractC10949fW0.m29438k0(opportunityId.m35002s(AbstractC12333ny0.f53668a), (Map) value)));
    }

    @Override // com.unity3d.ads.core.data.repository.CampaignRepository
    public void setCampaign(AbstractC8264us opportunityId, C1715Zt campaign) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(opportunityId, "opportunityId");
        AbstractC10379bz0.m10865q(campaign, "campaign");
        W31 w31 = this.campaigns;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, AbstractC10949fW0.m29442o0((Map) value, new Pair(opportunityId.m35002s(AbstractC12333ny0.f53668a), campaign))));
    }

    @Override // com.unity3d.ads.core.data.repository.CampaignRepository
    public void setLoadTimestamp(AbstractC8264us opportunityId) {
        AbstractC10379bz0.m10865q(opportunityId, "opportunityId");
        C1715Zt campaign = getCampaign(opportunityId);
        if (campaign != null) {
            AbstractC9042Hf0 m36801toBuilder = campaign.m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C1649Yt c1649Yt = (C1649Yt) m36801toBuilder;
            C9737Ub2 invoke = this.getSharedDataTimestamps.invoke();
            AbstractC10379bz0.m10865q(invoke, "value");
            c1649Yt.m8707e(invoke);
            AbstractC3086e build = c1649Yt.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
            setCampaign(opportunityId, (C1715Zt) build);
        }
    }

    @Override // com.unity3d.ads.core.data.repository.CampaignRepository
    public void setShowTimestamp(AbstractC8264us opportunityId) {
        AbstractC10379bz0.m10865q(opportunityId, "opportunityId");
        C1715Zt campaign = getCampaign(opportunityId);
        if (campaign != null) {
            AbstractC9042Hf0 m36801toBuilder = campaign.m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C1649Yt c1649Yt = (C1649Yt) m36801toBuilder;
            C9737Ub2 invoke = this.getSharedDataTimestamps.invoke();
            AbstractC10379bz0.m10865q(invoke, "value");
            c1649Yt.m8709g(invoke);
            AbstractC3086e build = c1649Yt.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
            setCampaign(opportunityId, (C1715Zt) build);
        }
    }
}
