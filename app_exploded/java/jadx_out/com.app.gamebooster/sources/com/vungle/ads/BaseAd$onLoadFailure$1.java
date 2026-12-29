package com.vungle.ads;

import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BaseAd$onLoadFailure$1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ BaseAd f41474a;

    /* renamed from: b */
    public final /* synthetic */ VungleError f41475b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAd$onLoadFailure$1(BaseAd baseAd, VungleError vungleError) {
        super(0);
        this.f41474a = baseAd;
        this.f41475b = vungleError;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36849invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36849invoke() {
        BaseAdListener adListener = this.f41474a.getAdListener();
        if (adListener != null) {
            adListener.onAdFailedToLoad(this.f41474a, this.f41475b);
        }
    }
}
