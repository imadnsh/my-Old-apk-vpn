package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.presenter.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC6208c implements InterfaceC6206b {

    /* renamed from: a */
    public final InterfaceC6206b f42400a;

    public AbstractC6208c(InterfaceC6206b interfaceC6206b) {
        AbstractC10379bz0.m10865q(interfaceC6206b, "adPlayCallback");
        this.f42400a = interfaceC6206b;
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdClick(String str) {
        this.f42400a.onAdClick(str);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdLeftApplication(String str) {
        this.f42400a.onAdLeftApplication(str);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdRewarded(String str) {
        this.f42400a.onAdRewarded(str);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public void onFailure(VungleError vungleError) {
        AbstractC10379bz0.m10865q(vungleError, "error");
        this.f42400a.onFailure(vungleError);
    }
}
