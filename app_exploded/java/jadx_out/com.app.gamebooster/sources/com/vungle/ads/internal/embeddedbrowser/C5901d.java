package com.vungle.ads.internal.embeddedbrowser;

import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5901d extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ EmbeddedBrowserActivity f41723a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5901d(EmbeddedBrowserActivity embeddedBrowserActivity) {
        super(0);
        this.f41723a = embeddedBrowserActivity;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        this.f41723a.finish();
        return Ti2.f14964a;
    }
}
