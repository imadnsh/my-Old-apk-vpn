package com.vungle.ads.internal;

import com.vungle.ads.SdkNotInitialized;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.u2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6298u2 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6379x2 f42628a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6298u2(C6379x2 c6379x2) {
        super(0);
        this.f42628a = c6379x2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        this.f42628a.m28606a(new SdkNotInitialized("Network permissions not granted").logError$vungle_ads_release());
        return Ti2.f14964a;
    }
}
