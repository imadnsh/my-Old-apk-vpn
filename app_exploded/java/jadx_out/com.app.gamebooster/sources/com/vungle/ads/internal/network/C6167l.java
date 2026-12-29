package com.vungle.ads.internal.network;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C5115lf;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.network.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6167l implements Callback {

    /* renamed from: a */
    public final /* synthetic */ C6168m f42303a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC6144a f42304b;

    public C6167l(C6168m c6168m, InterfaceC6144a interfaceC6144a) {
        this.f42303a = c6168m;
        this.f42304b = interfaceC6144a;
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(iOException, "e");
        try {
            this.f42304b.mo27865a(iOException);
        } catch (Throwable th) {
            C6162h.m28116a(th);
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("OkHttpCall", "Cannot pass failure to callback", th);
        }
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        C6170o m28128a;
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        try {
            m28128a = this.f42303a.m28128a(response);
            try {
                this.f42304b.mo27864a(m28128a);
            } catch (Throwable th) {
                C6162h.m28116a(th);
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("OkHttpCall", "Cannot pass response to callback", th);
            }
        } catch (Throwable th2) {
            boolean z2 = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("[enqueue] Failed to parse response: ");
            m17298a.append(th2.getLocalizedMessage());
            AbstractC6363v.m28588b("OkHttpCall", m17298a.toString());
            C6162h.m28116a(th2);
            try {
                this.f42304b.mo27865a(th2);
            } catch (Throwable th3) {
                C6162h.m28116a(th3);
                boolean z3 = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("OkHttpCall", "Cannot pass failure to callback", th3);
            }
        }
    }
}
