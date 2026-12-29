package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﬤ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4716 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4693 f33921;

    public C4716(C4693 c4693) {
        this.f33921 = c4693;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        ArrayList arrayList = new ArrayList(this.f33921.f33791.values());
        this.f33921.f33791.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C4733 c4733 = (C4733) it.next();
            c4733.f33781 = null;
            c4733.f34044 = null;
            AbstractC4768 m21015 = AbstractC4768.m21015();
            synchronized (m21015) {
                m21015.f34179.remove(c4733);
            }
        }
    }
}
