package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5975k extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Context f41873a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5975k(Context context) {
        super(0);
        this.f41873a = context;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return ServiceLocator.f41613d.m28406a(this.f41873a).getService(InterfaceC5931a.class);
    }
}
