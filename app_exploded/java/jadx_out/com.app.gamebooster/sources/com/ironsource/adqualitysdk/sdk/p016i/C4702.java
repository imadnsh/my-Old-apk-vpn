package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.丿 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4702 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4623 f33817;

    public C4702(C4623 c4623) {
        this.f33817 = c4623;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4623 c4623 = this.f33817;
        synchronized (c4623) {
            c4623.f33571 = true;
        }
        C4211 c4211 = this.f33817.f33575;
        if (c4211 != null) {
            c4211.mo20549();
        }
        Iterator it = new ArrayList(this.f33817.f33574).iterator();
        while (it.hasNext()) {
            ((InterfaceC4806) it.next()).mo20549();
        }
        this.f33817.f33574.clear();
        Iterator it2 = new ArrayList(this.f33817.f33573).iterator();
        while (it2.hasNext()) {
            ((InterfaceC4806) it2.next()).mo20549();
        }
    }
}
