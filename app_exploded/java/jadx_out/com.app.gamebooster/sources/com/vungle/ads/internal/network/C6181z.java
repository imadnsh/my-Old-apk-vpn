package com.vungle.ads.internal.network;

import com.vungle.ads.internal.ilrd.C5957a;
import kotlin.jvm.functions.Function1;
import okhttp3.Response;

/* renamed from: com.vungle.ads.internal.network.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6181z implements InterfaceC6144a {

    /* renamed from: a */
    public final /* synthetic */ Function1 f42340a;

    public C6181z(C5957a c5957a) {
        this.f42340a = c5957a;
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27864a(C6170o c6170o) {
        Response m28136e;
        Response networkResponse;
        this.f42340a.invoke((c6170o == null || (m28136e = c6170o.m28136e()) == null || (networkResponse = m28136e.networkResponse()) == null) ? null : Integer.valueOf(networkResponse.code()));
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27865a(Throwable th) {
        this.f42340a.invoke(null);
    }
}
