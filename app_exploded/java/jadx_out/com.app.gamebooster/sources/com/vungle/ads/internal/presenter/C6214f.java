package com.vungle.ads.internal.presenter;

import com.vungle.ads.internal.p022ui.view.InterfaceC6326f;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.presenter.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6214f extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6235u f42402a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6214f(C6235u c6235u) {
        super(0);
        this.f42402a = c6235u;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        InterfaceC6326f interfaceC6326f = this.f42402a.f42440a.f42699d;
        if (interfaceC6326f != null) {
            interfaceC6326f.close();
        }
        return Ti2.f14964a;
    }
}
