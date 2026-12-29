package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.task.C6291o;
import com.vungle.ads.internal.util.PathProvider;

/* renamed from: com.vungle.ads.internal.d2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5869d2 extends AbstractC6370v1 {

    /* renamed from: b */
    public final /* synthetic */ ServiceLocator f41646b;

    public C5869d2(ServiceLocator serviceLocator) {
        this.f41646b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.AbstractC6370v1
    /* renamed from: a */
    public final Object mo27626a() {
        Object m27616a;
        ServiceLocator serviceLocator = this.f41646b;
        Context context = serviceLocator.f41614a;
        m27616a = serviceLocator.m27616a(PathProvider.class);
        return new C6291o(context, (PathProvider) m27616a);
    }
}
