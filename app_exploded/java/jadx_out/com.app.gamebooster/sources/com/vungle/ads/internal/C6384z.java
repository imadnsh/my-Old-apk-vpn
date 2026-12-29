package com.vungle.ads.internal;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.vungle.ads.internal.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6384z implements InterfaceC6380y {

    /* renamed from: a */
    public final /* synthetic */ BlockingQueue f42816a;

    public C6384z(LinkedBlockingQueue linkedBlockingQueue) {
        this.f42816a = linkedBlockingQueue;
    }

    @Override // com.vungle.ads.internal.InterfaceC6380y
    /* renamed from: a */
    public final void mo27620a() {
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("Failed to send ");
        m17298a.append(this.f42816a.size());
        m17298a.append(" errors");
        AbstractC6363v.m28583a("AnalyticsClient", m17298a.toString());
        AnalyticsClient.INSTANCE.getClass();
        AnalyticsClient.f41592a.addAll(this.f42816a);
    }

    @Override // com.vungle.ads.internal.InterfaceC6380y
    public final void onSuccess() {
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("Sent ");
        m17298a.append(this.f42816a.size());
        m17298a.append(" errors");
        AbstractC6363v.m28583a("AnalyticsClient", m17298a.toString());
    }
}
