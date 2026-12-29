package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ヶ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4694 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4693 f33792;

    public C4694(C4693 c4693) {
        this.f33792 = c4693;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        ArrayList arrayList = new ArrayList(this.f33792.f33789.values());
        this.f33792.f33789.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C3866n0) it.next()).m20540();
        }
    }
}
