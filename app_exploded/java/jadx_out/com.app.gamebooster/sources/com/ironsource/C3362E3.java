package com.ironsource;

import com.ironsource.AbstractC3394G;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.E3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3362E3 extends AbstractC3394G {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3362E3(AbstractC3377F0 abstractC3377F0, C4962dh c4962dh) {
        super(abstractC3377F0, c4962dh);
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
    }

    @Override // com.ironsource.AbstractC3394G
    /* renamed from: a */
    public void mo18198a(AbstractC3286A abstractC3286A, AbstractC3394G.b bVar) {
        String m35203n;
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        AbstractC10379bz0.m10865q(bVar, "loadSelection");
        if (!abstractC3286A.m17561v()) {
            IronLog.INTERNAL.verbose(abstractC3286A.m17544d().name() + " - Instance " + abstractC3286A.m17555p() + " (non-bidder) is ready to load");
            bVar.m18394a().add(abstractC3286A);
            return;
        }
        bVar.m18395a(true);
        if (bVar.m18399e()) {
            m35203n = AbstractC8323vk.m35203n("Advanced Loading: Starting to load bidder ", abstractC3286A.m17555p(), ". No other instances will be loaded at the same time.");
            bVar.m18394a().add(abstractC3286A);
        } else {
            m35203n = AbstractC8323vk.m35203n("Advanced Loading: Won't start loading bidder ", abstractC3286A.m17555p(), " as a non bidder is being loaded");
        }
        IronLog.INTERNAL.verbose(abstractC3286A.m17544d().name() + " - " + m35203n);
    }

    @Override // com.ironsource.AbstractC3394G
    /* renamed from: a */
    public boolean mo18199a(AbstractC3394G.b bVar) {
        AbstractC10379bz0.m10865q(bVar, "loadSelection");
        return super.mo18199a(bVar) || bVar.m18398d();
    }
}
