package com.vungle.ads.internal;

import com.vungle.ads.internal.downloader.C5878i;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.util.PathProvider;

/* renamed from: com.vungle.ads.internal.y1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6382y1 extends AbstractC6370v1 {

    /* renamed from: b */
    public final /* synthetic */ ServiceLocator f42814b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6382y1(ServiceLocator serviceLocator) {
        super(false);
        this.f42814b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.AbstractC6370v1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C5878i mo27626a() {
        return new C5878i(((C5934d) ((InterfaceC5931a) this.f42814b.m27616a(InterfaceC5931a.class))).f41796f, (PathProvider) this.f42814b.m27616a(PathProvider.class));
    }
}
