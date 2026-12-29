package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﻛ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4825 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4733 f34291;

    public C4825(C4733 c4733) {
        this.f34291 = c4733;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        try {
            C4733 c4733 = this.f34291;
            c4733.f34043 = Class.forName(c4733.f34038.f34084);
            AbstractC3865n.m20532(new C4892(this));
        } catch (ClassNotFoundException e) {
            AbstractC4050.m20618(StringFog.decrypt("FqdpgbEYSB8WoFWJqRVQAyU=\n", "V8Qd6MdxPGY=\n"), StringFog.decrypt("BYENzkGwuJIzhxrPWv6z2zScX8RF9bqPM9MQxxM=\n", "QPN/oTOQ1Ps=\n") + this.f34291.f34038.f34084 + StringFog.decrypt("/L8=\n", "xp/iVYSYSCc=\n") + e.getLocalizedMessage());
        }
    }
}
