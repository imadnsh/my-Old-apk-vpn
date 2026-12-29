package com.vungle.ads;

import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BaseFullscreenAd$play$2$onFailure$1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ BaseFullscreenAd f41484a;

    /* renamed from: b */
    public final /* synthetic */ VungleError f41485b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFullscreenAd$play$2$onFailure$1(BaseFullscreenAd baseFullscreenAd, VungleError vungleError) {
        super(0);
        this.f41484a = baseFullscreenAd;
        this.f41485b = vungleError;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36857invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36857invoke() {
        BaseAdListener adListener = this.f41484a.getAdListener();
        if (adListener != null) {
            adListener.onAdFailedToPlay(this.f41484a, this.f41485b);
        }
    }
}
