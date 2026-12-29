package com.vungle.ads.internal.presenter;

import android.webkit.WebView;
import com.vungle.ads.internal.p022ui.C6337x;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.presenter.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6228n extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6235u f42430a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6228n(C6235u c6235u) {
        super(0);
        this.f42430a = c6235u;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C6337x c6337x = this.f42430a.f42443d;
        WebView webView = c6337x.f42736m;
        if (webView != null) {
            c6337x.m28478a(webView, "window.vungle.mraidBridgeExt.notifyPresentAppStoreFailed(0)");
        }
        return Ti2.f14964a;
    }
}
