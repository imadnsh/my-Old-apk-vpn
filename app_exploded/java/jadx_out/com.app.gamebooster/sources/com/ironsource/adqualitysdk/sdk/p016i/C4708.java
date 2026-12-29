package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.冫 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4708 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4691 f33827;

    public C4708(C4691 c4691) {
        this.f33827 = c4691;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        Iterator it = this.f33827.f33788.iterator();
        while (it.hasNext()) {
            ISAdQualityInitListener iSAdQualityInitListener = (ISAdQualityInitListener) it.next();
            if (iSAdQualityInitListener != null) {
                iSAdQualityInitListener.adQualitySdkInitSuccess();
            }
        }
        this.f33827.f33788.clear();
    }
}
