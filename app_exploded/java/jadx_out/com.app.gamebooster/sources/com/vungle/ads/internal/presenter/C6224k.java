package com.vungle.ads.internal.presenter;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.network.C6170o;
import com.vungle.ads.internal.network.InterfaceC6144a;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;

/* renamed from: com.vungle.ads.internal.presenter.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6224k implements InterfaceC6144a {

    /* renamed from: a */
    public final /* synthetic */ C6235u f42424a;

    public C6224k(C6235u c6235u) {
        this.f42424a = c6235u;
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27864a(C6170o c6170o) {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("MRAIDPresenter", "send RI success");
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27865a(Throwable th) {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("MRAIDPresenter", "send RI Failure");
        StringBuilder m17298a = AbstractC3251l.m17298a("Error RI API calls: ");
        m17298a.append(th != null ? th.getLocalizedMessage() : null);
        new NetworkUnreachable(m17298a.toString()).setLogEntry$vungle_ads_release(this.f42424a.m28273c()).logErrorNoReturnValue$vungle_ads_release();
    }
}
