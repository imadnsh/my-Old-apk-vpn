package com.vungle.ads.internal.presenter;

import com.vungle.ads.internal.C6252r1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.presenter.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6239y extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6207b0 f42469a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6239y(C6207b0 c6207b0) {
        super(0);
        this.f42469a = c6207b0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C6207b0 c6207b0 = this.f42469a;
        C6204a c6204a = c6207b0.f42389f;
        if (c6204a != null) {
            c6204a.m28227a("open", "adLeftApplication", ((C6252r1) c6207b0.f42385b).m28313p());
        }
        return Ti2.f14964a;
    }
}
