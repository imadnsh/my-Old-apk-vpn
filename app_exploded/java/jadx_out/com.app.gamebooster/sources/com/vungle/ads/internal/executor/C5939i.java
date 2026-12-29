package com.vungle.ads.internal.executor;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.OutOfMemory;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.executor.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5939i extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C5940j f41804a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5939i(C5940j c5940j) {
        super(0);
        this.f41804a = c5940j;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        StringBuilder m17298a = AbstractC3251l.m17298a("submit callable error in ");
        m17298a.append(this.f41804a.m27784a());
        new OutOfMemory(m17298a.toString()).logErrorNoReturnValue$vungle_ads_release();
        return Ti2.f14964a;
    }
}
