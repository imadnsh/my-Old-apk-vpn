package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import p000.C1969bi;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdqz extends zzcyy {
    public static final zzgzb zzc = zzgzb.zzn("3010", "3008", "1005", "1009", "2011", "2007");
    private final List zzA;
    private final Executor zzd;
    private final zzdre zze;
    private final zzdrm zzf;
    private final zzdsd zzg;
    private final zzdrj zzh;
    private final zzdro zzi;
    private final zzioz zzj;
    private final zzioz zzk;
    private final zzioz zzl;
    private final zzioz zzm;
    private final zzioz zzn;
    private zzdtb zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private final zzcfa zzt;
    private final zzbbo zzu;
    private final VersionInfoParcel zzv;
    private final Context zzw;
    private final zzdrb zzx;
    private final zzeuq zzy;
    private final Map zzz;

    public zzdqz(zzcyx zzcyxVar, Executor executor, zzdre zzdreVar, zzdrm zzdrmVar, zzdsd zzdsdVar, zzdrj zzdrjVar, zzdro zzdroVar, zzioz zziozVar, zzioz zziozVar2, zzioz zziozVar3, zzioz zziozVar4, zzioz zziozVar5, zzcfa zzcfaVar, zzbbo zzbboVar, VersionInfoParcel versionInfoParcel, Context context, zzdrb zzdrbVar, zzeuq zzeuqVar, zzbfu zzbfuVar) {
        super(zzcyxVar);
        this.zzd = executor;
        this.zze = zzdreVar;
        this.zzf = zzdrmVar;
        this.zzg = zzdsdVar;
        this.zzh = zzdrjVar;
        this.zzi = zzdroVar;
        this.zzj = zziozVar;
        this.zzk = zziozVar2;
        this.zzl = zziozVar3;
        this.zzm = zziozVar4;
        this.zzn = zziozVar5;
        this.zzt = zzcfaVar;
        this.zzu = zzbboVar;
        this.zzv = versionInfoParcel;
        this.zzw = context;
        this.zzx = zzdrbVar;
        this.zzy = zzeuqVar;
        this.zzz = new HashMap();
        this.zzA = new ArrayList();
    }

    public static boolean zzI(View view) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmr)).booleanValue()) {
            return view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point());
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        long zzy = com.google.android.gms.ads.internal.util.zzs.zzy(view);
        if (view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point())) {
            if (zzy >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzms)).intValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzac, reason: merged with bridge method [inline-methods] */
    public final synchronized void zzU(zzdtb zzdtbVar) {
        Iterator<String> keys;
        View view;
        zzbbj zzb;
        try {
            if (!this.zzp) {
                this.zzo = zzdtbVar;
                this.zzg.zza(zzdtbVar);
                this.zzf.zza(zzdtbVar.zzdG(), zzdtbVar.zzi(), zzdtbVar.zzj(), zzdtbVar, zzdtbVar);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdH)).booleanValue() && (zzb = this.zzu.zzb()) != null) {
                    zzb.zzh(zzdtbVar.zzdG());
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcD)).booleanValue()) {
                    zzflq zzflqVar = this.zzb;
                    if (zzflqVar.zzak && (keys = zzflqVar.zzaj.keys()) != null) {
                        while (keys.hasNext()) {
                            String next = keys.next();
                            zzdtb zzdtbVar2 = this.zzo;
                            WeakReference weakReference = zzdtbVar2 == null ? null : (WeakReference) zzdtbVar2.zzh().get(next);
                            this.zzz.put(next, Boolean.FALSE);
                            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                zzbft zzbftVar = new zzbft(this.zzw, view);
                                this.zzA.add(zzbftVar);
                                zzbftVar.zza(new zzdqo(this, next));
                            }
                        }
                    }
                }
                if (zzdtbVar.zzf() != null) {
                    zzdtbVar.zzf().zza(this.zzt);
                }
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzad, reason: merged with bridge method [inline-methods] */
    public final void zzV(zzdtb zzdtbVar) {
        this.zzf.zzb(zzdtbVar.zzdG(), zzdtbVar.zzh());
        if (zzdtbVar.zzdB() != null) {
            zzdtbVar.zzdB().setClickable(false);
            zzdtbVar.zzdB().removeAllViews();
        }
        if (zzdtbVar.zzf() != null) {
            zzdtbVar.zzf().zzb(this.zzt);
        }
        this.zzo = null;
    }

    private final synchronized void zzae(View view, Map map, Map map2) {
        this.zzg.zzc(this.zzo);
        this.zzf.zzw(view, map, map2, zzah());
        this.zzq = true;
    }

    private final synchronized void zzaf(View view, Map map, Map map2) {
        View zzag;
        if (!this.zzr && (zzag = zzag(map)) != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpG)).booleanValue()) {
                Rect rect = new Rect();
                if (zzag.getGlobalVisibleRect(rect, new Point()) && zzag.getHeight() == rect.height() && zzag.getWidth() == rect.width()) {
                    this.zzf.zzx(view, map, map2, zzah());
                    this.zzr = true;
                }
            } else if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpH)).booleanValue()) {
                zzbji zzbjiVar = zzbjr.zzpI;
                if (((Float) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).floatValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    double floatValue = ((Float) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).floatValue();
                    if (zzag.getGlobalVisibleRect(new Rect(), new Point())) {
                        if (r1.height() * r1.width() >= zzag.getHeight() * zzag.getWidth() * (floatValue / 100.0d)) {
                            this.zzf.zzx(view, map, map2, zzah());
                            this.zzr = true;
                        }
                    }
                }
            } else if (zzI(zzag)) {
                this.zzf.zzx(view, map, map2, zzah());
                this.zzr = true;
            }
        }
    }

    private final synchronized View zzag(Map map) {
        if (map != null) {
            zzgzb zzgzbVar = zzc;
            int size = zzgzbVar.size();
            int i = 0;
            while (i < size) {
                WeakReference weakReference = (WeakReference) map.get((String) zzgzbVar.get(i));
                i++;
                if (weakReference != null) {
                    return (View) weakReference.get();
                }
            }
        }
        return null;
    }

    private final synchronized ImageView.ScaleType zzah() {
        zzdtb zzdtbVar = this.zzo;
        if (zzdtbVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        IObjectWrapper zzm = zzdtbVar.zzm();
        if (zzm != null) {
            return (ImageView.ScaleType) ObjectWrapper.unwrap(zzm);
        }
        return zzdsd.zza;
    }

    private final void zzai(String str, boolean z) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue()) {
            zzL("Google", true);
            return;
        }
        ListenableFuture zzX = this.zze.zzX();
        if (zzX == null) {
            return;
        }
        zzheh.zzs(zzX, new zzdqp(this, "Google", true), this.zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzaj, reason: merged with bridge method [inline-methods] */
    public final void zzY(View view, zzemy zzemyVar) {
        zzcly zzW = this.zze.zzW();
        if (!this.zzh.zzd() || zzemyVar == null || zzW == null || view == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzu().zzg(zzemyVar.zza(), view);
    }

    public final synchronized void zzA(com.google.android.gms.ads.internal.client.zzdg zzdgVar) {
        this.zzf.zzr(zzdgVar);
    }

    public final synchronized void zzB(com.google.android.gms.ads.internal.client.zzdc zzdcVar) {
        this.zzf.zzs(zzdcVar);
    }

    public final synchronized void zzC() {
        this.zzf.zzg();
    }

    public final synchronized void zzD() {
        zzdtb zzdtbVar = this.zzo;
        if (zzdtbVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        } else {
            final boolean z = zzdtbVar instanceof zzdrx;
            this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqu
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzdqz.this.zzW(z);
                }
            });
        }
    }

    public final synchronized void zzE(final View view, final int i) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznt)).booleanValue()) {
            zzdtb zzdtbVar = this.zzo;
            if (zzdtbVar == null) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            } else {
                final boolean z = zzdtbVar instanceof zzdrx;
                this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqv
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzdqz.this.zzX(view, z, i);
                    }
                });
            }
        }
    }

    public final synchronized boolean zzF() {
        return this.zzf.zzh();
    }

    public final synchronized int zzG() {
        return this.zzf.zzu();
    }

    public final synchronized boolean zzH() {
        return this.zzf.zzv();
    }

    public final boolean zzJ() {
        return this.zzh.zzc();
    }

    public final String zzK() {
        return this.zzh.zzf();
    }

    public final zzemy zzL(String str, boolean z) {
        boolean z2;
        boolean z3;
        String str2;
        zzemu zzemuVar;
        zzemv zzemvVar;
        zzdrj zzdrjVar = this.zzh;
        if (zzdrjVar.zzd() && !TextUtils.isEmpty(str)) {
            zzdre zzdreVar = this.zze;
            zzcly zzW = zzdreVar.zzW();
            zzcly zzT = zzdreVar.zzT();
            if (zzW == null && zzT == null) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid display and video webview are null. Skipping initialization.");
                return null;
            }
            zzdrjVar.zzg();
            int zzc2 = zzdrjVar.zzg().zzc();
            int i2 = zzc2 - 1;
            if (i2 != 0) {
                if (i2 != 1) {
                    String str3 = zzc2 != 1 ? zzc2 != 2 ? "UNKNOWN" : "DISPLAY" : "VIDEO";
                    String m2530l = GD0.m2530l("Unknown omid media type: ", str3, new StringBuilder(str3.length() + 49), ". Not initializing Omid.");
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi(m2530l);
                    return null;
                }
                if (zzW == null) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid media type was display but there was no display webview.");
                    return null;
                }
                z3 = false;
                z2 = true;
            } else if (zzT != null) {
                z2 = false;
                z3 = true;
            } else {
                int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid media type was video but there was no video webview.");
            }
            if (z2) {
                str2 = null;
            } else if (z3) {
                str2 = "javascript";
                zzW = zzT;
            } else {
                zzW = null;
                str2 = null;
            }
            if (zzW == null) {
                int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Webview is null in InternalNativeAd");
                return null;
            }
            if (!com.google.android.gms.ads.internal.zzt.zzu().zza(this.zzw)) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to initialize omid in InternalNativeAd");
                return null;
            }
            VersionInfoParcel versionInfoParcel = this.zzv;
            int i8 = versionInfoParcel.buddyApkVersion;
            int i9 = versionInfoParcel.clientJarVersion;
            StringBuilder sb = new StringBuilder(MA2.m4652a(i8, 1) + String.valueOf(i9).length());
            sb.append(i8);
            sb.append(".");
            sb.append(i9);
            String sb2 = sb.toString();
            if (z3) {
                zzemuVar = zzemu.VIDEO;
                zzemvVar = zzemv.DEFINED_BY_JAVASCRIPT;
            } else {
                zzemuVar = zzemu.NATIVE_DISPLAY;
                zzemvVar = zzdreVar.zzx() == 3 ? zzemv.UNSPECIFIED : zzemv.ONE_PIXEL;
            }
            zzemy zzc3 = com.google.android.gms.ads.internal.zzt.zzu().zzc(sb2, zzW.zzD(), "", "javascript", str2, str, zzemvVar, zzemuVar, this.zzb.zzal);
            if (zzc3 == null) {
                int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to create omid session in InternalNativeAd");
                return null;
            }
            zzdreVar.zzq(zzc3);
            zzW.zzak(zzc3);
            if (z3) {
                zzfwg zza = zzc3.zza();
                if (zzT != null) {
                    com.google.android.gms.ads.internal.zzt.zzu().zzg(zza, zzT.zzE());
                }
                this.zzs = true;
            }
            if (z) {
                com.google.android.gms.ads.internal.zzt.zzu().zzd(zzc3.zza());
                zzW.zze("onSdkLoaded", new C1969bi(0));
            }
            return zzc3;
        }
        return null;
    }

    public final boolean zzM() {
        return this.zzh.zzd();
    }

    public final void zzN(View view) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue()) {
            zzdre zzdreVar = this.zze;
            if (zzdreVar.zzx() != 3) {
                zzcha zzY = zzdreVar.zzY();
                if (zzY == null) {
                    return;
                }
                zzheh.zzs(zzY, new zzdqq(this, view), this.zzd);
                return;
            }
        }
        zzY(view, this.zze.zzZ());
    }

    public final void zzO(View view) {
        zzemy zzZ = this.zze.zzZ();
        if (!this.zzh.zzd() || zzZ == null || view == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzu().zzf(zzZ.zza(), view);
    }

    public final zzdrb zzP() {
        return this.zzx;
    }

    public final synchronized void zzQ(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        this.zzy.zza(zzdqVar);
    }

    public final void zzR(Bundle bundle) {
        final zzcly zzT = this.zze.zzT();
        if (zzT == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Video webview is null");
            return;
        }
        try {
            final JSONObject jSONObject = new JSONObject();
            for (String str : bundle.keySet()) {
                jSONObject.put(str, bundle.get(str));
            }
            this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzgzb zzgzbVar = zzdqz.zzc;
                    zzcly.this.zzd("onVideoEvent", jSONObject);
                }
            });
        } catch (JSONException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error reading event signals", e);
        }
    }

    public final /* synthetic */ void zzS() {
        try {
            zzdre zzdreVar = this.zze;
            int zzx = zzdreVar.zzx();
            if (zzx == 1) {
                zzboe zza = this.zzi.zza();
                if (zza != null) {
                    zzai("Google", true);
                    zza.zze((zzbnu) this.zzj.zzb());
                    return;
                }
                return;
            }
            if (zzx == 2) {
                zzbob zzb = this.zzi.zzb();
                if (zzb != null) {
                    zzai("Google", true);
                    zzb.zze((zzbns) this.zzk.zzb());
                    return;
                }
                return;
            }
            if (zzx == 3) {
                zzbok zzf = this.zzi.zzf(zzdreVar.zzS());
                if (zzf != null) {
                    if (zzdreVar.zzT() != null) {
                        zzL("Google", true);
                    }
                    zzf.zze((zzbnx) this.zzn.zzb());
                    return;
                }
                return;
            }
            if (zzx == 6) {
                zzbor zzc2 = this.zzi.zzc();
                if (zzc2 != null) {
                    zzai("Google", true);
                    zzc2.zze((zzbox) this.zzl.zzb());
                    return;
                }
                return;
            }
            if (zzx != 7) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("Wrong native template id!");
            } else {
                zzbto zze = this.zzi.zze();
                if (zze != null) {
                    zze.zze((zzbti) this.zzm.zzb());
                }
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("RemoteException when notifyAdLoad is called", e);
        }
    }

    public final /* synthetic */ void zzT() {
        this.zzf.zzA();
        this.zze.zzae();
    }

    public final /* synthetic */ void zzW(boolean z) {
        zzdtb zzdtbVar = this.zzo;
        if (zzdtbVar != null) {
            this.zzf.zzf(null, zzdtbVar.zzdG(), this.zzo.zzh(), this.zzo.zzi(), z, zzah(), 0);
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        }
    }

    public final /* synthetic */ void zzX(View view, boolean z, int i) {
        zzdtb zzdtbVar = this.zzo;
        if (zzdtbVar != null) {
            this.zzf.zzf(view, zzdtbVar.zzdG(), this.zzo.zzh(), this.zzo.zzi(), z, zzah(), i);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling performClickForCustomGesture()");
        }
    }

    public final /* synthetic */ zzdre zzZ() {
        return this.zze;
    }

    public final synchronized void zza(String str) {
        this.zzf.zzd(str);
    }

    public final /* synthetic */ zzdtb zzaa() {
        return this.zzo;
    }

    public final /* synthetic */ Map zzab() {
        return this.zzz;
    }

    public final synchronized void zzb() {
        if (this.zzq) {
            return;
        }
        this.zzf.zzn();
    }

    public final synchronized void zzc(Bundle bundle) {
        this.zzf.zze(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcyy
    public final synchronized void zzd() {
        this.zzp = true;
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqr
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzdqz.this.zzT();
            }
        });
        super.zzd();
    }

    public final synchronized boolean zze(Bundle bundle) {
        if (this.zzq) {
            return true;
        }
        boolean zzz = this.zzf.zzz(bundle);
        this.zzq = zzz;
        return zzz;
    }

    public final synchronized void zzf(Bundle bundle) {
        this.zzf.zzk(bundle);
    }

    public final synchronized void zzg(final zzdtb zzdtbVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcB)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqs
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzdqz.this.zzU(zzdtbVar);
                }
            });
        } else {
            zzU(zzdtbVar);
        }
    }

    public final synchronized void zzh(final zzdtb zzdtbVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcB)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqt
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzdqz.this.zzV(zzdtbVar);
                }
            });
        } else {
            zzV(zzdtbVar);
        }
    }

    public final synchronized void zzi(View view, View view2, Map map, Map map2, boolean z) {
        zzcly zzT;
        this.zzg.zzb(this.zzo);
        this.zzf.zzc(view, view2, map, map2, z, zzah());
        if (this.zzs) {
            zzdre zzdreVar = this.zze;
            if (zzdreVar.zzT() != null && (zzT = zzdreVar.zzT()) != null) {
                zzT.zze("onSdkAdUserInteractionClick", new C1969bi(0));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcyy
    public final void zzj() {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqx
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzdqz.this.zzS();
            }
        };
        Executor executor = this.zzd;
        executor.execute(runnable);
        if (this.zze.zzx() != 7) {
            final zzdrm zzdrmVar = this.zzf;
            Objects.requireNonNull(zzdrmVar);
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqy
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzdrm.this.zzy();
                }
            });
        }
        super.zzj();
    }

    public final synchronized void zzk(View view, MotionEvent motionEvent, View view2) {
        this.zzf.zzj(view, motionEvent, view2);
    }

    public final synchronized void zzu(View view, Map map, Map map2, boolean z) {
        if (this.zzq) {
            zzaf(view, map, map2);
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcD)).booleanValue() && this.zzb.zzak) {
            Map map3 = this.zzz;
            Iterator it = map3.keySet().iterator();
            while (it.hasNext()) {
                if (!((Boolean) map3.get((String) it.next())).booleanValue()) {
                    break;
                }
            }
        }
        if (z) {
            zzae(view, map, map2);
            zzaf(view, map, map2);
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfb)).booleanValue() && map != null) {
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                View view2 = (View) ((WeakReference) ((Map.Entry) it2.next()).getValue()).get();
                if (view2 != null && zzI(view2)) {
                    zzae(view, map, map2);
                    return;
                }
            }
        }
    }

    public final synchronized JSONObject zzv(View view, Map map, Map map2) {
        return this.zzf.zzl(view, map, map2, zzah());
    }

    public final synchronized JSONObject zzw(View view, Map map, Map map2) {
        return this.zzf.zzm(view, map, map2, zzah());
    }

    public final synchronized void zzx(View view) {
        this.zzf.zzo(view);
    }

    public final synchronized void zzy(zzbou zzbouVar) {
        this.zzf.zzp(zzbouVar);
    }

    public final synchronized void zzz() {
        this.zzf.zzq();
    }
}
