package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ب */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4175 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4154 f32112;

    public C4175(C4154 c4154) {
        this.f32112 = c4154;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        boolean mo20896;
        C4730 c4730;
        C4058 c4058 = this.f32112.f31948.f31927;
        if (c4058 != null && (c4730 = c4058.f31612) != null) {
            c4730.f34028 = true;
            HashMap hashMap = c4730.f34034.f31763.f31613;
            Iterator it = ((hashMap == null || hashMap.isEmpty()) ? new ArrayList() : new ArrayList(hashMap.values())).iterator();
            while (true) {
                if (!it.hasNext()) {
                    c4730.m21001(false);
                    break;
                }
                EnumC4125 enumC4125 = ((C4123) it.next()).f31879;
                if (enumC4125 == EnumC4125.f31893 || enumC4125 == EnumC4125.f31892 || enumC4125 == EnumC4125.f31894) {
                    break;
                }
            }
        }
        synchronized (this.f32112.f31948) {
            mo20896 = AbstractC4622.m20895().mo20896();
        }
        if (mo20896) {
            C4145.m20666(this.f32112.f31948);
        }
    }
}
