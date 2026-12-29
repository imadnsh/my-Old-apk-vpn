package com.vungle.ads.internal;

import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.network.C6173r;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.util.PathProvider;

/* renamed from: com.vungle.ads.internal.c2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5865c2 extends AbstractC6370v1 {

    /* renamed from: b */
    public final /* synthetic */ ServiceLocator f41640b;

    public C5865c2(ServiceLocator serviceLocator) {
        this.f41640b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.AbstractC6370v1
    /* renamed from: a */
    public final Object mo27626a() {
        return new C6173r((VungleApiClient) this.f41640b.m27616a(VungleApiClient.class), ((C5934d) ((InterfaceC5931a) this.f41640b.m27616a(InterfaceC5931a.class))).f41791a, ((C5934d) ((InterfaceC5931a) this.f41640b.m27616a(InterfaceC5931a.class))).f41793c, (PathProvider) this.f41640b.m27616a(PathProvider.class), (C6269j) this.f41640b.m27616a(C6269j.class));
    }
}
