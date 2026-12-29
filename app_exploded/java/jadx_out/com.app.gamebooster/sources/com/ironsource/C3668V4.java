package com.ironsource;

import com.ironsource.AbstractC3394G;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.V4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3668V4 extends AbstractC3394G {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3668V4(AbstractC3377F0 abstractC3377F0, C4962dh c4962dh) {
        super(abstractC3377F0, c4962dh);
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
    }

    @Override // com.ironsource.AbstractC3394G
    /* renamed from: a */
    public void mo18198a(AbstractC3286A abstractC3286A, AbstractC3394G.b bVar) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        AbstractC10379bz0.m10865q(bVar, "loadSelection");
        IronLog.INTERNAL.verbose(abstractC3286A.m17544d().name() + " - Instance " + abstractC3286A.m17556q() + " is ready to load");
        bVar.m18394a().add(abstractC3286A);
    }
}
