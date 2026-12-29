package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.i0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3851i0 implements InterfaceC3858k1 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3866n0 f30810;

    public C3851i0(C3866n0 c3866n0) {
        this.f30810 = c3866n0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3858k1
    /* renamed from: ﾇ */
    public final void mo20512(View view) {
        view.removeOnLayoutChangeListener(this.f30810.f30866);
        this.f30810.f30863.remove(view);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3858k1
    /* renamed from: ﾒ */
    public final void mo20513(View view) {
        view.addOnLayoutChangeListener(this.f30810.f30866);
        C3866n0 c3866n0 = this.f30810;
        c3866n0.f30863.put(view, c3866n0.f30866);
    }
}
