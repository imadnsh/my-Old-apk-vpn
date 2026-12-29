package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.executor.C5934d;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6182o extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Context f42341a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6182o(Context context) {
        super(0);
        this.f42341a = context;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return ServiceLocator.f41613d.m28406a(this.f42341a).getService(C5934d.class);
    }
}
