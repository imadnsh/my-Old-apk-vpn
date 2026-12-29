package com.ironsource.adqualitysdk.sdk.p016i;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3442Ib;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import java.util.ArrayList;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﭨ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4752 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4728 f34096;

    public C4752(C4728 c4728) {
        this.f34096 = c4728;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4728 c4728 = this.f34096;
        LevelPlayImpressionDataListener levelPlayImpressionDataListener = (LevelPlayImpressionDataListener) arrayList.get(0);
        c4728.getClass();
        AbstractC10379bz0.m10865q(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        IronLog.API.info("removing listener: ".concat(levelPlayImpressionDataListener.getClass().getSimpleName()));
        C3442Ib.f28611a.m18639b(levelPlayImpressionDataListener);
        return null;
    }
}
