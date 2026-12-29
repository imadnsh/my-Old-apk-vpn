package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.〱 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4676 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4623 f33766;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4806 f33767;

    public C4676(C4623 c4623, InterfaceC4806 interfaceC4806) {
        this.f33766 = c4623;
        this.f33767 = interfaceC4806;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        boolean z;
        this.f33766.f33573.add(this.f33767);
        C4623 c4623 = this.f33766;
        synchronized (c4623) {
            z = c4623.f33571;
        }
        if (z) {
            this.f33767.mo20549();
        }
    }
}
