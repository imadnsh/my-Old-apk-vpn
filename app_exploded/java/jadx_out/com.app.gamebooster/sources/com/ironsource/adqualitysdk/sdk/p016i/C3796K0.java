package com.ironsource.adqualitysdk.sdk.p016i;

import android.webkit.WebView;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.K0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3796K0 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C3798L0 f30621;

    /* renamed from: ﻛ */
    public final /* synthetic */ boolean f30622;

    /* renamed from: ｋ */
    public final /* synthetic */ String f30623;

    /* renamed from: ﾇ */
    public final /* synthetic */ WebView f30624;

    public C3796K0(C3798L0 c3798l0, WebView webView, String str, boolean z) {
        this.f30621 = c3798l0;
        this.f30624 = webView;
        this.f30623 = str;
        this.f30622 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        AbstractC3865n.m20536(new C3794J0(this, this.f30624.getOriginalUrl(), this.f30621.f30626.mo20478(this.f30624)));
    }
}
