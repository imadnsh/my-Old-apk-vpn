package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdRetryActiveError;
import com.vungle.ads.NetworkTimeoutError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.downloader.InterfaceC5883n;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.network.C6168m;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.C6188c;
import com.vungle.ads.internal.util.PathProvider;
import java.net.SocketTimeoutException;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.load.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5994l extends AbstractC5991i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5994l(Context context, VungleApiClient vungleApiClient, C5934d c5934d, C6188c c6188c, InterfaceC5883n interfaceC5883n, PathProvider pathProvider, C5984b c5984b) {
        super(context, vungleApiClient, c5934d, c6188c, interfaceC5883n, pathProvider, c5984b);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(vungleApiClient, "vungleApiClient");
        AbstractC10379bz0.m10865q(c5934d, "sdkExecutors");
        AbstractC10379bz0.m10865q(c6188c, "omInjector");
        AbstractC10379bz0.m10865q(interfaceC5883n, "downloader");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        AbstractC10379bz0.m10865q(c5984b, "adRequest");
    }

    /* renamed from: a */
    public static final VungleError m27866a(C5994l c5994l, Throwable th) {
        c5994l.getClass();
        if (th instanceof SocketTimeoutException) {
            return new NetworkTimeoutError();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c5994l.mo27861l());
        sb.append(" request fail: ");
        sb.append(th != null ? th.getMessage() : null);
        return new NetworkUnreachable(sb.toString());
    }

    @Override // com.vungle.ads.internal.load.AbstractC5991i
    /* renamed from: i */
    public final void mo27857i() {
    }

    @Override // com.vungle.ads.internal.load.AbstractC5991i
    /* renamed from: k */
    public final void mo27859k() {
        C5984b c5984b = this.f41907g;
        VungleAdSize vungleAdSize = c5984b.f41887c;
        C6124w3 c6124w3 = c5984b.f41885a;
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        if (m27856h().m28092a(c6124w3.m28047b())) {
            m27846a(new AdRetryActiveError().setLogEntry$vungle_ads_release(m27853e()).logError$vungle_ads_release());
            return;
        }
        C6168m mo27860a = mo27860a(c6124w3.m28047b(), vungleAdSize);
        if (mo27860a != null) {
            mo27860a.m28129a(new C5993k(this, c6124w3));
            return;
        }
        m27846a(new NetworkUnreachable(mo27861l() + " is null").setLogEntry$vungle_ads_release(m27853e()).logError$vungle_ads_release());
    }

    /* renamed from: l */
    public String mo27861l() {
        return "ads";
    }

    /* renamed from: a */
    public C6168m mo27860a(String str, VungleAdSize vungleAdSize) {
        AbstractC10379bz0.m10865q(str, "placement");
        return m27856h().m28088a(str, vungleAdSize, m27850b().m27827c());
    }
}
