package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.downloader.InterfaceC5883n;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.network.C6168m;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.C6188c;
import com.vungle.ads.internal.util.PathProvider;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.load.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5992j extends C5994l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5992j(Context context, VungleApiClient vungleApiClient, C5934d c5934d, C6188c c6188c, InterfaceC5883n interfaceC5883n, PathProvider pathProvider, C5984b c5984b) {
        super(context, vungleApiClient, c5934d, c6188c, interfaceC5883n, pathProvider, c5984b);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(vungleApiClient, "vungleApiClient");
        AbstractC10379bz0.m10865q(c5934d, "sdkExecutors");
        AbstractC10379bz0.m10865q(c6188c, "omInjector");
        AbstractC10379bz0.m10865q(interfaceC5883n, "downloader");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        AbstractC10379bz0.m10865q(c5984b, "adRequest");
    }

    @Override // com.vungle.ads.internal.load.C5994l
    /* renamed from: a */
    public final C6168m mo27860a(String str, VungleAdSize vungleAdSize) {
        AbstractC10379bz0.m10865q(str, "placement");
        return m27856h().m28087a(str, vungleAdSize, m27850b().m27826b(), m27850b().m27827c());
    }

    @Override // com.vungle.ads.internal.load.C5994l
    /* renamed from: l */
    public final String mo27861l() {
        return "CSB";
    }

    @Override // com.vungle.ads.internal.load.AbstractC5991i
    /* renamed from: a */
    public final VungleError mo27844a(C6071m0 c6071m0) {
        AbstractC10379bz0.m10865q(c6071m0, "adPayload");
        VungleError mo27844a = super.mo27844a(c6071m0);
        if (mo27844a != null) {
            return mo27844a;
        }
        if (c6071m0.m27960m() == null) {
            return new AdResponseEmptyError("CSB response is missing from ad payload");
        }
        return null;
    }
}
