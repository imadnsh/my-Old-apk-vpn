package com.vungle.ads.internal.embeddedbrowser;

import java.util.concurrent.FutureTask;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5918n extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ FutureTask f41766a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5918n(FutureTask futureTask) {
        super(0);
        this.f41766a = futureTask;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        this.f41766a.run();
        return Ti2.f14964a;
    }
}
