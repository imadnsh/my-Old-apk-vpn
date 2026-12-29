package com.vungle.ads.internal.presenter;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.LinkError;
import com.vungle.ads.internal.model.C6050i;
import com.vungle.ads.internal.network.C6171p;
import com.vungle.ads.internal.p022ui.InterfaceC6311m;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.vungle.ads.internal.presenter.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6216g implements InterfaceC6311m {

    /* renamed from: a */
    public final /* synthetic */ C6235u f42405a;

    /* renamed from: b */
    public final /* synthetic */ String f42406b;

    public C6216g(C6235u c6235u, String str) {
        this.f42405a = c6235u;
        this.f42406b = str;
    }

    @Override // com.vungle.ads.internal.p022ui.InterfaceC6311m
    /* renamed from: a */
    public final void mo28246a(boolean z) {
        String sb;
        if (!z) {
            Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED;
            C6050i m27958k = this.f42405a.f42441b.m27958k();
            if ((m27958k != null ? m27958k.f42011D : null) != null) {
                sb = "Fail to open deeplink";
            } else {
                StringBuilder m17298a = AbstractC3251l.m17298a("Fail to open ");
                m17298a.append(this.f42406b);
                sb = m17298a.toString();
            }
            new LinkError(reason, sb).setLogEntry$vungle_ads_release(this.f42405a.m28273c()).logErrorNoReturnValue$vungle_ads_release();
        }
        List m27948b = this.f42405a.f42441b.m27948b("deeplink.click", String.valueOf(z), null);
        if (m27948b != null) {
            C6235u c6235u = this.f42405a;
            Iterator it = m27948b.iterator();
            while (it.hasNext()) {
                C6171p c6171p = new C6171p((String) it.next());
                c6171p.f42317i = "deeplink.click";
                c6171p.f42318j = c6235u.m28273c();
                c6235u.m28274d().m28159a(c6171p.m28142a(), false);
            }
        }
    }
}
