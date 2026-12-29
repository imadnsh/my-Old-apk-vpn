package com.ironsource.adqualitysdk.sdk.p016i;

import android.webkit.WebView;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.I0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3792I0 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C3798L0 f30612;

    /* renamed from: ﻛ */
    public final /* synthetic */ boolean f30613;

    /* renamed from: ｋ */
    public final /* synthetic */ String f30614;

    /* renamed from: ﾇ */
    public final /* synthetic */ WebView f30615;

    public C3792I0(C3798L0 c3798l0, WebView webView, String str, boolean z) {
        this.f30612 = c3798l0;
        this.f30615 = webView;
        this.f30614 = str;
        this.f30613 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        AbstractViewOnLayoutChangeListenerC3800M0 abstractViewOnLayoutChangeListenerC3800M0 = this.f30612.f30626;
        if (abstractViewOnLayoutChangeListenerC3800M0.f30633) {
            List list = abstractViewOnLayoutChangeListenerC3800M0.f30636;
            if (list == null || list.isEmpty()) {
                C3798L0 c3798l0 = this.f30612;
                WebView webView = this.f30615;
                String str = this.f30614;
                boolean z = this.f30613;
                c3798l0.getClass();
                AbstractC3865n.m20534(new C3796K0(c3798l0, webView, str, z));
                return;
            }
            Iterator it = this.f30612.f30626.f30636.iterator();
            while (it.hasNext()) {
                if (this.f30614.startsWith((String) it.next())) {
                    C3798L0 c3798l02 = this.f30612;
                    WebView webView2 = this.f30615;
                    String str2 = this.f30614;
                    boolean z2 = this.f30613;
                    c3798l02.getClass();
                    AbstractC3865n.m20534(new C3796K0(c3798l02, webView2, str2, z2));
                    return;
                }
            }
        }
    }
}
