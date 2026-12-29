package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.t2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6276t2 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Context f42582a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6276t2(Context context) {
        super(0);
        this.f42582a = context;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return ServiceLocator.f41613d.m28406a(this.f42582a).getService(InterfaceC5931a.class);
    }
}
