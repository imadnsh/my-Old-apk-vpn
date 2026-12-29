package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.webkit.WebView;
import com.adjust.sdk.Constants;
import com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.presenter.j0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6223j0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Context f42423a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6223j0(Context context) {
        super(0);
        this.f42423a = context;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Object m34972o;
        AtomicBoolean atomicBoolean;
        ReentrantLock reentrantLock = AbstractC6225k0.f42425a;
        try {
            LiftoffMonetizeNetworkBridge.webviewLoadData(new WebView(this.f42423a), "<html><head></head><body></body></html>", "text/html", Constants.ENCODING);
            boolean z = AbstractC6364w.f42790a;
            m34972o = Integer.valueOf(AbstractC6363v.m28583a("WebViewManager", "Prewarmed webview loaded blank html"));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("WebViewManager", "Prewarm webview failed", m31478a);
            atomicBoolean = AbstractC6225k0.f42427c;
            atomicBoolean.set(false);
        }
        return Ti2.f14964a;
    }
}
