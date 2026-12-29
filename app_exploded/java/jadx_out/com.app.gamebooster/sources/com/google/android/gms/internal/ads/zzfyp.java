package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import io.sentry.android.core.AbstractC6925S;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfyp extends zzfyk {
    private WebView zza;
    private Long zzb;
    private final Map zzc;

    public zzfyp(String str, Map map, String str2) {
        super(str);
        this.zzb = null;
        this.zzc = map;
    }

    @Override // com.google.android.gms.internal.ads.zzfyk
    public final void zza() {
        Context zzb = zzfxw.zza().zzb();
        WebView webView = new WebView(zzb);
        this.zza = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.zza.getSettings().setAllowContentAccess(false);
        this.zza.getSettings().setAllowFileAccess(false);
        this.zza.setWebViewClient((zzfxf.zza(this.zza) || !zzfxb.zza(zzb).zzb()) ? new zzfyn(this) : new zzfym(this));
        zzc(this.zza);
        zzfxy.zzl(this.zza, null);
        Map map = this.zzc;
        Iterator it = map.keySet().iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.zzb = Long.valueOf(System.nanoTime());
    }

    @Override // com.google.android.gms.internal.ads.zzfyk
    public final void zzb() {
        super.zzb();
        new Handler().postDelayed(new zzfyo(this), Math.max(4000 - (this.zzb == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.zzb.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzfyk
    public final void zzk(zzfwk zzfwkVar, zzfwi zzfwiVar) {
        JSONObject jSONObject = new JSONObject();
        Map zze = zzfwiVar.zze();
        Iterator it = zze.keySet().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzl(zzfwkVar, zzfwiVar, jSONObject);
    }

    public final /* synthetic */ boolean zzq(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String obj = renderProcessGoneDetail.toString();
        String valueOf = String.valueOf(webView);
        AbstractC6925S.m30769z("NativeBridge", AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(obj).length() + 37 + valueOf.length()), "WebView renderer gone: ", obj, " for WebView: ", valueOf));
        if (zzd() == webView) {
            AbstractC6925S.m30769z("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            zzc(null);
        }
        if (webView == null) {
            return true;
        }
        webView.destroy();
        return true;
    }

    public final /* synthetic */ WebView zzr() {
        return this.zza;
    }
}
