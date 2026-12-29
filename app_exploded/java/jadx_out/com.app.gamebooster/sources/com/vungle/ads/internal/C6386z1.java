package com.vungle.ads.internal;

import com.vungle.ads.internal.downloader.C5890u;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.util.PathProvider;

/* renamed from: com.vungle.ads.internal.z1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6386z1 extends AbstractC6370v1 {

    /* renamed from: b */
    public final /* synthetic */ ServiceLocator f42818b;

    public C6386z1(ServiceLocator serviceLocator) {
        this.f42818b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.AbstractC6370v1
    /* renamed from: a */
    public final Object mo27626a() {
        Object m27616a;
        Object m27616a2;
        m27616a = this.f42818b.m27616a(InterfaceC5931a.class);
        m27616a2 = this.f42818b.m27616a(PathProvider.class);
        return new C5890u((InterfaceC5931a) m27616a, (PathProvider) m27616a2);
    }
}
