package com.vungle.ads;

import com.vungle.ads.internal.AbstractC6295u;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"Lcom/vungle/ads/internal/u;", "invoke", "()Lcom/vungle/ads/internal/u;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BaseAd$adInternal$2 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ BaseAd f41470a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAd$adInternal$2(BaseAd baseAd) {
        super(0);
        this.f41470a = baseAd;
    }

    @Override // p000.InterfaceC13254te0
    public final AbstractC6295u invoke() {
        BaseAd baseAd = this.f41470a;
        AbstractC6295u constructAdInternal$vungle_ads_release = baseAd.constructAdInternal$vungle_ads_release(baseAd.getContext());
        constructAdInternal$vungle_ads_release.f42624m = this.f41470a.getLogEntry();
        return constructAdInternal$vungle_ads_release;
    }
}
