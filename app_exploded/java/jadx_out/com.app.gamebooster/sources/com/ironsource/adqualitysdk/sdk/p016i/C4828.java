package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import p000.AbstractC0804Lz;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﻡ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4828 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4799 f34330;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4491 f34331;

    public C4828(C4799 c4799, C4491 c4491) {
        this.f34330 = c4799;
        this.f34331 = c4491;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        int i;
        C4799 c4799 = this.f34330;
        C4510 c4510 = c4799.f34256;
        String m4595l = AbstractC0804Lz.m4595l(c4799.f34257, StringFog.decrypt("Zw==\n", "TUvKCfHyNaY=\n"), new StringBuilder());
        C4112 c4112 = c4510.f33041;
        c4112.getClass();
        try {
            i = c4112.f31850.m20635(m4595l);
        } catch (Throwable unused) {
            i = 0;
        }
        AbstractC3865n.m20533(new C4854(this, i));
    }
}
