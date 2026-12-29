package com.vungle.ads.internal.presenter;

import android.content.Context;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.signals.C6269j;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.presenter.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6233s extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Context f42436a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6233s(Context context) {
        super(0);
        this.f42436a = context;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return ServiceLocator.f41613d.m28406a(this.f42436a).getService(C6269j.class);
    }
}
