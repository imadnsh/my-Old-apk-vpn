package com.vungle.ads.internal.presenter;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.LinkError;
import com.vungle.ads.internal.network.C6171p;
import com.vungle.ads.internal.p022ui.InterfaceC6311m;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.vungle.ads.internal.presenter.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6240z implements InterfaceC6311m {

    /* renamed from: a */
    public final /* synthetic */ C6207b0 f42470a;

    /* renamed from: b */
    public final /* synthetic */ String f42471b;

    public C6240z(C6207b0 c6207b0, String str) {
        this.f42470a = c6207b0;
        this.f42471b = str;
    }

    @Override // com.vungle.ads.internal.p022ui.InterfaceC6311m
    /* renamed from: a */
    public final void mo28246a(boolean z) {
        String sb;
        if (!z) {
            Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED;
            if (C6207b0.m28230a(this.f42470a)) {
                sb = "Fail to open deeplink";
            } else {
                StringBuilder m17298a = AbstractC3251l.m17298a("Fail to open ");
                m17298a.append(this.f42471b);
                sb = m17298a.toString();
            }
            new LinkError(reason, sb).setLogEntry$vungle_ads_release(this.f42470a.m28231a()).logErrorNoReturnValue$vungle_ads_release();
        }
        List m27948b = this.f42470a.f42386c.m27948b("deeplink.click", String.valueOf(z), null);
        if (m27948b != null) {
            C6207b0 c6207b0 = this.f42470a;
            Iterator it = m27948b.iterator();
            while (it.hasNext()) {
                C6171p c6171p = new C6171p((String) it.next());
                c6171p.f42317i = "deeplink.click";
                c6171p.f42318j = c6207b0.m28231a();
                c6207b0.m28237b().m28159a(c6171p.m28142a(), false);
            }
        }
    }
}
