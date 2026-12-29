package com.ironsource;

import com.ironsource.C5126m4;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.fd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4999fd implements InterfaceC4977ed {

    /* renamed from: a */
    private InterfaceC3666V2 f35065a;

    /* renamed from: b */
    private WeakReference<InterfaceC3702X2> f35066b = new WeakReference<>(null);

    /* renamed from: a */
    public final void m21743a(InterfaceC3666V2 interfaceC3666V2) {
        AbstractC10379bz0.m10865q(interfaceC3666V2, "loadListener");
        this.f35065a = interfaceC3666V2;
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerClick() {
        InterfaceC3702X2 interfaceC3702X2 = this.f35066b.get();
        if (interfaceC3702X2 != null) {
            interfaceC3702X2.onBannerClick();
        }
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerInitFailed(String str) {
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerInitSuccess() {
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerLoadFail(String str) {
        AbstractC10379bz0.m10865q(str, "description");
        InterfaceC3666V2 interfaceC3666V2 = this.f35065a;
        if (interfaceC3666V2 != null) {
            interfaceC3666V2.onBannerLoadFail(str);
        }
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerLoadSuccess(C4955da c4955da, C5402w8 c5402w8) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(c5402w8, "adContainer");
        InterfaceC3666V2 interfaceC3666V2 = this.f35065a;
        if (interfaceC3666V2 != null) {
            interfaceC3666V2.onBannerLoadSuccess(c4955da, c5402w8);
        }
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerShowSuccess() {
        InterfaceC3702X2 interfaceC3702X2 = this.f35066b.get();
        if (interfaceC3702X2 != null) {
            interfaceC3702X2.onBannerShowSuccess();
        }
    }

    /* renamed from: a */
    public final void m21744a(InterfaceC3702X2 interfaceC3702X2) {
        AbstractC10379bz0.m10865q(interfaceC3702X2, "showListener");
        this.f35066b = new WeakReference<>(interfaceC3702X2);
    }
}
