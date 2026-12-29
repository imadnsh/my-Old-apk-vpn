package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adjust.sdk.Constants;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.google.android.gms.internal.ads.zzbiw;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5383v8;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.MA2;
import p000.Mr2;
import p000.Or2;
import p000.Rr2;

@SuppressLint({"ViewConstructor"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcnc extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, zzcly {
    public static final /* synthetic */ int zza = 0;
    private final String zzA;
    private zzcnf zzB;
    private boolean zzC;
    private boolean zzD;
    private zzbmt zzE;
    private zzbmq zzF;
    private zzbhe zzG;
    private int zzH;
    private int zzI;
    private zzbkd zzJ;
    private final zzbkd zzK;
    private zzbkd zzL;
    private final zzbke zzM;
    private int zzN;
    private com.google.android.gms.ads.internal.overlay.zzm zzO;
    private boolean zzP;
    private final com.google.android.gms.ads.internal.util.zzci zzQ;
    private int zzR;
    private int zzS;
    private int zzT;
    private int zzU;
    private int zzV;
    private Map zzW;
    private final WindowManager zzX;
    private final zzbiq zzY;
    private boolean zzZ;
    private final AtomicBoolean zzaa;
    private final zzcob zzb;
    private final zzbbo zzc;
    private final zzfmn zzd;
    private final zzbky zze;
    private final VersionInfoParcel zzf;
    private com.google.android.gms.ads.internal.zzn zzg;
    private final com.google.android.gms.ads.internal.zza zzh;
    private final DisplayMetrics zzi;
    private final float zzj;
    private zzflq zzk;
    private zzflt zzl;
    private boolean zzm;
    private boolean zzn;
    private zzcmj zzo;
    private com.google.android.gms.ads.internal.overlay.zzm zzp;
    private zzemy zzq;
    private zzemw zzr;
    private zzcoj zzs;
    private final String zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private Boolean zzy;
    private boolean zzz;

    public zzcnc(zzcob zzcobVar, zzcoj zzcojVar, String str, boolean z, boolean z2, zzbbo zzbboVar, zzbky zzbkyVar, VersionInfoParcel versionInfoParcel, zzbkg zzbkgVar, com.google.android.gms.ads.internal.zzn zznVar, com.google.android.gms.ads.internal.zza zzaVar, zzbiq zzbiqVar, zzflq zzflqVar, zzflt zzfltVar, zzfmn zzfmnVar) {
        super(zzcobVar);
        zzflt zzfltVar2;
        this.zzm = false;
        this.zzn = false;
        this.zzz = true;
        this.zzA = "";
        this.zzR = -1;
        this.zzS = -1;
        this.zzT = -1;
        this.zzU = -1;
        this.zzV = -1;
        this.zzaa = new AtomicBoolean(false);
        this.zzb = zzcobVar;
        this.zzs = zzcojVar;
        this.zzt = str;
        this.zzw = z;
        this.zzc = zzbboVar;
        this.zzd = zzfmnVar;
        this.zze = zzbkyVar;
        this.zzf = versionInfoParcel;
        this.zzg = zznVar;
        this.zzh = zzaVar;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.zzX = windowManager;
        com.google.android.gms.ads.internal.zzt.zzc();
        DisplayMetrics zzv = com.google.android.gms.ads.internal.util.zzs.zzv(windowManager);
        this.zzi = zzv;
        this.zzj = zzv.density;
        this.zzY = zzbiqVar;
        this.zzk = zzflqVar;
        this.zzl = zzfltVar;
        this.zzQ = new com.google.android.gms.ads.internal.util.zzci(zzcobVar.zzb(), this, this, null);
        this.zzZ = false;
        setBackgroundColor(0);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznw)).booleanValue()) {
            setSoundEffectsEnabled(false);
        }
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to enable Javascript.", e);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznv)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpl)).booleanValue()) {
            settings.setGeolocationEnabled(false);
        }
        settings.setUserAgentString(com.google.android.gms.ads.internal.zzt.zzc().zze(zzcobVar, versionInfoParcel.afmaVersion));
        com.google.android.gms.ads.internal.zzt.zzc();
        com.google.android.gms.ads.internal.util.zzs.zzp(getContext(), settings);
        setDownloadListener(this);
        zzbc();
        AdMobNetworkBridge.webviewAddJavascriptInterface(this, new zzcnk(this, new zzcnj() { // from class: com.google.android.gms.internal.ads.zzcni
            @Override // com.google.android.gms.internal.ads.zzcnj
            public final /* synthetic */ void zza(Uri uri) {
                zzcmj zzaS = ((zzcnc) zzcly.this).zzaS();
                if (zzaS != null) {
                    zzaS.zzQ(uri);
                } else {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzf("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
                }
            }
        }), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        zzbh();
        zzbke zzbkeVar = new zzbke(new zzbkg(true, "make_wv", this.zzt));
        this.zzM = zzbkeVar;
        zzbkeVar.zzc().zza(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue() && (zzfltVar2 = this.zzl) != null && zzfltVar2.zzb != null) {
            zzbkeVar.zzc().zzd("gqi", this.zzl.zzb);
        }
        zzbkeVar.zzc();
        zzbkd zzf = zzbkg.zzf();
        this.zzK = zzf;
        zzbkeVar.zza("native:view_create", zzf);
        this.zzL = null;
        this.zzJ = null;
        com.google.android.gms.ads.internal.util.zzce.zza().zzb(zzcobVar);
        com.google.android.gms.ads.internal.zzt.zzh().zzk();
    }

    /* renamed from: safedk_webview_zzcnc_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100 */
    private void m16346xc7e32ea4(String p1, String p2, String p3, String p4, String p5) {
        Logger.m26786d("AdMobNetwork|SafeDK: Partial-Network> Lcom/google/android/gms/internal/ads/zzcnc;->safedk_webview_zzcnc_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        String str = p2;
        try {
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
                Logger.m26788d("SafeDKNetwork", "webviewLoadDataWithBaseURL: ", p1, ", WebView address : ", toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()), ", SDK_PACKAGE_NAME = ", C5666h.f41169h);
                CreativeInfoManager.m25889a(p1, str, this, C5666h.f41169h);
                SafeDKWebAppInterface.m26665a(C5666h.f41169h, (WebView) this, str, true);
            }
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(C5666h.f41169h);
            if (m25939j != null) {
                str = m25939j.mo25772a(this, p1, str);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadDataWithBaseURL exception", th);
        }
        super.loadDataWithBaseURL(p1, str, p3, p4, p5);
    }

    /* renamed from: safedk_webview_zzcnc_webviewLoadData_172d49d32092f6f80826f3dca3960029 */
    private void m16347x267b2b61(String p1, String p2, String p3) {
        Logger.m26786d("AdMobNetwork|SafeDK: Partial-Network> Lcom/google/android/gms/internal/ads/zzcnc;->safedk_webview_zzcnc_webviewLoadData_172d49d32092f6f80826f3dca3960029(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        try {
            boolean z = SafeDK.getInstance() != null && SafeDK.getInstance().m25143p();
            Logger.m26788d("SafeDKNetwork", "webviewLoadData invoked, WebView address : ", this, ", isSafeDKInitialized = ", Boolean.valueOf(z), ", SDK_PACKAGE_NAME = ", C5666h.f41169h);
            if (z) {
                CreativeInfoManager.m25889a((String) null, p1, this, C5666h.f41169h);
                SafeDKWebAppInterface.m26665a(C5666h.f41169h, (WebView) this, p1, true);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadData exception", th);
        }
        super.loadData(p1, p2, p3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: safedk_webview_zzcnc_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e, reason: merged with bridge method [inline-methods] */
    public void zzaV(String p1) {
        Logger.m26786d("AdMobNetwork|SafeDK: Partial-Network> Lcom/google/android/gms/internal/ads/zzcnc;->safedk_webview_zzcnc_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(Ljava/lang/String;)V");
        try {
            Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2. url: ", p1, ", WebView address : ", toString(), ", SDK_PACKAGE_NAME = ", C5666h.f41169h);
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
                if (!TextUtils.isEmpty(p1) && !p1.startsWith("javascript:")) {
                    NetworkBridge.logWebviewLoadURLRequest(C5666h.f41169h, this, p1);
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(C5666h.f41169h);
                    if (m25939j != null && m25939j.mo25822d().m25998b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION)) {
                        CreativeInfoManager.m25889a(p1, (String) null, this, C5666h.f41169h);
                    }
                    SafeDKWebAppInterface.m26665a(C5666h.f41169h, (WebView) this, p1, true);
                }
                Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2 loadUrl url is null or a javascript command : ", p1);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadUrl2 exception", th);
        }
        super.loadUrl(p1);
    }

    private final synchronized void zzaZ(String str) {
        final String str2 = AndroidWebViewClient.BLANK_PAGE;
        try {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable(str2) { // from class: com.google.android.gms.internal.ads.zzcmy
                private final /* synthetic */ String zzb = AndroidWebViewClient.BLANK_PAGE;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcnc.this.zzaW(this.zzb);
                }
            });
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "AdWebViewImpl.loadUrlUnsafe");
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not call loadUrl in destroy(). ", th);
        }
    }

    private final synchronized void zzba() {
        Boolean zzc = com.google.android.gms.ads.internal.zzt.zzh().zzc();
        this.zzy = zzc;
        if (zzc == null) {
            try {
                evaluateJavascript("(function(){})()", null);
                zzaQ(Boolean.TRUE);
            } catch (IllegalStateException unused) {
                zzaQ(Boolean.FALSE);
            }
        }
    }

    private final void zzbb() {
        zzbjy.zza(this.zzM.zzc(), this.zzK, "aeh2");
    }

    private final synchronized void zzbc() {
        zzflq zzflqVar = this.zzk;
        if (zzflqVar != null && zzflqVar.zzam) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Disabling hardware acceleration on an overlay.");
            zzbd();
            return;
        }
        if (!this.zzw && !this.zzs.zzg()) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Enabling hardware acceleration on an AdView.");
            zzbe();
            return;
        }
        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Enabling hardware acceleration on an overlay.");
        zzbe();
    }

    private final synchronized void zzbd() {
        try {
            if (!this.zzx) {
                setLayerType(1, null);
            }
            this.zzx = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void zzbe() {
        try {
            if (this.zzx) {
                setLayerType(0, null);
            }
            this.zzx = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void zzbf() {
        if (this.zzP) {
            return;
        }
        this.zzP = true;
        com.google.android.gms.ads.internal.zzt.zzh().zzl();
    }

    private final synchronized void zzbg() {
        try {
            Map map = this.zzW;
            if (map != null) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((zzcke) it.next()).release();
                }
            }
            this.zzW = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void zzbh() {
        zzbke zzbkeVar = this.zzM;
        if (zzbkeVar == null) {
            return;
        }
        zzbkg zzc = zzbkeVar.zzc();
        zzbjw zza2 = com.google.android.gms.ads.internal.zzt.zzh().zza();
        if (zza2 != null) {
            zza2.zzb(zzc);
        }
    }

    private final void zzbi(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(C5383v8.f38077k, true != z ? "0" : "1");
        zze("onAdVisibilityChanged", hashMap);
    }

    private final void zzbj() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqy)).booleanValue() && this.zzaa.compareAndSet(false, true)) {
            long longValue = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqz)).longValue();
            if (longValue > 0) {
                com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new zzcnb(this), longValue);
            } else {
                zzI();
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final synchronized void destroy() {
        try {
            zzbh();
            this.zzQ.zzc();
            com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.zzp;
            if (zzmVar != null) {
                zzmVar.zza();
                this.zzp.zzp();
                this.zzp = null;
            }
            this.zzq = null;
            this.zzr = null;
            this.zzo.zzF();
            this.zzG = null;
            this.zzg = null;
            setOnClickListener(null);
            setOnTouchListener(null);
            if (this.zzv) {
                return;
            }
            com.google.android.gms.ads.internal.zzt.zzB().zza(this);
            zzbg();
            this.zzv = true;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmA)).booleanValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("Destroying the WebView immediately...");
                zzY();
                return;
            }
            Activity zzb = this.zzb.zzb();
            if (zzb != null && zzb.isDestroyed()) {
                com.google.android.gms.ads.internal.util.zze.zza("Destroying the WebView immediately...");
                zzY();
            } else {
                com.google.android.gms.ads.internal.util.zze.zza("Initiating WebView self destruct sequence in 3...");
                com.google.android.gms.ads.internal.util.zze.zza("Loading blank page in WebView, 2...");
                zzaZ(AndroidWebViewClient.BLANK_PAGE);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41169h, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(final String str, final ValueCallback valueCallback) {
        if (zzX()) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#004 The webview is destroyed. Ignoring action.", null);
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmB)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.evaluateJavascript(str, valueCallback);
        } else {
            zzcgv.zzf.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcna
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcnc.this.zzaU(str, valueCallback);
                }
            });
        }
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                try {
                    if (!this.zzv) {
                        this.zzo.zzF();
                        com.google.android.gms.ads.internal.zzt.zzB().zza(this);
                        zzbg();
                        zzbf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final synchronized void loadData(String str, String str2, String str3) {
        if (!zzX()) {
            m16347x267b2b61(str, str2, str3);
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        try {
            try {
                if (!zzX()) {
                    m16346xc7e32ea4(str, str2, str3, str4, str5);
                } else {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final synchronized void loadUrl(final String str) {
        if (zzX()) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        try {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcnc.this.zzaV(str);
                }
            });
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "AdWebViewImpl.loadUrl");
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not call loadUrl. ", th);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            if (!zzX()) {
                this.zzQ.zzd();
            }
            if (this.zzZ) {
                onResume();
                this.zzZ = false;
            }
            boolean z = this.zzC;
            zzcmj zzcmjVar = this.zzo;
            if (zzcmjVar != null && zzcmjVar.zzl()) {
                if (!this.zzD) {
                    this.zzo.zzo();
                    this.zzo.zzp();
                    this.zzD = true;
                }
                zzaM();
                z = true;
            }
            zzbi(z);
            if (z) {
                zzbj();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        zzcmj zzcmjVar;
        synchronized (this) {
            try {
                if (!zzX()) {
                    this.zzQ.zze();
                }
                super.onDetachedFromWindow();
                if (this.zzD && (zzcmjVar = this.zzo) != null && zzcmjVar.zzl() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                    this.zzo.zzo();
                    this.zzo.zzp();
                    this.zzD = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzbi(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmS)).booleanValue() && getContext() != null) {
                intent.setPackage(getContext().getPackageName());
            }
            com.google.android.gms.ads.internal.zzt.zzc();
            com.google.android.gms.ads.internal.util.zzs.zzY(getContext(), intent);
        } catch (ActivityNotFoundException e) {
            String m35722h = AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(str4).length()), "Couldn't find an Activity to view url/mimetype: ", str, " / ", str4);
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd(m35722h);
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(str)));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (zzX()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zzaM = zzaM();
        com.google.android.gms.ads.internal.overlay.zzm zzL = zzL();
        if (zzL == null || !zzaM) {
            return;
        }
        zzL.zzB();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e7 A[Catch: all -> 0x000d, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:9:0x0010, B:11:0x0016, B:13:0x001a, B:16:0x0024, B:18:0x002c, B:21:0x0031, B:23:0x0039, B:25:0x004b, B:28:0x0050, B:30:0x0057, B:33:0x0061, B:36:0x0066, B:39:0x0077, B:40:0x008f, B:44:0x007e, B:47:0x0083, B:51:0x009c, B:53:0x00a4, B:55:0x00b6, B:58:0x00bb, B:60:0x00d7, B:61:0x00df, B:64:0x00db, B:65:0x00e4, B:67:0x00ec, B:70:0x00f7, B:77:0x011b, B:79:0x0122, B:82:0x0129, B:84:0x013b, B:86:0x0149, B:89:0x0156, B:93:0x015b, B:95:0x01d0, B:96:0x01d3, B:98:0x01da, B:103:0x01e7, B:105:0x01ed, B:106:0x01f0, B:108:0x01f4, B:109:0x01fd, B:115:0x0208), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013b A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:9:0x0010, B:11:0x0016, B:13:0x001a, B:16:0x0024, B:18:0x002c, B:21:0x0031, B:23:0x0039, B:25:0x004b, B:28:0x0050, B:30:0x0057, B:33:0x0061, B:36:0x0066, B:39:0x0077, B:40:0x008f, B:44:0x007e, B:47:0x0083, B:51:0x009c, B:53:0x00a4, B:55:0x00b6, B:58:0x00bb, B:60:0x00d7, B:61:0x00df, B:64:0x00db, B:65:0x00e4, B:67:0x00ec, B:70:0x00f7, B:77:0x011b, B:79:0x0122, B:82:0x0129, B:84:0x013b, B:86:0x0149, B:89:0x0156, B:93:0x015b, B:95:0x01d0, B:96:0x01d3, B:98:0x01da, B:103:0x01e7, B:105:0x01ed, B:106:0x01f0, B:108:0x01f4, B:109:0x01fd, B:115:0x0208), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015b A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:9:0x0010, B:11:0x0016, B:13:0x001a, B:16:0x0024, B:18:0x002c, B:21:0x0031, B:23:0x0039, B:25:0x004b, B:28:0x0050, B:30:0x0057, B:33:0x0061, B:36:0x0066, B:39:0x0077, B:40:0x008f, B:44:0x007e, B:47:0x0083, B:51:0x009c, B:53:0x00a4, B:55:0x00b6, B:58:0x00bb, B:60:0x00d7, B:61:0x00df, B:64:0x00db, B:65:0x00e4, B:67:0x00ec, B:70:0x00f7, B:77:0x011b, B:79:0x0122, B:82:0x0129, B:84:0x013b, B:86:0x0149, B:89:0x0156, B:93:0x015b, B:95:0x01d0, B:96:0x01d3, B:98:0x01da, B:103:0x01e7, B:105:0x01ed, B:106:0x01f0, B:108:0x01f4, B:109:0x01fd, B:115:0x0208), top: B:2:0x0001 }] */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    @android.annotation.SuppressLint({"DrawAllocation"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void onMeasure(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcnc.onMeasure(int, int):void");
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final void onPause() {
        if (zzX()) {
            return;
        }
        try {
            super.onPause();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzow)).booleanValue() && Or2.m5410b("MUTE_AUDIO")) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Muting webview");
                boolean z = Mr2.f9699a;
                if (!Rr2.f13409l.mo2325b()) {
                    throw Rr2.m6480a();
                }
                Mr2.m4832b(this).f51195a.setAudioMuted(true);
            }
        } catch (Exception e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Could not pause webview.", e);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoz)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewImpl.onPause");
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final void onResume() {
        if (zzX()) {
            return;
        }
        try {
            super.onResume();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzow)).booleanValue() && Or2.m5410b("MUTE_AUDIO")) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Unmuting webview");
                boolean z = Mr2.f9699a;
                if (!Rr2.f13409l.mo2325b()) {
                    throw Rr2.m6480a();
                }
                Mr2.m4832b(this).f51195a.setAudioMuted(false);
            }
        } catch (Exception e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Could not resume webview.", e);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoz)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdWebViewImpl.onResume");
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeG)).booleanValue() && this.zzo.zzm();
        if ((!this.zzo.zzl() || this.zzo.zzn()) && !z) {
            zzbbo zzbboVar = this.zzc;
            if (zzbboVar != null) {
                zzbboVar.zzc(motionEvent);
            }
            zzbky zzbkyVar = this.zze;
            if (zzbkyVar != null) {
                zzbkyVar.zza(motionEvent);
            }
        } else {
            synchronized (this) {
                try {
                    zzbmt zzbmtVar = this.zzE;
                    if (zzbmtVar != null) {
                        zzbmtVar.zzb(motionEvent);
                    }
                } finally {
                }
            }
        }
        if (zzX()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcly
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof zzcmj) {
            this.zzo = (zzcmj) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (zzX()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Could not stop loading webview.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzA(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzB(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzclp
    public final zzflq zzC() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final WebView zzD() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcnu
    public final View zzE() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final List zzF() {
        return new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzG() {
        zzbb();
        HashMap hashMap = new HashMap(1);
        hashMap.put("version", this.zzf.afmaVersion);
        zze("onhide", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzH(int i) {
        if (i == 0) {
            zzbke zzbkeVar = this.zzM;
            zzbjy.zza(zzbkeVar.zzc(), this.zzK, "aebb2");
        }
        zzbb();
        zzbke zzbkeVar2 = this.zzM;
        zzbkeVar2.zzc();
        zzbkeVar2.zzc().zzd("close_type", String.valueOf(i));
        HashMap hashMap = new HashMap(2);
        hashMap.put("closetype", String.valueOf(i));
        hashMap.put("version", this.zzf.afmaVersion);
        zze("onhide", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzI() {
        if (this.zzJ == null) {
            zzbke zzbkeVar = this.zzM;
            zzbjy.zza(zzbkeVar.zzc(), this.zzK, "aes2");
            zzbkeVar.zzc();
            zzbkd zzf = zzbkg.zzf();
            this.zzJ = zzf;
            zzbkeVar.zza("native:view_show", zzf);
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("version", this.zzf.afmaVersion);
        zze("onshow", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzJ() {
        HashMap hashMap = new HashMap(3);
        hashMap.put("app_muted", String.valueOf(com.google.android.gms.ads.internal.zzt.zzi().zzd()));
        hashMap.put("app_volume", String.valueOf(com.google.android.gms.ads.internal.zzt.zzi().zzb()));
        hashMap.put("device_volume", String.valueOf(com.google.android.gms.ads.internal.util.zzaa.zze(getContext())));
        zze("volume", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final Context zzK() {
        return this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized com.google.android.gms.ads.internal.overlay.zzm zzL() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized com.google.android.gms.ads.internal.overlay.zzm zzM() {
        return this.zzO;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcnr
    public final synchronized zzcoj zzN() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized String zzO() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final /* synthetic */ zzcnx zzP() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final WebViewClient zzQ() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzR() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcns
    public final zzbbo zzS() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final zzfmn zzT() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized zzemy zzU() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized zzemw zzV() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzW() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzX() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzY() {
        com.google.android.gms.ads.internal.util.zze.zza("Destroying WebView!");
        zzbf();
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcmw(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzZ() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zza(String str) {
        zzaP(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final boolean zzaA(final boolean z, final int i) {
        destroy();
        zzbip zzbipVar = new zzbip() { // from class: com.google.android.gms.internal.ads.zzcmz
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                int i2 = zzcnc.zza;
                zzbiw.zzbl.zza zzq = zzbiw.zzbl.zzq();
                boolean zzb = zzq.zzb();
                boolean z2 = z;
                if (zzb != z2) {
                    zzq.zzc(z2);
                }
                zzq.zzg(i);
                zzaVar.zzal(zzq.zzbu());
            }
        };
        zzbiq zzbiqVar = this.zzY;
        zzbiqVar.zzb(zzbipVar);
        zzbiqVar.zzc(10003);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final boolean zzaB() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcng
    public final zzflt zzaC() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzaD(zzflq zzflqVar, zzflt zzfltVar) {
        this.zzk = zzflqVar;
        this.zzl = zzfltVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzaE(boolean z, int i) {
        if (z) {
            try {
                setBackgroundColor(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.zzp;
        if (zzmVar != null) {
            zzmVar.zzt(z, i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final ListenableFuture zzaF() {
        zzbky zzbkyVar = this.zze;
        return zzbkyVar == null ? zzheh.zza(null) : zzbkyVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzaG(boolean z) {
        this.zzZ = true;
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaH(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z, boolean z2, String str) {
        this.zzo.zzv(zzcVar, z, z2, str);
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaI(boolean z, int i, boolean z2) {
        this.zzo.zzx(z, i, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaJ(boolean z, int i, String str, boolean z2, boolean z3) {
        this.zzo.zzy(z, i, str, z2, z3);
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaK(boolean z, int i, String str, String str2, boolean z2) {
        this.zzo.zzz(z, i, str, str2, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zzaL(String str, String str2, int i) {
        this.zzo.zzw(str, str2, 14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
    
        if (r10.zzV != r9) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a5, code lost:
    
        if (r10.zzV != r9) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzaM() {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.zzcmj r0 = r10.zzo
            boolean r0 = r0.zzk()
            r1 = 0
            if (r0 != 0) goto L13
            com.google.android.gms.internal.ads.zzcmj r0 = r10.zzo
            boolean r0 = r0.zzl()
            if (r0 != 0) goto L13
            goto L88
        L13:
            com.google.android.gms.ads.internal.client.zzay.zza()
            android.util.DisplayMetrics r0 = r10.zzi
            int r2 = r0.widthPixels
            int r4 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r0, r2)
            com.google.android.gms.ads.internal.client.zzay.zza()
            int r2 = r0.heightPixels
            int r5 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r0, r2)
            com.google.android.gms.internal.ads.zzcob r2 = r10.zzb
            android.app.Activity r2 = r2.zzb()
            r3 = 1
            if (r2 == 0) goto L52
            android.view.Window r6 = r2.getWindow()
            if (r6 != 0) goto L37
            goto L52
        L37:
            com.google.android.gms.ads.internal.zzt.zzc()
            int[] r2 = com.google.android.gms.ads.internal.util.zzs.zzV(r2)
            com.google.android.gms.ads.internal.client.zzay.zza()
            r6 = r2[r1]
            int r6 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r0, r6)
            com.google.android.gms.ads.internal.client.zzay.zza()
            r2 = r2[r3]
            int r2 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r0, r2)
            r7 = r2
            goto L54
        L52:
            r6 = r4
            r7 = r5
        L54:
            com.google.android.gms.ads.internal.zzt.zzc()
            android.view.WindowManager r2 = r10.zzX
            android.view.Display r2 = r2.getDefaultDisplay()
            int r9 = r2.getRotation()
            int r2 = r10.zzS
            if (r2 != r4) goto L89
            int r2 = r10.zzR
            if (r2 != r5) goto L89
            int r2 = r10.zzT
            if (r2 != r6) goto L89
            int r2 = r10.zzU
            if (r2 != r7) goto L89
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzaM
            com.google.android.gms.internal.ads.zzbjp r8 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r8.zzd(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L88
            int r2 = r10.zzV
            if (r2 == r9) goto L88
            goto L89
        L88:
            return r1
        L89:
            int r2 = r10.zzS
            if (r2 != r4) goto La7
            int r2 = r10.zzR
            if (r2 != r5) goto La7
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzaM
            com.google.android.gms.internal.ads.zzbjp r8 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r8.zzd(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto La8
            int r2 = r10.zzV
            if (r2 == r9) goto La8
        La7:
            r1 = r3
        La8:
            r10.zzS = r4
            r10.zzR = r5
            r10.zzT = r6
            r10.zzU = r7
            r10.zzV = r9
            com.google.android.gms.internal.ads.zzbzk r3 = new com.google.android.gms.internal.ads.zzbzk
            java.lang.String r2 = ""
            r3.<init>(r10, r2)
            float r8 = r0.density
            r3.zzl(r4, r5, r6, r7, r8, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcnc.zzaM():boolean");
    }

    public final synchronized void zzaN(String str) {
        if (!zzX()) {
            loadUrl(str);
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
        }
    }

    public final synchronized void zzaO(String str, ValueCallback valueCallback) {
        if (!zzX()) {
            evaluateJavascript(str, null);
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
        }
    }

    public final void zzaP(String str) {
        if (zzaR() == null) {
            zzba();
        }
        if (zzaR().booleanValue()) {
            zzaO(str, null);
        } else {
            zzaN("javascript:".concat(str));
        }
    }

    public final void zzaQ(Boolean bool) {
        synchronized (this) {
            this.zzy = bool;
        }
        com.google.android.gms.ads.internal.zzt.zzh().zzb(bool);
    }

    public final synchronized Boolean zzaR() {
        return this.zzy;
    }

    public final zzcmj zzaS() {
        return this.zzo;
    }

    public final /* synthetic */ void zzaU(String str, ValueCallback valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    public final /* synthetic */ void zzaW(String str) {
        zzaV(AndroidWebViewClient.BLANK_PAGE);
    }

    public final /* synthetic */ int zzaX() {
        return this.zzI;
    }

    public final /* synthetic */ void zzaY(int i) {
        this.zzI = i;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized boolean zzaa() {
        return this.zzH > 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzab(String str, zzbqs zzbqsVar) {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzB(str, zzbqsVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzac(String str, zzbqs zzbqsVar) {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzC(str, zzbqsVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzad(String str, Predicate predicate) {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzE(str, predicate);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzae(com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.zzp = zzmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzaf(zzcoj zzcojVar) {
        this.zzs = zzcojVar;
        requestLayout();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzag(boolean z) {
        try {
            boolean z2 = this.zzw;
            this.zzw = z;
            zzbc();
            if (z != z2) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaK)).booleanValue()) {
                    if (!this.zzs.zzg()) {
                    }
                }
                new zzbzk(this, "").zzk(true != z ? BuildConfig.FLAVOR : "expanded");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzah() {
        this.zzQ.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzai(Context context) {
        zzcob zzcobVar = this.zzb;
        zzcobVar.setBaseContext(context);
        this.zzQ.zza(zzcobVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzaj(boolean z) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.zzp;
        if (zzmVar != null) {
            zzmVar.zzs(this.zzo.zzk(), z);
        } else {
            this.zzu = z;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzak(zzemy zzemyVar) {
        this.zzq = zzemyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzal(zzemw zzemwVar) {
        this.zzr = zzemwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzam(int i) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.zzp;
        if (zzmVar != null) {
            zzmVar.zzv(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzan(com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.zzO = zzmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzao(boolean z) {
        this.zzz = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzap() {
        if (this.zzL == null) {
            zzbke zzbkeVar = this.zzM;
            zzbkeVar.zzc();
            zzbkd zzf = zzbkg.zzf();
            this.zzL = zzf;
            zzbkeVar.zza("native:view_load", zzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzaq(zzbmt zzbmtVar) {
        this.zzE = zzbmtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized zzbmt zzar() {
        return this.zzE;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzas(boolean z) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar;
        int i = this.zzH + (true != z ? -1 : 1);
        this.zzH = i;
        if (i > 0 || (zzmVar = this.zzp) == null) {
            return;
        }
        zzmVar.zzE();
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzat() {
        setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzau(String str, String str2, String str3) {
        Throwable th;
        String str4;
        try {
            try {
                if (zzX()) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("#004 The webview is destroyed. Ignoring action.");
                    return;
                }
                String str5 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaJ);
                JSONObject jSONObject = new JSONObject();
                try {
                    try {
                        jSONObject.put("version", str5);
                        jSONObject.put("sdk", "Google Mobile Ads");
                        jSONObject.put("sdkVersion", "12.4.51-000");
                        str4 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (JSONException e) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Unable to build MRAID_ENV", e);
                    str4 = null;
                }
                m16346xc7e32ea4(str, zzcnq.zza(str2, str4), "text/html", Constants.ENCODING, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzav() {
        com.google.android.gms.ads.internal.util.zze.zza("Cannot add text view to inner AdWebView");
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final void zzaw(boolean z) {
        this.zzo.zzO(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzax(zzbmq zzbmqVar) {
        this.zzF = zzbmqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized void zzay(zzbhe zzbheVar) {
        this.zzG = zzbheVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcly
    public final synchronized zzbhe zzaz() {
        return this.zzG;
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zzb(String str, JSONObject jSONObject) {
        zzc(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zzc(String str, String str2) {
        zzaP(AbstractC8432xM.m35722h(new StringBuilder(MA2.m4656e(1, String.valueOf(str2).length(), str) + 2), str, "(", str2, ");"));
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zzd(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        StringBuilder m34593k = AbstractC13186t92.m34593k("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        String sb = m34593k.toString();
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Dispatching AFMA event: ".concat(sb));
        zzaP(m34593k.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdU() {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzdU();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final void zzdk(zzbfq zzbfqVar) {
        boolean z;
        synchronized (this) {
            z = zzbfqVar.zzj;
            this.zzC = z;
        }
        zzbi(z);
        if (z) {
            zzbj();
        }
    }

    @Override // com.google.android.gms.ads.internal.zzn
    public final synchronized void zzdl() {
        com.google.android.gms.ads.internal.zzn zznVar = this.zzg;
        if (zznVar != null) {
            zznVar.zzdl();
        }
    }

    @Override // com.google.android.gms.ads.internal.zzn
    public final synchronized void zzdm() {
        com.google.android.gms.ads.internal.zzn zznVar = this.zzg;
        if (zznVar != null) {
            zznVar.zzdm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final zzcig zzdn() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzdo(boolean z) {
        this.zzo.zzM(false);
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdv() {
        zzcmj zzcmjVar = this.zzo;
        if (zzcmjVar != null) {
            zzcmjVar.zzdv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    public final void zze(String str, Map map) {
        try {
            zzd(str, com.google.android.gms.ads.internal.client.zzay.zza().zzm(map));
        } catch (JSONException unused) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final synchronized zzcnf zzh() {
        return this.zzB;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final zzbkd zzi() {
        return this.zzK;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcnl, com.google.android.gms.internal.ads.zzcir
    public final Activity zzj() {
        return this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final com.google.android.gms.ads.internal.zza zzk() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzl() {
        com.google.android.gms.ads.internal.overlay.zzm zzL = zzL();
        if (zzL != null) {
            zzL.zzD();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized String zzm() {
        return this.zzA;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized String zzn() {
        zzflt zzfltVar = this.zzl;
        if (zzfltVar == null) {
            return null;
        }
        return zzfltVar.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized void zzo(int i) {
        this.zzN = i;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized int zzp() {
        return this.zzN;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final zzbke zzq() {
        return this.zzM;
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized zzcke zzr(String str) {
        Map map = this.zzW;
        if (map == null) {
            return null;
        }
        return (zzcke) map.get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcnt, com.google.android.gms.internal.ads.zzcir
    public final VersionInfoParcel zzs() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final synchronized void zzt(String str, zzcke zzckeVar) {
        try {
            if (this.zzW == null) {
                this.zzW = new HashMap();
            }
            this.zzW.put(str, zzckeVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzu(boolean z, long j) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("success", true != z ? "0" : "1");
        hashMap.put("duration", Long.toString(j));
        zze("onCacheAccessComplete", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final void zzv(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcly, com.google.android.gms.internal.ads.zzcir
    public final synchronized void zzw(zzcnf zzcnfVar) {
        if (this.zzB == null) {
            this.zzB = zzcnfVar;
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Attempt to create multiple AdWebViewVideoControllers.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final int zzx() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final int zzy() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzcir
    public final synchronized void zzz() {
        zzbmq zzbmqVar = this.zzF;
        if (zzbmqVar != null) {
            zzbmqVar.zza();
        }
    }
}
