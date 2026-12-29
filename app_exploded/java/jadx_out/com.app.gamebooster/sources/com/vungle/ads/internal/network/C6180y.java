package com.vungle.ads.internal.network;

import com.vungle.ads.internal.C6384z;
import com.vungle.ads.internal.InterfaceC6380y;

/* renamed from: com.vungle.ads.internal.network.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6180y implements InterfaceC6144a {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC6380y f42339a;

    public C6180y(C6384z c6384z) {
        this.f42339a = c6384z;
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27864a(C6170o c6170o) {
        this.f42339a.onSuccess();
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27865a(Throwable th) {
        this.f42339a.mo27620a();
    }
}
