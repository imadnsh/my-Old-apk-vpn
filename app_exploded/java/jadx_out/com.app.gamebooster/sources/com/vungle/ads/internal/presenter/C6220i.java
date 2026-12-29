package com.vungle.ads.internal.presenter;

import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.presenter.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6220i extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6235u f42413a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6220i(C6235u c6235u) {
        super(0);
        this.f42413a = c6235u;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C6235u c6235u = this.f42413a;
        C6204a c6204a = c6235u.f42448i;
        if (c6204a != null) {
            c6204a.m28227a("open", "adClick", c6235u.f42442c.f42219a);
        }
        return Ti2.f14964a;
    }
}
