package com.google.android.gms.auth.api.proxy;

import com.google.android.gms.auth.api.AuthProxyOptions;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.tasks.Task;

@ShowFirstParty
@KeepForSdk
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface ProxyClient extends HasApiKey<AuthProxyOptions> {
    @KeepForSdk
    Task<String> getSpatulaHeader();

    @KeepForSdk
    Task<ProxyResponse> performProxyRequest(ProxyRequest proxyRequest);
}
