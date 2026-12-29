package com.vungle.ads.internal.bidding;

import android.content.Context;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.network.VungleApiClient;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.bidding.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5859e extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Context f41628a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5859e(Context context) {
        super(0);
        this.f41628a = context;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return ServiceLocator.f41613d.m28406a(this.f41628a).getService(VungleApiClient.class);
    }
}
