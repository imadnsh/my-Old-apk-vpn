package com.vungle.ads.internal;

import com.vungle.ads.BaseAdListener;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.d0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5867d0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C5976k0 f41641a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5867d0(C5976k0 c5976k0) {
        super(0);
        this.f41641a = c5976k0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        BaseAdListener adListener = this.f41641a.getAdListener();
        if (adListener != null) {
            adListener.onAdClicked(this.f41641a);
        }
        return Ti2.f14964a;
    }
}
