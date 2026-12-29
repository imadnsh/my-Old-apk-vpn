package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3883t extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C3889v f30909;

    /* renamed from: ｋ */
    public final /* synthetic */ EnumC3886u f30910;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f30911;

    public C3883t(C3889v c3889v, String str, EnumC3886u enumC3886u) {
        this.f30909 = c3889v;
        this.f30911 = str;
        this.f30910 = enumC3886u;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        synchronized (this.f30909) {
            this.f30909.f30923.put(this.f30911, this.f30910);
        }
    }
}
