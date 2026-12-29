package com.vungle.ads.internal;

import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.PathProvider;

/* renamed from: com.vungle.ads.internal.k2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5978k2 extends AbstractC6370v1 {

    /* renamed from: b */
    public final /* synthetic */ ServiceLocator f41877b;

    public C5978k2(ServiceLocator serviceLocator) {
        this.f41877b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.AbstractC6370v1
    /* renamed from: a */
    public final Object mo27626a() {
        return FilePreferences.f42364d.m28194a(((C5934d) ((InterfaceC5931a) this.f41877b.m27616a(InterfaceC5931a.class))).f41791a, (PathProvider) this.f41877b.m27616a(PathProvider.class), "settings_vungle");
    }
}
