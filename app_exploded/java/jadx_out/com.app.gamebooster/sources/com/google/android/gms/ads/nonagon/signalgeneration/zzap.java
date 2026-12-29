package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzbs;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbbo;
import com.google.android.gms.internal.ads.zzbbp;
import com.google.android.gms.internal.ads.zzbji;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbkw;
import com.google.android.gms.internal.ads.zzbll;
import com.google.android.gms.internal.ads.zzblx;
import com.google.android.gms.internal.ads.zzcau;
import com.google.android.gms.internal.ads.zzcax;
import com.google.android.gms.internal.ads.zzcfn;
import com.google.android.gms.internal.ads.zzcfp;
import com.google.android.gms.internal.ads.zzcfu;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzcoo;
import com.google.android.gms.internal.ads.zzddl;
import com.google.android.gms.internal.ads.zzdkb;
import com.google.android.gms.internal.ads.zzdwi;
import com.google.android.gms.internal.ads.zzeaf;
import com.google.android.gms.internal.ads.zzebb;
import com.google.android.gms.internal.ads.zzfmi;
import com.google.android.gms.internal.ads.zzfmn;
import com.google.android.gms.internal.ads.zzfni;
import com.google.android.gms.internal.ads.zzfrj;
import com.google.android.gms.internal.ads.zzfrt;
import com.google.android.gms.internal.ads.zzfrw;
import com.google.android.gms.internal.ads.zzftx;
import com.google.android.gms.internal.ads.zzgvq;
import com.google.android.gms.internal.ads.zzgwq;
import com.google.android.gms.internal.ads.zzhdn;
import com.google.android.gms.internal.ads.zzhdo;
import com.google.android.gms.internal.ads.zzhdy;
import com.google.android.gms.internal.ads.zzheh;
import com.google.android.gms.internal.ads.zzher;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import p000.AbstractC0411GI;
import p000.AbstractC8323vk;
import p000.AbstractC8560zI;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzap extends zzcfp {
    protected static final List zza = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));
    protected static final List zzb = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));
    protected static final List zzc = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));
    protected static final List zzd = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));
    public static final /* synthetic */ int zze = 0;
    private final List zzB;
    private final List zzC;
    private final List zzD;
    private final List zzE;
    private final zzbkw zzI;
    private final zzj zzJ;
    private final zza zzK;
    private final zzcoo zzf;
    private Context zzg;
    private final zzbbo zzh;
    private final zzfmn zzi;
    private final zzfni zzj;
    private final zzher zzk;
    private final ScheduledExecutorService zzl;
    private zzcax zzm;
    private final zzebb zzp;
    private final zzftx zzq;
    private final VersionInfoParcel zzy;
    private String zzz;
    private Point zzn = new Point();
    private Point zzo = new Point();
    private final AtomicInteger zzx = new AtomicInteger(0);
    private final AtomicBoolean zzF = new AtomicBoolean(false);
    private final AtomicBoolean zzG = new AtomicBoolean(false);
    private final AtomicInteger zzH = new AtomicInteger(0);
    private final boolean zzr = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzix)).booleanValue();
    private final boolean zzs = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziw)).booleanValue();
    private final boolean zzt = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziz)).booleanValue();
    private final boolean zzu = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziB)).booleanValue();
    private final String zzv = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziA);
    private final String zzw = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziC);
    private final String zzA = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziD);

    public zzap(zzcoo zzcooVar, Context context, zzbbo zzbboVar, zzfni zzfniVar, zzher zzherVar, ScheduledExecutorService scheduledExecutorService, zzebb zzebbVar, zzftx zzftxVar, VersionInfoParcel versionInfoParcel, zzbkw zzbkwVar, zzfmn zzfmnVar, zzj zzjVar, zza zzaVar) {
        List list;
        this.zzf = zzcooVar;
        this.zzg = context;
        this.zzh = zzbboVar;
        this.zzi = zzfmnVar;
        this.zzj = zzfniVar;
        this.zzk = zzherVar;
        this.zzl = scheduledExecutorService;
        this.zzp = zzebbVar;
        this.zzq = zzftxVar;
        this.zzy = versionInfoParcel;
        this.zzI = zzbkwVar;
        this.zzJ = zzjVar;
        this.zzK = zzaVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziE)).booleanValue()) {
            this.zzB = zzZ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziF));
            this.zzC = zzZ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziG));
            this.zzD = zzZ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziH));
            list = zzZ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziI));
        } else {
            this.zzB = zza;
            this.zzC = zzb;
            this.zzD = zzc;
            list = zzd;
        }
        this.zzE = list;
    }

    public static final /* synthetic */ Uri zzP(Uri uri, String str) {
        return !TextUtils.isEmpty(str) ? zzY(uri, "nas", str) : uri;
    }

    private final void zzQ(final List list, final IObjectWrapper iObjectWrapper, zzcau zzcauVar, boolean z) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziN)).booleanValue()) {
            try {
                zzcauVar.zzf("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
                return;
            }
        }
        zzher zzherVar = this.zzk;
        ListenableFuture submit = zzherVar.submit(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzad
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzap.this.zzn(list, iObjectWrapper);
            }
        });
        if (zzX()) {
            submit = zzheh.zzj(submit, new zzhdo() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaf
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ ListenableFuture zza(Object obj) {
                    return zzap.this.zzo((ArrayList) obj);
                }
            }, zzherVar);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Asset view map is empty.");
        }
        zzheh.zzs(submit, new zzz(this, zzcauVar, z), this.zzf.zzb());
    }

    private final void zzR(List list, final IObjectWrapper iObjectWrapper, zzcau zzcauVar, boolean z) {
        ListenableFuture submit;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziN)).booleanValue()) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("The updating URL feature is not enabled.");
            try {
                zzcauVar.zzf("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
                return;
            }
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (zzc((Uri) it.next())) {
                i2++;
            }
        }
        if (i2 > 1) {
            String valueOf = String.valueOf(list);
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Multiple google urls found: ".concat(valueOf));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final Uri uri = (Uri) it2.next();
            if (zzc(uri)) {
                zzher zzherVar = this.zzk;
                submit = zzherVar.submit(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzag
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return zzap.this.zzp(uri, iObjectWrapper);
                    }
                });
                if (zzX()) {
                    submit = zzheh.zzj(submit, new zzhdo() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzah
                        @Override // com.google.android.gms.internal.ads.zzhdo
                        public final /* synthetic */ ListenableFuture zza(Object obj) {
                            return zzap.this.zzq((Uri) obj);
                        }
                    }, zzherVar);
                } else {
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzh("Asset view map is empty.");
                }
            } else {
                String valueOf2 = String.valueOf(uri);
                int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Not a Google URL: ".concat(valueOf2));
                submit = zzheh.zza(uri);
            }
            arrayList.add(submit);
        }
        zzheh.zzs(zzheh.zzm(arrayList), new zzaa(this, zzcauVar, z), this.zzf.zzb());
    }

    private final void zzS() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlp)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzls)).booleanValue()) {
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlw)).booleanValue() && this.zzF.getAndSet(true)) {
                return;
            }
            zzw();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzT, reason: merged with bridge method [inline-methods] */
    public final void zzw() {
        zzap zzapVar;
        ListenableFuture zzc2;
        if (((Boolean) zzblx.zze.zze()).booleanValue()) {
            this.zzJ.zza();
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmT)).booleanValue()) {
            zzc2 = zzheh.zzf(new zzhdn() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzai
                @Override // com.google.android.gms.internal.ads.zzhdn
                public final /* synthetic */ ListenableFuture zza() {
                    return zzap.this.zzr();
                }
            }, zzcgv.zza);
            zzapVar = this;
        } else {
            try {
                zzapVar = this;
                try {
                    zzc2 = zzapVar.zzV(this.zzg, null, AdFormat.BANNER.name(), null, null, new Bundle()).zza();
                } catch (NullPointerException e) {
                    e = e;
                    zzc2 = zzheh.zzc(e);
                    zzheh.zzs(zzc2, new zzab(this), zzapVar.zzf.zzb());
                }
            } catch (NullPointerException e2) {
                e = e2;
                zzapVar = this;
            }
        }
        zzheh.zzs(zzc2, new zzab(this), zzapVar.zzf.zzb());
    }

    private static boolean zzU(Uri uri, List list, List list2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && path != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.contains((String) it.next())) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (host.endsWith((String) it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final zzx zzV(Context context, String str, String str2, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, Bundle bundle) {
        char c;
        zzfmi zzfmiVar = new zzfmi();
        if (BrandSafetyUtils.f38777k.equals(str2)) {
            zzfmiVar.zzj().zza(2);
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            zzfmiVar.zzj().zza(3);
        }
        zzw zzr = this.zzf.zzr();
        zzddl zzddlVar = new zzddl();
        zzddlVar.zza(context);
        if (str == null) {
            str = "adUnitId";
        }
        zzfmiVar.zzg(str);
        if (zzmVar == null) {
            zzmVar = new com.google.android.gms.ads.internal.client.zzn().zza();
        }
        zzfmiVar.zza(zzmVar);
        if (zzrVar == null) {
            switch (str2.hashCode()) {
                case -1999289321:
                    if (str2.equals("NATIVE")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -428325382:
                    if (str2.equals("APP_OPEN_AD")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 543046670:
                    if (str2.equals(BrandSafetyUtils.f38777k)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1854800829:
                    if (str2.equals("REWARDED_INTERSTITIAL")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951953708:
                    if (str2.equals("BANNER")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            zzrVar = c != 0 ? (c == 1 || c == 2) ? com.google.android.gms.ads.internal.client.zzr.zzc() : c != 3 ? c != 4 ? new com.google.android.gms.ads.internal.client.zzr() : com.google.android.gms.ads.internal.client.zzr.zzd() : com.google.android.gms.ads.internal.client.zzr.zzb() : new com.google.android.gms.ads.internal.client.zzr(context, AdSize.BANNER);
        }
        zzfmiVar.zzc(zzrVar);
        zzfmiVar.zzu(true);
        zzfmiVar.zzv(bundle);
        zzddlVar.zzb(zzfmiVar.zzB());
        zzr.zzc(zzddlVar.zze());
        zzas zzasVar = new zzas();
        zzasVar.zza(str2);
        zzr.zzb(new zzat(zzasVar, null));
        new zzdkb();
        return zzr.zza();
    }

    private final ListenableFuture zzW(final String str) {
        final zzdwi[] zzdwiVarArr = new zzdwi[1];
        ListenableFuture zzb2 = this.zzj.zzb();
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzan
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzap.this.zzt(zzdwiVarArr, str, (zzdwi) obj);
            }
        };
        zzher zzherVar = this.zzk;
        ListenableFuture zzj = zzheh.zzj(zzb2, zzhdoVar, zzherVar);
        zzj.addListener(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzae
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzap.this.zzu(zzdwiVarArr);
            }
        }, zzherVar);
        return (zzhdy) zzheh.zzg((zzhdy) zzheh.zzk((zzhdy) zzheh.zzi(zzhdy.zzw(zzj), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziO)).intValue(), TimeUnit.MILLISECONDS, this.zzl), zzal.zza, zzherVar), Exception.class, zzam.zza, zzherVar);
    }

    private final boolean zzX() {
        Map map;
        zzcax zzcaxVar = this.zzm;
        return (zzcaxVar == null || (map = zzcaxVar.zzb) == null || map.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri zzY(Uri uri, String str, String str2) {
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf("&adurl=");
        if (indexOf == -1) {
            indexOf = uri2.indexOf("?adurl=");
        }
        if (indexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i = indexOf + 1;
        StringBuilder sb = new StringBuilder(uri2.substring(0, i));
        AbstractC8323vk.m35210u(sb, str, "=", str2, C5126m4.j.f36035c);
        sb.append(uri2.substring(i));
        return Uri.parse(sb.toString());
    }

    private static final List zzZ(String str) {
        String[] split = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : split) {
            if (!zzgwq.zzc(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ zzfrt zzx(ListenableFuture listenableFuture, zzcfu zzcfuVar) {
        if (!zzfrw.zza() || !((Boolean) zzbll.zze.zze()).booleanValue()) {
            return null;
        }
        try {
            zzfrt zzb2 = ((zzx) zzheh.zzt(listenableFuture)).zzb();
            zzb2.zzb(new ArrayList(Collections.singletonList(zzcfuVar.zzb)));
            com.google.android.gms.ads.internal.client.zzm zzmVar = zzcfuVar.zzd;
            zzb2.zzc(zzmVar == null ? "" : zzmVar.zzp);
            zzb2.zzd(zzmVar.zzm);
            return zzb2;
        } catch (ExecutionException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "SignalGeneratorImpl.getConfiguredCriticalUserJourney");
            return null;
        }
    }

    public final /* synthetic */ zzftx zzA() {
        return this.zzq;
    }

    public final /* synthetic */ boolean zzB() {
        return this.zzr;
    }

    public final /* synthetic */ boolean zzC() {
        return this.zzs;
    }

    public final /* synthetic */ boolean zzD() {
        return this.zzt;
    }

    public final /* synthetic */ boolean zzE() {
        return this.zzu;
    }

    public final /* synthetic */ String zzF() {
        return this.zzv;
    }

    public final /* synthetic */ String zzG() {
        return this.zzw;
    }

    public final /* synthetic */ AtomicInteger zzH() {
        return this.zzx;
    }

    public final /* synthetic */ VersionInfoParcel zzI() {
        return this.zzy;
    }

    public final /* synthetic */ String zzJ() {
        return this.zzz;
    }

    public final /* synthetic */ void zzK(String str) {
        this.zzz = str;
    }

    public final /* synthetic */ String zzL() {
        return this.zzA;
    }

    public final /* synthetic */ AtomicBoolean zzM() {
        return this.zzG;
    }

    public final /* synthetic */ AtomicInteger zzN() {
        return this.zzH;
    }

    public final boolean zzb(Uri uri) {
        return zzU(uri, this.zzD, this.zzE);
    }

    public final boolean zzc(Uri uri) {
        return zzU(uri, this.zzB, this.zzC);
    }

    public final /* synthetic */ zzx zzd(zzcfu zzcfuVar, Bundle bundle) {
        return zzV(this.zzg, zzcfuVar.zza, zzcfuVar.zzb, zzcfuVar.zzc, zzcfuVar.zzd, bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zze(IObjectWrapper iObjectWrapper, final zzcfu zzcfuVar, zzcfn zzcfnVar) {
        ListenableFuture zza2;
        ListenableFuture zzc2;
        ListenableFuture listenableFuture;
        final Bundle bundle = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue()) {
            bundle.putLong(zzeaf.PUBLIC_API_CALL.zza(), zzcfuVar.zzd.zzz);
            bundle.putLong(zzeaf.DYNAMITE_ENTER.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        }
        this.zzg = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzay.zzc();
        }
        zzfrj zzn = zzfrj.zzn(this.zzg, 22);
        zzn.zza();
        if ("UNKNOWN".equals(zzcfuVar.zzb)) {
            List arrayList = new ArrayList();
            zzbji zzbjiVar = zzbjr.zziM;
            if (!((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).isEmpty()) {
                arrayList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).split(","));
            }
            if (arrayList.contains(zzv.zzc(zzcfuVar.zzd))) {
                listenableFuture = zzheh.zzc(new IllegalArgumentException("Unknown format is no longer supported."));
                zzc2 = zzheh.zzc(new IllegalArgumentException("Unknown format is no longer supported."));
                zzheh.zzs(zzc2, new zzy(this, listenableFuture, zzcfuVar, zzcfnVar, zzn), this.zzf.zzb());
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmT)).booleanValue()) {
            zzher zzherVar = zzcgv.zza;
            zza2 = zzherVar.submit(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzao
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return zzap.this.zzd(zzcfuVar, bundle);
                }
            });
            try {
                zzc2 = zzheh.zzj(zza2, zzac.zza, zzherVar);
            } catch (NullPointerException e) {
                zzc2 = zzheh.zzc(e);
            }
        } else {
            zzx zzV = zzV(this.zzg, zzcfuVar.zza, zzcfuVar.zzb, zzcfuVar.zzc, zzcfuVar.zzd, bundle);
            zza2 = zzheh.zza(zzV);
            try {
                zzc2 = zzV.zza();
            } catch (NullPointerException e2) {
                zzc2 = zzheh.zzc(e2);
            }
        }
        listenableFuture = zza2;
        zzheh.zzs(zzc2, new zzy(this, listenableFuture, zzcfuVar, zzcfnVar, zzn), this.zzf.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzf(IObjectWrapper iObjectWrapper) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziN)).booleanValue()) {
            MotionEvent motionEvent = (MotionEvent) ObjectWrapper.unwrap(iObjectWrapper);
            zzcax zzcaxVar = this.zzm;
            this.zzn = zzbs.zzh(motionEvent, zzcaxVar == null ? null : zzcaxVar.zza);
            if (motionEvent.getAction() == 0) {
                this.zzo = this.zzn;
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            Point point = this.zzn;
            obtain.setLocation(point.x, point.y);
            this.zzh.zzc(obtain);
            obtain.recycle();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzg(List list, IObjectWrapper iObjectWrapper, zzcau zzcauVar) {
        zzQ(list, iObjectWrapper, zzcauVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzh(List list, IObjectWrapper iObjectWrapper, zzcau zzcauVar) {
        zzR(list, iObjectWrapper, zzcauVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzi(zzcax zzcaxVar) {
        this.zzm = zzcaxVar;
        this.zzj.zza(1);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    @SuppressLint({"AddJavascriptInterface"})
    public final void zzj(IObjectWrapper iObjectWrapper) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlo)).booleanValue()) {
            zzbji zzbjiVar = zzbjr.zziL;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                zzS();
            }
            WebView webView = (WebView) ObjectWrapper.unwrap(iObjectWrapper);
            if (webView == null) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("The webView cannot be null.");
                return;
            }
            zza zzaVar = this.zzK;
            zze zzeVar = new zze(webView, zzaVar, zzcgv.zzf);
            AdMobNetworkBridge.webviewAddJavascriptInterface(webView, new TaggingLibraryJsInterface(webView, this.zzh, this.zzp, this.zzq, this.zzi, this.zzJ, zzaVar, zzeVar), "gmaSdk");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzly)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzh().zzn();
            }
            if (((Boolean) zzblx.zzc.zze()).booleanValue()) {
                zzaVar.zza(webView);
                if (((Boolean) zzblx.zzd.zze()).booleanValue()) {
                    zzeVar.zza();
                }
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                zzS();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzk(List list, IObjectWrapper iObjectWrapper, zzcau zzcauVar) {
        zzQ(list, iObjectWrapper, zzcauVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzl(List list, IObjectWrapper iObjectWrapper, zzcau zzcauVar) {
        zzR(list, iObjectWrapper, zzcauVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final IObjectWrapper zzm(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, String str, IObjectWrapper iObjectWrapper3) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlC)).booleanValue()) {
            return ObjectWrapper.wrap(null);
        }
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        AbstractC0411GI abstractC0411GI = (AbstractC0411GI) ObjectWrapper.unwrap(iObjectWrapper2);
        AbstractC8560zI abstractC8560zI = (AbstractC8560zI) ObjectWrapper.unwrap(iObjectWrapper3);
        zzbkw zzbkwVar = this.zzI;
        zzbkwVar.zza(context, abstractC0411GI, str, abstractC8560zI);
        if (((Boolean) zzblx.zze.zze()).booleanValue()) {
            this.zzJ.zza();
        }
        if (((Boolean) zzblx.zzc.zze()).booleanValue()) {
            this.zzK.zza(null);
        }
        return ObjectWrapper.wrap(zzbkwVar.zzb());
    }

    public final /* synthetic */ ArrayList zzn(List list, IObjectWrapper iObjectWrapper) {
        zzbbo zzbboVar = this.zzh;
        String zzj = zzbboVar.zzb() != null ? zzbboVar.zzb().zzj(this.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), null) : "";
        if (TextUtils.isEmpty(zzj)) {
            throw new Exception("Failed to get view signals.");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (zzb(uri)) {
                arrayList.add(zzY(uri, "ms", zzj));
            } else {
                String valueOf = String.valueOf(uri);
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Not a Google URL: ".concat(valueOf));
                arrayList.add(uri);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Exception("Empty impression URLs result.");
        }
        return arrayList;
    }

    public final /* synthetic */ ListenableFuture zzo(final ArrayList arrayList) {
        return zzheh.zzk(zzW("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new zzgvq() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaj
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzap.this.zzs(arrayList, (String) obj);
            }
        }, this.zzk);
    }

    public final /* synthetic */ Uri zzp(Uri uri, IObjectWrapper iObjectWrapper) {
        zzfmn zzfmnVar;
        try {
            uri = (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznR)).booleanValue() || (zzfmnVar = this.zzi) == null) ? this.zzh.zzd(uri, this.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), null) : zzfmnVar.zza(uri, this.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), null);
        } catch (zzbbp e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("", e);
        }
        if (uri.getQueryParameter("ms") != null) {
            return uri;
        }
        throw new Exception("Failed to append spam signals to click url.");
    }

    public final /* synthetic */ ListenableFuture zzq(final Uri uri) {
        return zzheh.zzk(zzW("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new zzgvq(this) { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzak
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzap.zzP(uri, (String) obj);
            }
        }, this.zzk);
    }

    public final /* synthetic */ ListenableFuture zzr() {
        try {
            return zzV(this.zzg, null, AdFormat.BANNER.name(), null, null, new Bundle()).zza();
        } catch (NullPointerException e) {
            return zzheh.zzc(e);
        }
    }

    public final /* synthetic */ ArrayList zzs(List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (!zzb(uri) || TextUtils.isEmpty(str)) {
                arrayList.add(uri);
            } else {
                arrayList.add(zzY(uri, "nas", str));
            }
        }
        return arrayList;
    }

    public final /* synthetic */ ListenableFuture zzt(zzdwi[] zzdwiVarArr, String str, zzdwi zzdwiVar) {
        zzdwiVarArr[0] = zzdwiVar;
        Context context = this.zzg;
        zzcax zzcaxVar = this.zzm;
        Map map = zzcaxVar.zzb;
        JSONObject zze2 = zzbs.zze(context, map, map, zzcaxVar.zza, null);
        JSONObject zzb2 = zzbs.zzb(this.zzg, this.zzm.zza);
        JSONObject zzc2 = zzbs.zzc(this.zzm.zza);
        JSONObject zzd2 = zzbs.zzd(this.zzg, this.zzm.zza);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("asset_view_signal", zze2);
        jSONObject.put("ad_view_signal", zzb2);
        jSONObject.put("scroll_view_signal", zzc2);
        jSONObject.put("lock_screen_signal", zzd2);
        if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str)) {
            jSONObject.put("click_signal", zzbs.zzf(null, this.zzg, this.zzo, this.zzn));
        }
        return zzdwiVar.zzc(str, jSONObject);
    }

    public final /* synthetic */ void zzu(zzdwi[] zzdwiVarArr) {
        zzdwi zzdwiVar = zzdwiVarArr[0];
        if (zzdwiVar != null) {
            this.zzj.zzc(zzheh.zza(zzdwiVar));
        }
    }

    public final /* synthetic */ void zzv(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (zzc((Uri) it.next())) {
                this.zzx.getAndIncrement();
                return;
            }
        }
    }

    public final /* synthetic */ Context zzy() {
        return this.zzg;
    }

    public final /* synthetic */ zzebb zzz() {
        return this.zzp;
    }
}
