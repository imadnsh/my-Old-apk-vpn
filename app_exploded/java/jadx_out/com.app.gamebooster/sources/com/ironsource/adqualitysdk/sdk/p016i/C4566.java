package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵟ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4566 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4543 f33448;

    public C4566(C4543 c4543) {
        this.f33448 = c4543;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        HashSet hashSet;
        C4535.m20880(this.f33448.f33295, true);
        C4535 c4535 = this.f33448.f33295;
        synchronized (c4535) {
            hashSet = new HashSet(c4535.f33282);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC4151) it.next()).mo20686();
        }
    }
}
