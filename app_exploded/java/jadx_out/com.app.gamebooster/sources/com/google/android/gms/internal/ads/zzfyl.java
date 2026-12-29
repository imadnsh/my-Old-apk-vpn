package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfyl extends zzfyk {
    @SuppressLint({"SetJavaScriptEnabled"})
    public zzfyl(String str, WebView webView) {
        super(str);
        if (zzfxb.zza(zzfxw.zza().zzb()).zzb()) {
            webView.setWebViewClient(new zzfzr(webView.getWebViewClient()));
        }
        if (!webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        zzc(webView);
    }
}
