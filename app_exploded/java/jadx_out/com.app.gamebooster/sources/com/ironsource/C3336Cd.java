package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Cd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3336Cd extends AbstractC3344D3 {

    /* renamed from: e */
    private String f28224e;

    /* renamed from: f */
    private int f28225f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3336Cd(int i, String str, boolean z, String str2, int i2, C3354Dd c3354Dd) {
        super(i, str, z, c3354Dd);
        AbstractC10379bz0.m10865q(str, "placementName");
        AbstractC10379bz0.m10865q(str2, IronSourceConstants.EVENTS_REWARD_NAME);
        this.f28225f = i2;
        this.f28224e = str2;
    }

    /* renamed from: e */
    public final int m17929e() {
        return this.f28225f;
    }

    /* renamed from: f */
    public final String m17930f() {
        return this.f28224e;
    }

    @Override // com.ironsource.AbstractC3344D3
    public String toString() {
        return super.toString() + ", reward name: " + this.f28224e + " , amount: " + this.f28225f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3336Cd(AbstractC3344D3 abstractC3344D3) {
        super(abstractC3344D3.m18019b(), abstractC3344D3.m18020c(), abstractC3344D3.m18021d(), abstractC3344D3.m18017a());
        AbstractC10379bz0.m10865q(abstractC3344D3, "placement");
        this.f28224e = "";
    }
}
