package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ۂ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4219 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4145 f32187;

    public C4219(C4145 c4145) {
        this.f32187 = c4145;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        ArrayList arrayList;
        C4145 c4145 = this.f32187;
        Iterator it = (c4145.f31934 != null ? new ArrayList(c4145.f31934) : new ArrayList()).iterator();
        while (it.hasNext()) {
            ((C4656) it.next()).m20951();
        }
        C4145 c41452 = this.f32187;
        synchronized (c41452) {
            arrayList = c41452.f31934;
        }
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f32187.f31934 = null;
        this.f32187.f31929 = null;
    }
}
