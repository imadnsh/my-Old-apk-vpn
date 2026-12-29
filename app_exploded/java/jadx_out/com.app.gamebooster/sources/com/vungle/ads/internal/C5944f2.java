package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.platform.InterfaceC6202f;

/* renamed from: com.vungle.ads.internal.f2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5944f2 extends AbstractC6370v1 {

    /* renamed from: b */
    public final /* synthetic */ ServiceLocator f41814b;

    public C5944f2(ServiceLocator serviceLocator) {
        this.f41814b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.AbstractC6370v1
    /* renamed from: a */
    public final Object mo27626a() {
        Object m27616a;
        Object m27616a2;
        ServiceLocator serviceLocator = this.f41814b;
        Context context = serviceLocator.f41614a;
        m27616a = serviceLocator.m27616a(InterfaceC6202f.class);
        m27616a2 = this.f41814b.m27616a(FilePreferences.class);
        return new VungleApiClient(context, (InterfaceC6202f) m27616a, (FilePreferences) m27616a2);
    }
}
