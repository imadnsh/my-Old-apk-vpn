package com.vungle.ads.internal;

import com.vungle.ads.VungleError;
import com.vungle.ads.internal.presenter.AbstractC6208c;
import com.vungle.ads.internal.presenter.InterfaceC6206b;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.l0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5980l0 extends AbstractC6208c {

    /* renamed from: b */
    public final /* synthetic */ C6001m0 f41883b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5980l0(InterfaceC6206b interfaceC6206b, C6001m0 c6001m0) {
        super(interfaceC6206b);
        this.f41883b = c6001m0;
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdEnd(String str) {
        this.f41883b.m28392a(EnumC5949h.f41822f);
        this.f42400a.onAdEnd(str);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdImpression(String str) {
        this.f41883b.m28392a(EnumC5949h.f41821e);
        this.f42400a.onAdImpression(str);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdStart(String str) {
        this.f41883b.m28392a(EnumC5949h.f41820d);
        this.f42400a.onAdStart(str);
    }

    @Override // com.vungle.ads.internal.presenter.AbstractC6208c, com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onFailure(VungleError vungleError) {
        AbstractC10379bz0.m10865q(vungleError, "error");
        this.f41883b.m28392a(EnumC5949h.f41823g);
        super.onFailure(vungleError);
    }
}
