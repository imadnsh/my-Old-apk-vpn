package com.vungle.ads.internal.network;

import com.vungle.ads.internal.C5847a0;
import com.vungle.ads.internal.InterfaceC6380y;

/* renamed from: com.vungle.ads.internal.network.a0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6145a0 implements InterfaceC6144a {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC6380y f42270a;

    public C6145a0(C5847a0 c5847a0) {
        this.f42270a = c5847a0;
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27864a(C6170o c6170o) {
        this.f42270a.onSuccess();
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27865a(Throwable th) {
        this.f42270a.mo27620a();
    }
}
