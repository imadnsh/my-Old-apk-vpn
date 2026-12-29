package com.vungle.ads.internal;

import com.vungle.ads.BaseAdListener;
import com.vungle.ads.VungleError;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.i0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5954i0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C5976k0 f41829a;

    /* renamed from: b */
    public final /* synthetic */ VungleError f41830b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5954i0(C5976k0 c5976k0, VungleError vungleError) {
        super(0);
        this.f41829a = c5976k0;
        this.f41830b = vungleError;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        BaseAdListener adListener = this.f41829a.getAdListener();
        if (adListener != null) {
            adListener.onAdFailedToPlay(this.f41829a, this.f41830b);
        }
        return Ti2.f14964a;
    }
}
