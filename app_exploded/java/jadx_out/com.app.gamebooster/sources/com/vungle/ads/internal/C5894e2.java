package com.vungle.ads.internal;

import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.task.C6284h;
import com.vungle.ads.internal.task.C6294r;
import com.vungle.ads.internal.task.InterfaceC6280d;

/* renamed from: com.vungle.ads.internal.e2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5894e2 extends AbstractC6370v1 {

    /* renamed from: b */
    public final /* synthetic */ ServiceLocator f41694b;

    public C5894e2(ServiceLocator serviceLocator) {
        this.f41694b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.AbstractC6370v1
    /* renamed from: a */
    public final Object mo27626a() {
        return new C6294r((InterfaceC6280d) this.f41694b.m27616a(InterfaceC6280d.class), ((C5934d) ((InterfaceC5931a) this.f41694b.m27616a(InterfaceC5931a.class))).f41793c, new C6284h());
    }
}
