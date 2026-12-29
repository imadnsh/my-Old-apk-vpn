package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.AbstractC13935xn2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class zzcmj extends WebViewClient implements zzcnx {
    public static final /* synthetic */ int zzc = 0;
    private zzeaw zzA;
    private zzdcx zzB;
    private boolean zzC;
    private boolean zzD;
    private int zzE;
    private boolean zzF;
    private final zzemc zzH;
    private View.OnAttachStateChangeListener zzI;
    protected final zzcly zza;
    protected zzcer zzb;
    private final zzbiq zzd;
    private com.google.android.gms.ads.internal.client.zza zzg;
    private com.google.android.gms.ads.internal.overlay.zzr zzh;
    private zzcnv zzi;
    private zzcnw zzj;
    private zzbpi zzk;
    private zzbpk zzl;
    private zzdmj zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private com.google.android.gms.ads.internal.overlay.zzad zzw;
    private zzbzj zzx;
    private com.google.android.gms.ads.internal.zzb zzy;
    private final HashMap zze = new HashMap();
    private final Object zzf = new Object();
    private int zzp = 0;
    private String zzq = "";
    private String zzr = "";
    private zzbze zzz = null;
    private final HashSet zzG = new HashSet(Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgU)).split(",")));

    public zzcmj(zzcly zzclyVar, zzbiq zzbiqVar, boolean z, zzbzj zzbzjVar, zzbze zzbzeVar, zzemc zzemcVar) {
        this.zzd = zzbiqVar;
        this.zza = zzclyVar;
        this.zzs = z;
        this.zzx = zzbzjVar;
        this.zzH = zzemcVar;
    }

    private final void zzac(final View view, final zzcer zzcerVar, final int i) {
        if (!zzcerVar.zzc() || i <= 0) {
            return;
        }
        zzcerVar.zzd(view);
        if (zzcerVar.zzc()) {
            com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcmj.this.zzU(view, zzcerVar, i);
                }
            }, 100L);
        }
    }

    private final void zzad() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.zzI;
        if (onAttachStateChangeListener == null) {
            return;
        }
        ((View) this.zza).removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    private static WebResourceResponse zzae() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbD)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x010a, code lost:
    
        com.google.android.gms.ads.internal.zzt.zzc();
        com.google.android.gms.ads.internal.zzt.zzc();
        r0 = r13.getContentType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0118, code lost:
    
        r4 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011c, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011e, code lost:
    
        r15 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012b, code lost:
    
        com.google.android.gms.ads.internal.zzt.zzc();
        r0 = r13.getContentType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0136, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        r16 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x016e, code lost:
    
        r0 = r13.getHeaderFields();
        r1 = new java.util.HashMap(r0.size());
        r0 = r0.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0187, code lost:
    
        if (r0.hasNext() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0189, code lost:
    
        r2 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0193, code lost:
    
        if (r2.getKey() == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0199, code lost:
    
        if (r2.getValue() == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a5, code lost:
    
        if (r2.getValue().isEmpty() != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a7, code lost:
    
        r1.put(r2.getKey(), r2.getValue().get(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bd, code lost:
    
        r9 = com.google.android.gms.ads.internal.zzt.zzf().zzc(r15, r16, com.safedk.android.internal.partials.AdMobNetworkBridge.httpUrlConnectionGetResponseCode(r13), r13.getResponseMessage(), r1, com.safedk.android.internal.partials.AdMobNetworkBridge.urlConnectionGetInputStream(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013b, code lost:
    
        r0 = r0.split(";");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0140, code lost:
    
        if (r0.length != 1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0143, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0145, code lost:
    
        if (r1 >= r0.length) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0153, code lost:
    
        if (r0[r1].trim().startsWith(com.ironsource.C3597R5.f29670N) == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0155, code lost:
    
        r2 = r0[r1].trim().split("=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0162, code lost:
    
        if (r2.length <= 1) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0164, code lost:
    
        r4 = r2[1].trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x016b, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0120, code lost:
    
        r15 = r0.split(";")[0].trim();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.webkit.WebResourceResponse zzaf(java.lang.String r22, java.util.Map r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcmj.zzaf(java.lang.String, java.util.Map):android.webkit.WebResourceResponse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzag, reason: merged with bridge method [inline-methods] */
    public final void zzaa(Map map, List list, String str) {
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str3).length());
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str3);
                com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbqs) it.next()).zza(this.zza, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzah, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzY(boolean z, long j) {
        this.zza.zzu(z, j);
    }

    private static final boolean zzai(zzcly zzclyVar) {
        return zzclyVar.zzC() != null && zzclyVar.zzC().zzb();
    }

    private static final boolean zzaj(boolean z, zzcly zzclyVar) {
        return (!z || zzclyVar.zzN().zzg() || zzclyVar.zzO().equals("interstitial_mb")) ? false : true;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
        if (zzaVar != null) {
            zzaVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcmj;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(C5666h.f41169h, webView, str);
        safedk_zzcmj_onLoadResource_96d79f41133c4b4e05041c9b3465c6e2(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.zzf) {
            try {
                zzcly zzclyVar = this.zza;
                if (zzclyVar.zzX()) {
                    com.google.android.gms.ads.internal.util.zze.zza("Blank page loaded, 1...");
                    zzclyVar.zzY();
                    return;
                }
                this.zzC = true;
                zzcnw zzcnwVar = this.zzj;
                if (zzcnwVar != null) {
                    zzcnwVar.zza();
                    this.zzj = null;
                }
                zzu();
                zzcly zzclyVar2 = this.zza;
                if (zzclyVar2.zzL() != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznN)).booleanValue()) {
                        zzclyVar2.zzL().zzy(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41169h, view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcmj;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41169h, webView, i, str, str2);
        safedk_zzcmj_onReceivedError_6c2bb13b9557f8072dfed919aa6a36ca(webView, i, str, str2);
    }

    public void safedk_zzcmj_onLoadResource_96d79f41133c4b4e05041c9b3465c6e2(WebView p0, String p1) {
        com.google.android.gms.ads.internal.util.zze.zza("Loading resource: ".concat(String.valueOf(p1)));
        Uri parse = Uri.parse(p1);
        if ("gmsg".equalsIgnoreCase(parse.getScheme()) && "mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            zzQ(parse);
        }
    }

    public void safedk_zzcmj_onReceivedError_6c2bb13b9557f8072dfed919aa6a36ca(WebView p0, int p1, String p2, String p3) {
        this.zzo = true;
        this.zzp = p1;
        this.zzq = p2;
        this.zzr = p3;
    }

    /* renamed from: safedk_zzcmj_shouldInterceptRequest_70d2aa3c1bf0e8fb977e3ad508687798 */
    public WebResourceResponse m16344x4cf1832a(WebView p0, String p1) {
        return zzL(p1, Collections.EMPTY_MAP);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: safedk_zzcmj_shouldOverrideUrlLoading_66ffdcce0b222fc6269a1d89838d5a89 */
    public boolean m16345x26615a37(WebView p0, String p1) {
        com.google.android.gms.ads.internal.util.zze.zza("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(p1)));
        Uri parse = Uri.parse(p1);
        if ("gmsg".equalsIgnoreCase(parse.getScheme()) && "mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            zzQ(parse);
        } else {
            if (this.zzn && p0 == this.zza.zzD()) {
                String scheme = parse.getScheme();
                if (C5614g.f40092e.equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
                    if (zzaVar != null) {
                        zzaVar.onAdClicked();
                        zzcer zzcerVar = this.zzb;
                        if (zzcerVar != null) {
                            zzcerVar.zzb(p1);
                        }
                        this.zzg = null;
                    }
                    zzdmj zzdmjVar = this.zzm;
                    if (zzdmjVar != null) {
                        zzdmjVar.zzdv();
                        this.zzm = null;
                    }
                    return super.shouldOverrideUrlLoading(p0, p1);
                }
            }
            zzcly zzclyVar = this.zza;
            if (zzclyVar.zzD().willNotDraw()) {
                com.google.android.gms.ads.internal.util.client.zzo.zzi("AdWebView unable to handle URL: ".concat(String.valueOf(p1)));
            } else {
                try {
                    zzbbo zzS = zzclyVar.zzS();
                    zzfmn zzT = zzclyVar.zzT();
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznR)).booleanValue() || zzT == null) {
                        if (zzS != null && zzS.zza(parse)) {
                            parse = zzS.zzd(parse, zzclyVar.getContext(), (View) zzclyVar, zzclyVar.zzj());
                        }
                    } else if (zzS != null && zzS.zza(parse)) {
                        parse = zzT.zza(parse, zzclyVar.getContext(), (View) zzclyVar, zzclyVar.zzj());
                    }
                } catch (zzbbp unused) {
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Unable to append parameter to URL: ".concat(String.valueOf(p1)));
                }
                com.google.android.gms.ads.internal.zzb zzbVar = this.zzy;
                if (zzbVar == null || zzbVar.zzb()) {
                    com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", parse.toString(), null, null, null, null, null, null);
                    zzcly zzclyVar2 = this.zza;
                    zzv(zzcVar, true, false, zzclyVar2 != null ? zzclyVar2.zzn() : "");
                } else {
                    zzbVar.zzc(p1);
                }
            }
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcmj;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(C5666h.f41169h, webView, str, m16344x4cf1832a(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case EMBEDDED_BROWSER_APP_OPENED_VALUE:
            case DEEPLINK_OPEN_ATTEMPTED_VALUE:
            case ILRD_SUBSCRIPTION_RESULT_VALUE:
            case ILRD_CALLBACK_RESULT_VALUE:
            case ILRD_DELIVERY_RESULT_VALUE:
            case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
            case AD_UNPLAYED_AT_CLEANUP_VALUE:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case EMPTY_TPAT_ERROR_VALUE:
                    case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                        return true;
                    default:
                        return false;
                }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcmj;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m16345x26615a37 = m16345x26615a37(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, str, m16345x26615a37);
        return m16345x26615a37;
    }

    public final void zzA(AdOverlayInfoParcel adOverlayInfoParcel) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        zzbze zzbzeVar = this.zzz;
        boolean zzd = zzbzeVar != null ? zzbzeVar.zzd() : false;
        com.google.android.gms.ads.internal.zzt.zzb();
        com.google.android.gms.ads.internal.overlay.zzn.zza(this.zza.getContext(), adOverlayInfoParcel, !zzd, this.zzA);
        zzcer zzcerVar = this.zzb;
        if (zzcerVar != null) {
            String str = adOverlayInfoParcel.zzl;
            if (str == null && (zzcVar = adOverlayInfoParcel.zza) != null) {
                str = zzcVar.zzb;
            }
            zzcerVar.zzb(str);
        }
    }

    public final void zzB(String str, zzbqs zzbqsVar) {
        synchronized (this.zzf) {
            try {
                HashMap hashMap = this.zze;
                List list = (List) hashMap.get(str);
                if (list == null) {
                    list = new CopyOnWriteArrayList();
                    hashMap.put(str, list);
                }
                list.add(zzbqsVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzC(String str, zzbqs zzbqsVar) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.remove(zzbqsVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzD(String str) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzE(String str, Predicate predicate) {
        synchronized (this.zzf) {
            try {
                List<zzbqs> list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (zzbqs zzbqsVar : list) {
                    if (predicate.apply(zzbqsVar)) {
                        arrayList.add(zzbqsVar);
                    }
                }
                list.removeAll(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzF() {
        zzcer zzcerVar = this.zzb;
        if (zzcerVar != null) {
            zzcerVar.zzf();
            this.zzb = null;
        }
        zzad();
        synchronized (this.zzf) {
            try {
                this.zze.clear();
                this.zzg = null;
                this.zzh = null;
                this.zzi = null;
                this.zzj = null;
                this.zzk = null;
                this.zzl = null;
                this.zzn = false;
                this.zzs = false;
                this.zzt = false;
                this.zzu = false;
                this.zzw = null;
                this.zzy = null;
                this.zzx = null;
                zzbze zzbzeVar = this.zzz;
                if (zzbzeVar != null) {
                    zzbzeVar.zzb(true);
                    this.zzz = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzG(zzcnv zzcnvVar) {
        this.zzi = zzcnvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzH(zzcnw zzcnwVar) {
        this.zzj = zzcnwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final zzeaw zzI() {
        return this.zzA;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzJ(zzdcx zzdcxVar) {
        this.zzB = zzdcxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final zzdcx zzK() {
        return this.zzB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00be A[Catch: NoClassDefFoundError -> 0x0022, Exception -> 0x0025, TRY_ENTER, TryCatch #12 {Exception -> 0x0025, NoClassDefFoundError -> 0x0022, blocks: (B:3:0x000e, B:5:0x001b, B:6:0x0028, B:8:0x0038, B:11:0x003f, B:13:0x004d, B:15:0x006c, B:17:0x0085, B:19:0x009c, B:20:0x009f, B:21:0x00a2, B:24:0x00be, B:26:0x00d2, B:29:0x00ed, B:47:0x01cb, B:48:0x0181, B:50:0x02cf, B:52:0x02e3, B:54:0x02e9, B:56:0x02f7, B:71:0x024e, B:72:0x0281, B:65:0x021c, B:67:0x0150, B:88:0x00e0, B:89:0x0282, B:91:0x028c, B:93:0x0292, B:95:0x02c5), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02cf A[Catch: NoClassDefFoundError -> 0x0022, Exception -> 0x0025, TryCatch #12 {Exception -> 0x0025, NoClassDefFoundError -> 0x0022, blocks: (B:3:0x000e, B:5:0x001b, B:6:0x0028, B:8:0x0038, B:11:0x003f, B:13:0x004d, B:15:0x006c, B:17:0x0085, B:19:0x009c, B:20:0x009f, B:21:0x00a2, B:24:0x00be, B:26:0x00d2, B:29:0x00ed, B:47:0x01cb, B:48:0x0181, B:50:0x02cf, B:52:0x02e3, B:54:0x02e9, B:56:0x02f7, B:71:0x024e, B:72:0x0281, B:65:0x021c, B:67:0x0150, B:88:0x00e0, B:89:0x0282, B:91:0x028c, B:93:0x0292, B:95:0x02c5), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02e9 A[Catch: NoClassDefFoundError -> 0x0022, Exception -> 0x0025, TryCatch #12 {Exception -> 0x0025, NoClassDefFoundError -> 0x0022, blocks: (B:3:0x000e, B:5:0x001b, B:6:0x0028, B:8:0x0038, B:11:0x003f, B:13:0x004d, B:15:0x006c, B:17:0x0085, B:19:0x009c, B:20:0x009f, B:21:0x00a2, B:24:0x00be, B:26:0x00d2, B:29:0x00ed, B:47:0x01cb, B:48:0x0181, B:50:0x02cf, B:52:0x02e3, B:54:0x02e9, B:56:0x02f7, B:71:0x024e, B:72:0x0281, B:65:0x021c, B:67:0x0150, B:88:0x00e0, B:89:0x0282, B:91:0x028c, B:93:0x0292, B:95:0x02c5), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0211 A[Catch: all -> 0x01be, TryCatch #12 {all -> 0x01be, blocks: (B:42:0x01a3, B:44:0x01b5, B:46:0x01c1, B:61:0x01ff, B:63:0x0211, B:64:0x0218), top: B:28:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0282 A[Catch: NoClassDefFoundError -> 0x0022, Exception -> 0x0025, TryCatch #12 {Exception -> 0x0025, NoClassDefFoundError -> 0x0022, blocks: (B:3:0x000e, B:5:0x001b, B:6:0x0028, B:8:0x0038, B:11:0x003f, B:13:0x004d, B:15:0x006c, B:17:0x0085, B:19:0x009c, B:20:0x009f, B:21:0x00a2, B:24:0x00be, B:26:0x00d2, B:29:0x00ed, B:47:0x01cb, B:48:0x0181, B:50:0x02cf, B:52:0x02e3, B:54:0x02e9, B:56:0x02f7, B:71:0x024e, B:72:0x0281, B:65:0x021c, B:67:0x0150, B:88:0x00e0, B:89:0x0282, B:91:0x028c, B:93:0x0292, B:95:0x02c5), top: B:2:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebResourceResponse zzL(java.lang.String r21, java.util.Map r22) {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcmj.zzL(java.lang.String, java.util.Map):android.webkit.WebResourceResponse");
    }

    public final void zzM(boolean z) {
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzN() {
        synchronized (this.zzf) {
            this.zzn = false;
            this.zzs = true;
            zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcly zzclyVar = zzcmj.this.zza;
                    zzclyVar.zzah();
                    com.google.android.gms.ads.internal.overlay.zzm zzL = zzclyVar.zzL();
                    if (zzL != null) {
                        zzL.zzu();
                    }
                }
            });
        }
    }

    public final void zzO(boolean z) {
        this.zzF = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzP(int i, int i2) {
        zzbze zzbzeVar = this.zzz;
        if (zzbzeVar != null) {
            zzbzeVar.zze(i, i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzQ(Uri uri) {
        com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap hashMap = this.zze;
        String path = uri.getPath();
        List list = (List) hashMap.get(path);
        if (path == null || list == null) {
            com.google.android.gms.ads.internal.util.zze.zza("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhU)).booleanValue() || com.google.android.gms.ads.internal.zzt.zzh().zza() == null) {
                return;
            }
            final String substring = (path == null || path.length() < 2) ? "null" : path.substring(1);
            zzcgv.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmg
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    int i = zzcmj.zzc;
                    com.google.android.gms.ads.internal.zzt.zzh().zza().zze(substring);
                }
            });
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgT)).booleanValue() && this.zzG.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgV)).intValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("Parsing gmsg query params on BG thread: ".concat(path));
                zzheh.zzs(com.google.android.gms.ads.internal.zzt.zzc().zzf(uri), new zzcma(this, list, path, uri), zzcgv.zzf);
                return;
            }
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        zzaa(com.google.android.gms.ads.internal.util.zzs.zzT(uri), list, path);
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzR(boolean z) {
        synchronized (this.zzf) {
            this.zzt = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzS(boolean z) {
        synchronized (this.zzf) {
            this.zzu = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzT(boolean z) {
        synchronized (this.zzf) {
            this.zzv = z;
        }
    }

    public final /* synthetic */ void zzU(View view, zzcer zzcerVar, int i) {
        zzac(view, zzcerVar, i - 1);
    }

    public final /* synthetic */ void zzV(boolean z, long j) {
        zzY(true, j);
    }

    public final /* synthetic */ void zzZ(View view, zzcer zzcerVar, int i) {
        zzac(view, zzcerVar, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zza(int i, int i2, boolean z) {
        zzbzj zzbzjVar = this.zzx;
        if (zzbzjVar != null) {
            zzbzjVar.zzb(i, i2);
        }
        zzbze zzbzeVar = this.zzz;
        if (zzbzeVar != null) {
            zzbzeVar.zzc(i, i2, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzab(com.google.android.gms.ads.internal.client.zza zzaVar, zzbpi zzbpiVar, com.google.android.gms.ads.internal.overlay.zzr zzrVar, zzbpk zzbpkVar, com.google.android.gms.ads.internal.overlay.zzad zzadVar, boolean z, zzbqv zzbqvVar, com.google.android.gms.ads.internal.zzb zzbVar, zzbzl zzbzlVar, zzcer zzcerVar, zzelr zzelrVar, zzftx zzftxVar, zzeaw zzeawVar, zzbrp zzbrpVar, zzdmj zzdmjVar, zzbro zzbroVar, zzbrh zzbrhVar, zzbqt zzbqtVar, zzcuo zzcuoVar, zzebz zzebzVar, zzddd zzdddVar, zzdcx zzdcxVar, zzdct zzdctVar) {
        com.google.android.gms.ads.internal.zzb zzbVar2 = zzbVar == null ? new com.google.android.gms.ads.internal.zzb(this.zza.getContext(), zzcerVar, null) : zzbVar;
        zzcly zzclyVar = this.zza;
        this.zzz = new zzbze(zzclyVar, zzbzlVar);
        this.zzb = zzcerVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbM)).booleanValue()) {
            zzB("/adMetadata", new zzbph(zzbpiVar));
        }
        if (zzbpkVar != null) {
            zzB("/appEvent", new zzbpj(zzbpkVar));
        }
        zzB("/backButton", zzbqr.zzj);
        zzB("/refresh", zzbqr.zzk);
        zzB("/canOpenApp", zzbqr.zzb);
        zzB("/canOpenURLs", zzbqr.zza);
        zzB("/canOpenIntents", zzbqr.zzc);
        zzB("/close", zzbqr.zzd);
        zzB("/customClose", zzbqr.zze);
        zzB("/instrument", zzbqr.zzn);
        zzB("/delayPageLoaded", zzbqr.zzp);
        zzB("/delayPageClosed", zzbqr.zzq);
        zzB("/getLocationInfo", zzbqr.zzr);
        zzB("/log", zzbqr.zzg);
        zzB("/mraid", new zzbqz(zzbVar2, this.zzz, zzbzlVar));
        zzbzj zzbzjVar = this.zzx;
        if (zzbzjVar != null) {
            zzB("/mraidLoaded", zzbzjVar);
        }
        com.google.android.gms.ads.internal.zzb zzbVar3 = zzbVar2;
        zzB("/open", new zzbrg(zzbVar3, this.zzz, zzelrVar, zzeawVar, zzcuoVar, zzdddVar, zzdctVar));
        zzB("/precache", new zzckf());
        zzB("/touch", zzbqr.zzi);
        zzB("/video", zzbqr.zzl);
        zzB("/videoMeta", zzbqr.zzm);
        if (zzelrVar == null || zzftxVar == null) {
            zzB("/click", zzbqr.zzb(zzdmjVar, zzcuoVar));
            zzB("/httpTrack", zzbqr.zzf);
        } else {
            zzB("/click", zzfmu.zza(zzelrVar, zzftxVar, zzcuoVar, zzdmjVar));
            zzB("/httpTrack", zzfmu.zzb(zzelrVar, zzftxVar));
        }
        if (com.google.android.gms.ads.internal.zzt.zzD().zzb(zzclyVar.getContext())) {
            Map hashMap = new HashMap();
            if (zzclyVar.zzC() != null) {
                hashMap = zzclyVar.zzC().zzaw;
            }
            zzB("/logScionEvent", new zzbqy(zzclyVar.getContext(), hashMap));
        }
        if (zzbqvVar != null) {
            zzB("/setInterstitialProperties", new zzbqu(zzbqvVar));
        }
        if (zzbrpVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue()) {
                zzB("/inspectorNetworkExtras", zzbrpVar);
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkV)).booleanValue() && zzbroVar != null) {
            zzB("/shareSheet", zzbroVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziX)).booleanValue() && zzebzVar != null) {
            zzB("/onDeviceStorageEvent", new zzbra(zzebzVar));
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzla)).booleanValue() && zzbrhVar != null) {
            zzB("/inspectorOutOfContextTest", zzbrhVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlf)).booleanValue() && zzbqtVar != null) {
            zzB("/inspectorStorage", zzbqtVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzns)).booleanValue()) {
            zzB("/bindPlayStoreOverlay", zzbqr.zzu);
            zzB("/presentPlayStoreOverlay", zzbqr.zzv);
            zzB("/expandPlayStoreOverlay", zzbqr.zzw);
            zzB("/collapsePlayStoreOverlay", zzbqr.zzx);
            zzB("/closePlayStoreOverlay", zzbqr.zzy);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzev)).booleanValue()) {
            zzB("/setPAIDPersonalizationEnabled", zzbqr.zzA);
            zzB("/resetPAID", zzbqr.zzz);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznM)).booleanValue() && zzclyVar.zzC() != null && zzclyVar.zzC().zzar) {
            zzB("/writeToLocalStorage", zzbqr.zzB);
            zzB("/clearLocalStorageKeys", zzbqr.zzC);
        }
        this.zzg = zzaVar;
        this.zzh = zzrVar;
        this.zzk = zzbpiVar;
        this.zzl = zzbpkVar;
        this.zzw = zzadVar;
        this.zzy = zzbVar3;
        this.zzm = zzdmjVar;
        this.zzA = zzeawVar;
        this.zzB = zzdcxVar;
        this.zzn = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzb(zzflq zzflqVar) {
        zzcly zzclyVar = this.zza;
        if (com.google.android.gms.ads.internal.zzt.zzD().zzb(zzclyVar.getContext())) {
            zzD("/logScionEvent");
            new HashMap();
            zzB("/logScionEvent", new zzbqy(zzclyVar.getContext(), zzflqVar.zzaw));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzc(zzcuo zzcuoVar) {
        zzD("/click");
        zzB("/click", zzbqr.zzb(this.zzm, zzcuoVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzd(zzcuo zzcuoVar, zzelr zzelrVar, zzftx zzftxVar) {
        zzD("/click");
        if (zzelrVar == null || zzftxVar == null) {
            zzB("/click", zzbqr.zzb(this.zzm, zzcuoVar));
        } else {
            zzB("/click", zzfmu.zza(zzelrVar, zzftxVar, zzcuoVar, this.zzm));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdU() {
        zzdmj zzdmjVar = this.zzm;
        if (zzdmjVar != null) {
            zzdmjVar.zzdU();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdv() {
        zzdmj zzdmjVar = this.zzm;
        if (zzdmjVar != null) {
            zzdmjVar.zzdv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zze(zzcuo zzcuoVar, zzelr zzelrVar, zzeaw zzeawVar) {
        zzD("/open");
        zzB("/open", new zzbrg(this.zzy, this.zzz, zzelrVar, zzeawVar, zzcuoVar, null, null));
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final com.google.android.gms.ads.internal.zzb zzh() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzi(com.google.android.gms.ads.internal.zzb zzbVar) {
        this.zzy = zzbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzj(zzcer zzcerVar) {
        this.zzb = zzcerVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final boolean zzk() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzs;
        }
        return z;
    }

    public final boolean zzl() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzt;
        }
        return z;
    }

    public final boolean zzm() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzu;
        }
        return z;
    }

    public final boolean zzn() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzv;
        }
        return z;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zzo() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzp() {
        synchronized (this.zzf) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzq() {
        zzcer zzcerVar = this.zzb;
        if (zzcerVar != null) {
            zzcly zzclyVar = this.zza;
            WebView zzD = zzclyVar.zzD();
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            if (zzD.isAttachedToWindow()) {
                zzac(zzD, zzcerVar, 10);
                return;
            }
            zzad();
            zzclz zzclzVar = new zzclz(this, zzcerVar);
            this.zzI = zzclzVar;
            ((View) zzclyVar).addOnAttachStateChangeListener(zzclzVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzr() {
        synchronized (this.zzf) {
        }
        this.zzE++;
        zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzs() {
        this.zzE--;
        zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcnx
    public final void zzt() {
        zzbiq zzbiqVar = this.zzd;
        if (zzbiqVar != null) {
            zzbiqVar.zzc(10005);
        }
        this.zzD = true;
        this.zzp = 10004;
        this.zzq = "Page loaded delay cancel.";
        zzu();
        this.zza.destroy();
    }

    public final void zzu() {
        if (this.zzi != null && ((this.zzC && this.zzE <= 0) || this.zzD || this.zzo)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue()) {
                zzcly zzclyVar = this.zza;
                if (zzclyVar.zzq() != null) {
                    zzbjy.zza(zzclyVar.zzq().zzc(), zzclyVar.zzi(), "awfllc");
                }
            }
            zzcnv zzcnvVar = this.zzi;
            boolean z = false;
            if (!this.zzD && !this.zzo) {
                z = true;
            }
            zzcnvVar.zza(z, this.zzp, this.zzq, this.zzr);
            this.zzi = null;
        }
        this.zza.zzap();
    }

    public final void zzv(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z, boolean z2, String str) {
        boolean z3;
        zzcly zzclyVar = this.zza;
        boolean zzW = zzclyVar.zzW();
        boolean z4 = false;
        boolean z5 = zzaj(zzW, zzclyVar) || z2;
        if (z5 || !z) {
            z3 = zzW;
            z4 = true;
        } else {
            z3 = zzW;
        }
        zzA(new AdOverlayInfoParcel(zzcVar, z5 ? null : this.zzg, z3 ? null : this.zzh, this.zzw, zzclyVar.zzs(), zzclyVar, z4 ? null : this.zzm, str));
    }

    public final void zzw(String str, String str2, int i) {
        zzemc zzemcVar = this.zzH;
        zzcly zzclyVar = this.zza;
        zzA(new AdOverlayInfoParcel(zzclyVar, zzclyVar.zzs(), str, str2, 14, zzemcVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.google.android.gms.internal.ads.zzbzy] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public final void zzx(boolean z, int i, boolean z2) {
        com.google.android.gms.ads.internal.client.zza zzaVar;
        zzdmj zzdmjVar;
        ?? r9;
        int i2;
        com.google.android.gms.ads.internal.client.zza zzaVar2;
        boolean z3;
        zzcly zzclyVar = this.zza;
        boolean zzaj = zzaj(zzclyVar.zzW(), zzclyVar);
        boolean z4 = true;
        if (!zzaj && z2) {
            z4 = false;
        }
        if (zzaj) {
            zzaVar = null;
            zzdmjVar = null;
        } else {
            zzaVar = this.zzg;
            zzdmjVar = null;
        }
        com.google.android.gms.ads.internal.overlay.zzr zzrVar = this.zzh;
        zzdmj zzdmjVar2 = zzdmjVar;
        com.google.android.gms.ads.internal.overlay.zzad zzadVar = this.zzw;
        VersionInfoParcel zzs = zzclyVar.zzs();
        zzdmj zzdmjVar3 = z4 ? zzdmjVar2 : this.zzm;
        if (zzai(zzclyVar)) {
            r9 = this.zzH;
            z3 = z;
            i2 = i;
            zzaVar2 = zzaVar;
        } else {
            r9 = zzdmjVar2;
            i2 = i;
            zzaVar2 = zzaVar;
            z3 = z;
        }
        zzA(new AdOverlayInfoParcel(zzaVar2, zzrVar, zzadVar, zzclyVar, z3, i2, zzs, zzdmjVar3, r9));
    }

    public final void zzy(boolean z, int i, String str, boolean z2, boolean z3) {
        zzcly zzclyVar = this.zza;
        boolean zzW = zzclyVar.zzW();
        boolean zzaj = zzaj(zzW, zzclyVar);
        boolean z4 = true;
        if (!zzaj && z2) {
            z4 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zzaj ? null : this.zzg;
        zzcmi zzcmiVar = zzW ? null : new zzcmi(zzclyVar, this.zzh);
        zzbpi zzbpiVar = this.zzk;
        zzemc zzemcVar = null;
        zzbpk zzbpkVar = this.zzl;
        boolean z5 = z4;
        zzcmi zzcmiVar2 = zzcmiVar;
        com.google.android.gms.ads.internal.overlay.zzad zzadVar = this.zzw;
        VersionInfoParcel zzs = zzclyVar.zzs();
        zzdmj zzdmjVar = z5 ? null : this.zzm;
        if (zzai(zzclyVar)) {
            zzemcVar = this.zzH;
        }
        zzA(new AdOverlayInfoParcel(zzaVar, zzcmiVar2, zzbpiVar, zzbpkVar, zzadVar, zzclyVar, z, i, str, zzs, zzdmjVar, zzemcVar, z3));
    }

    public final void zzz(boolean z, int i, String str, String str2, boolean z2) {
        zzcly zzclyVar = this.zza;
        boolean zzW = zzclyVar.zzW();
        boolean zzaj = zzaj(zzW, zzclyVar);
        boolean z3 = true;
        if (!zzaj && z2) {
            z3 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zzaj ? null : this.zzg;
        zzcmi zzcmiVar = zzW ? null : new zzcmi(zzclyVar, this.zzh);
        zzbpi zzbpiVar = this.zzk;
        zzemc zzemcVar = null;
        zzbpk zzbpkVar = this.zzl;
        boolean z4 = z3;
        zzcmi zzcmiVar2 = zzcmiVar;
        com.google.android.gms.ads.internal.overlay.zzad zzadVar = this.zzw;
        VersionInfoParcel zzs = zzclyVar.zzs();
        zzdmj zzdmjVar = z4 ? null : this.zzm;
        if (zzai(zzclyVar)) {
            zzemcVar = this.zzH;
        }
        zzA(new AdOverlayInfoParcel(zzaVar, zzcmiVar2, zzbpiVar, zzbpkVar, zzadVar, zzclyVar, z, i, str, str2, zzs, zzdmjVar, zzemcVar));
    }
}
