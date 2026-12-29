package com.adjust.sdk;

import com.adjust.sdk.AdjustLinkResolution;
import java.net.URL;

/* renamed from: com.adjust.sdk.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC2356g implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ URL f22934a;

    /* renamed from: b */
    public final /* synthetic */ AdjustLinkResolution.AdjustLinkResolutionCallback f22935b;

    public RunnableC2356g(URL url, AdjustLinkResolution.AdjustLinkResolutionCallback adjustLinkResolutionCallback) {
        this.f22934a = url;
        this.f22935b = adjustLinkResolutionCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustLinkResolution.requestAndResolve(this.f22934a, 0, this.f22935b);
    }
}
