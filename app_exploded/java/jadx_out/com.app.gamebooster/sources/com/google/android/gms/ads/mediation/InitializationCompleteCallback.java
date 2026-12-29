package com.google.android.gms.ads.mediation;

import com.google.android.gms.ads.AdError;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface InitializationCompleteCallback {
    void onInitializationFailed(AdError adError);

    @Deprecated
    void onInitializationFailed(String str);

    void onInitializationSucceeded();
}
