package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import p000.Or2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfxf {
    public static boolean zza(WebView webView) {
        try {
            if (!Or2.m5410b("WEB_MESSAGE_LISTENER") || !zzfxb.zza(zzfxw.zza().zzb()).zzb()) {
                return false;
            }
            zzfxe.zza(webView);
            return true;
        } catch (Exception e) {
            zzfyu.zza("Error during initialization of AttestationMessageListener", e);
            return false;
        } catch (NoClassDefFoundError unused) {
            zzfwc.zza.getClass();
            return false;
        }
    }
}
