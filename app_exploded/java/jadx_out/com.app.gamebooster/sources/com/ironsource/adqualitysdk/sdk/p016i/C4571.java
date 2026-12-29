package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵤ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4571 implements InterfaceC4806 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4446 f33455;

    public C4571(C4446 c4446) {
        this.f33455 = c4446;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4806
    /* renamed from: ﾒ */
    public final void mo20549() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f33455.f32856);
            this.f33455.f32856.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
