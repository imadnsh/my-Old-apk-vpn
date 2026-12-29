package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.乁 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4704 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4693 f33818;

    public C4704(C4693 c4693) {
        this.f33818 = c4693;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        ArrayList arrayList = new ArrayList(this.f33818.f33790.values());
        this.f33818.f33790.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ViewOnLayoutChangeListenerC3864m1 viewOnLayoutChangeListenerC3864m1 = (ViewOnLayoutChangeListenerC3864m1) it.next();
            viewOnLayoutChangeListenerC3864m1.f33781 = null;
            C4424.m20767().m20768(viewOnLayoutChangeListenerC3864m1);
        }
    }
}
