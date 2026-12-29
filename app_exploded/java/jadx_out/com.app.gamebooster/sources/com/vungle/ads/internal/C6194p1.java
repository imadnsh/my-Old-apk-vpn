package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.p1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6194p1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Context f42362a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6194p1(Context context) {
        super(0);
        this.f42362a = context;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return ServiceLocator.f41613d.m28406a(this.f42362a).getService(InterfaceC5931a.class);
    }
}
