package com.vungle.ads.internal.embeddedbrowser;

import android.webkit.WebView;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5899c extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ WebView f41721a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5899c(WebView webView) {
        super(0);
        this.f41721a = webView;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        this.f41721a.goForward();
        return Ti2.f14964a;
    }
}
