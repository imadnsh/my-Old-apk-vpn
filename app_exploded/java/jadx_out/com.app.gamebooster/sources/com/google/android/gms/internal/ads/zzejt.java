package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzejt extends zzcbt {
    private final Context zza;
    private final zzher zzb;
    private final zzekb zzc;
    private final zzcsv zzd;
    private final ArrayDeque zze;
    private final zzfrw zzf;
    private final zzcol zzg;
    private final zzccp zzh;

    public zzejt(Context context, zzher zzherVar, zzccp zzccpVar, zzcsv zzcsvVar, zzekb zzekbVar, ArrayDeque arrayDeque, zzejy zzejyVar, zzfrw zzfrwVar, zzcol zzcolVar) {
        zzbjr.zza(context);
        this.zza = context;
        this.zzb = zzherVar;
        this.zzh = zzccpVar;
        this.zzc = zzekbVar;
        this.zzd = zzcsvVar;
        this.zze = arrayDeque;
        this.zzf = zzfrwVar;
        this.zzg = zzcolVar;
    }

    private static ListenableFuture zzl(final zzcch zzcchVar, zzfqv zzfqvVar, final zzfex zzfexVar) {
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzejh
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzfex.this.zzc().zza(com.google.android.gms.ads.internal.client.zzay.zza().zzo((Bundle) obj), zzcchVar.zzm);
            }
        };
        return zzfqvVar.zza(zzfqp.GMS_SIGNALS, zzheh.zza(zzcchVar.zza)).zzc(zzhdoVar).zzb(zzeji.zza).zzi();
    }

    private static ListenableFuture zzm(ListenableFuture listenableFuture, zzfqv zzfqvVar, zzbvm zzbvmVar, zzfrt zzfrtVar, zzfrj zzfrjVar) {
        zzbvc zza = zzbvmVar.zza("AFMA_getAdDictionary", zzbvj.zza, zzejn.zza);
        zzfrs.zzb(listenableFuture, zzfrjVar);
        zzfqc zzi = zzfqvVar.zza(zzfqp.BUILD_URL, listenableFuture).zzc(zza).zzi();
        zzfrs.zzf(zzi, zzfrtVar, zzfrjVar);
        return zzi;
    }

    private final void zzn(ListenableFuture listenableFuture, zzcby zzcbyVar, zzcch zzcchVar) {
        zzheh.zzs(zzheh.zzj(listenableFuture, new zzhdo(this) { // from class: com.google.android.gms.internal.ads.zzejl
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzheh.zza(zzfnk.zza((InputStream) obj));
            }
        }, zzcgv.zza), new zzeje(this, zzcchVar, zzcbyVar), zzcgv.zzh);
    }

    private final synchronized void zzo() {
        int intValue = ((Long) zzblz.zzb.zze()).intValue();
        while (true) {
            ArrayDeque arrayDeque = this.zze;
            if (arrayDeque.size() >= intValue) {
                arrayDeque.removeFirst();
            }
        }
    }

    private final synchronized void zzp(zzejo zzejoVar) {
        zzo();
        this.zze.addLast(zzejoVar);
    }

    private final synchronized zzejo zzq(String str) {
        Iterator it = this.zze.iterator();
        while (it.hasNext()) {
            zzejo zzejoVar = (zzejo) it.next();
            if (zzejoVar.zzc.equals(str)) {
                it.remove();
                return zzejoVar;
            }
        }
        return null;
    }

    public final ListenableFuture zza(final zzcch zzcchVar, int i) {
        zzejo zzq;
        zzfqc zzi;
        zzbvd zzr = com.google.android.gms.ads.internal.zzt.zzr();
        Context context = this.zza;
        zzbvm zza = zzr.zza(context, VersionInfoParcel.forPackage(), this.zzf);
        zzfex zzy = this.zzd.zzy(zzcchVar, i);
        zzbvc zza2 = zza.zza("google.afma.response.normalize", zzejq.zzd, zzbvj.zzb);
        if (((Boolean) zzblz.zza.zze()).booleanValue()) {
            zzq = zzq(zzcchVar.zzh);
            if (zzq == null) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = zzcchVar.zzj;
            zzq = null;
            if (str != null && !str.isEmpty()) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but split request is disabled.");
            }
        }
        zzejo zzejoVar = zzq;
        zzfrj zzn = zzejoVar == null ? zzfrj.zzn(context, 9) : zzejoVar.zzd;
        zzfrt zzf = zzy.zzf();
        zzf.zzb(zzcchVar.zza.getStringArrayList("ad_types"));
        zzeka zzekaVar = new zzeka(zzcchVar.zzg, zzf, zzn, this.zzg);
        zzejx zzejxVar = new zzejx(context, zzcchVar.zzb.afmaVersion, this.zzh, i, null);
        zzfqv zze = zzy.zze();
        zzfrj zzn2 = zzfrj.zzn(context, 11);
        if (zzejoVar == null) {
            final ListenableFuture zzl = zzl(zzcchVar, zze, zzy);
            final ListenableFuture zzm = zzm(zzl, zze, zza, zzf, zzn);
            zzfrj zzn3 = zzfrj.zzn(context, 10);
            final zzfqc zzi2 = zze.zzb(zzfqp.HTTP, zzm, zzl).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzejm
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    zzccj zzccjVar = (zzccj) ListenableFuture.this.get();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
                        bundle.putLong(zzeaf.GET_AD_DICTIONARY_SDKCORE_START.zza(), zzccjVar.zzj());
                        bundle.putLong(zzeaf.GET_AD_DICTIONARY_SDKCORE_END.zza(), zzccjVar.zzk());
                    }
                    return new zzejz((JSONObject) zzl.get(), zzccjVar);
                }
            }).zzb(zzekaVar).zzb(zzfrs.zzc(zzn3)).zzb(zzejxVar).zzi();
            zzfrs.zzd(zzi2, zzf, zzn3);
            zzfrs.zzb(zzi2, zzn2);
            zzi = zze.zzb(zzfqp.PRE_PROCESS, zzl, zzm, zzi2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzejf
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzcch.this.zzm) != null) {
                        bundle.putLong(zzeaf.HTTP_RESPONSE_READY.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
                    }
                    return new zzejq((zzejw) zzi2.get(), (JSONObject) zzl.get(), (zzccj) zzm.get());
                }
            }).zzc(zza2).zzi();
        } else {
            zzejz zzejzVar = new zzejz(zzejoVar.zzb, zzejoVar.zza);
            zzfrj zzn4 = zzfrj.zzn(context, 10);
            final zzfqc zzi3 = zze.zza(zzfqp.HTTP, zzheh.zza(zzejzVar)).zzb(zzekaVar).zzb(zzfrs.zzc(zzn4)).zzb(zzejxVar).zzi();
            zzfrs.zzd(zzi3, zzf, zzn4);
            final ListenableFuture zza3 = zzheh.zza(zzejoVar);
            zzfrs.zzb(zzi3, zzn2);
            zzi = zze.zzb(zzfqp.PRE_PROCESS, zzi3, zza3).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzejg
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    zzejw zzejwVar = (zzejw) ListenableFuture.this.get();
                    ListenableFuture listenableFuture = zza3;
                    return new zzejq(zzejwVar, ((zzejo) listenableFuture.get()).zzb, ((zzejo) listenableFuture.get()).zza);
                }
            }).zzc(zza2).zzi();
        }
        zzfrs.zzd(zzi, zzf, zzn2);
        return zzi;
    }

    public final ListenableFuture zzb(final zzcch zzcchVar, int i) {
        if (!((Boolean) zzblz.zza.zze()).booleanValue()) {
            return zzheh.zzc(new Exception("Split request is disabled."));
        }
        zzfof zzfofVar = zzcchVar.zzi;
        if (zzfofVar == null) {
            return zzheh.zzc(new Exception("Pool configuration missing from request."));
        }
        if (zzfofVar.zzc == 0 || zzfofVar.zzd == 0) {
            return zzheh.zzc(new Exception("Caching is disabled."));
        }
        Context context = this.zza;
        zzbvm zza = com.google.android.gms.ads.internal.zzt.zzr().zza(context, VersionInfoParcel.forPackage(), this.zzf);
        zzfex zzy = this.zzd.zzy(zzcchVar, i);
        zzfqv zze = zzy.zze();
        final ListenableFuture zzl = zzl(zzcchVar, zze, zzy);
        zzfrt zzf = zzy.zzf();
        final zzfrj zzn = zzfrj.zzn(context, 9);
        final ListenableFuture zzm = zzm(zzl, zze, zza, zzf, zzn);
        return zze.zzb(zzfqp.GET_URL_AND_CACHE_KEY, zzl, zzm).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzejj
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzejt.this.zzk(zzm, zzl, zzcchVar, zzn);
            }
        }).zzi();
    }

    public final ListenableFuture zzc(String str) {
        if (((Boolean) zzblz.zza.zze()).booleanValue()) {
            return zzq(str) == null ? zzheh.zzc(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : zzheh.zza(new zzejd(this));
        }
        return zzheh.zzc(new Exception("Split request is disabled."));
    }

    public final ListenableFuture zzd(final zzcch zzcchVar, int i) {
        zzbvd zzr = com.google.android.gms.ads.internal.zzt.zzr();
        Context context = this.zza;
        zzbvm zza = zzr.zza(context, VersionInfoParcel.forPackage(), this.zzf);
        if (!((Boolean) zzbmf.zza.zze()).booleanValue()) {
            return zzheh.zzc(new Exception("Signal collection disabled."));
        }
        zzfex zzy = this.zzd.zzy(zzcchVar, i);
        final zzfdy zzd = zzy.zzd();
        zzbvc zza2 = zza.zza("google.afma.request.getSignals", zzbvj.zza, zzbvj.zzb);
        zzfrj zzn = zzfrj.zzn(context, 22);
        zzfqv zze = zzy.zze();
        zzfqp zzfqpVar = zzfqp.GET_SIGNALS;
        Bundle bundle = zzcchVar.zza;
        zzfqc zzi = zze.zza(zzfqpVar, zzheh.zza(bundle)).zzb(zzfrs.zzc(zzn)).zzc(new zzhdo() { // from class: com.google.android.gms.internal.ads.zzejk
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzfdy.this.zza(com.google.android.gms.ads.internal.client.zzay.zza().zzo((Bundle) obj), zzcchVar.zzm);
            }
        }).zzj(zzfqp.JS_SIGNALS).zzc(zza2).zzi();
        zzfrt zzf = zzy.zzf();
        zzf.zzb(bundle.getStringArrayList("ad_types"));
        zzf.zzd(bundle.getBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS));
        zzfrs.zze(zzi, zzf, zzn);
        if (((Boolean) zzbls.zzj.zze()).booleanValue()) {
            final zzekb zzekbVar = this.zzc;
            Objects.requireNonNull(zzekbVar);
            zzi.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzejr
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzekb.this.zza();
                }
            }, this.zzb);
        }
        return zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zze(zzcch zzcchVar, zzcby zzcbyVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
            bundle.putLong(zzeaf.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        }
        ListenableFuture zza = zza(zzcchVar, Binder.getCallingUid());
        zzn(zza, zzcbyVar, zzcchVar);
        if (((Boolean) zzbls.zzi.zze()).booleanValue()) {
            final zzekb zzekbVar = this.zzc;
            Objects.requireNonNull(zzekbVar);
            zza.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzejs
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzekb.this.zza();
                }
            }, this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzf(zzcch zzcchVar, zzcby zzcbyVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
            bundle.putLong(zzeaf.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        }
        zzn(zzd(zzcchVar, Binder.getCallingUid()), zzcbyVar, zzcchVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzg(zzcch zzcchVar, zzcby zzcbyVar) {
        zzn(zzb(zzcchVar, Binder.getCallingUid()), zzcbyVar, zzcchVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzh(String str, zzcby zzcbyVar) {
        zzn(zzc(str), zzcbyVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzi(String str) throws RemoteException {
        int callingUid = Binder.getCallingUid();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqd)).booleanValue()) {
            String str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqe);
            if (str2.isEmpty()) {
                return;
            }
            Iterable<String> zzf = zzgwo.zza(zzgvn.zzd(',')).zzf(str2);
            com.google.android.gms.ads.internal.util.zze.zza("AdRequestServiceImpl: Preconnecting");
            for (String str3 : zzf) {
                Context context = this.zza;
                zzejx zzejxVar = new zzejx(context, str, this.zzh, callingUid, "HEAD");
                HashMap hashMap = new HashMap();
                hashMap.put("User-Agent", com.google.android.gms.ads.internal.zzt.zzc().zze(context, str));
                try {
                    zzejw zza = zzejxVar.zza(new zzejv(str3, 30000, hashMap, new byte[0], "", false));
                    if (zza.zza != 200) {
                        int i = zza.zza;
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 32);
                        sb.append("Unexpected preconnect response: ");
                        sb.append(i);
                        throw new RemoteException(sb.toString());
                    }
                } catch (Exception e) {
                    throw new RemoteException(e.getMessage());
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzj(zzcbq zzcbqVar, zzcbz zzcbzVar) {
        if (!((Boolean) zzbmh.zza.zze()).booleanValue()) {
            if (zzcbzVar != null) {
                try {
                    zzcbzVar.zze("", zzcbqVar);
                    return;
                } catch (RemoteException e) {
                    com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e);
                    return;
                }
            }
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmQ)).booleanValue()) {
            Context context = this.zza;
            int callingUid = Binder.getCallingUid();
            if (context != null && context.getPackageManager() != null) {
                context.getPackageManager().getNameForUid(callingUid);
            }
        }
        this.zzd.zzF();
        zzheh.zzs(zzheh.zza(null), new zzejc(this, zzcbzVar, zzcbqVar), zzcgv.zzh);
    }

    public final /* synthetic */ InputStream zzk(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, zzcch zzcchVar, zzfrj zzfrjVar) {
        String zzi = ((zzccj) listenableFuture.get()).zzi();
        zzp(new zzejo((zzccj) listenableFuture.get(), (JSONObject) listenableFuture2.get(), zzcchVar.zzh, zzi, zzfrjVar));
        return new ByteArrayInputStream(zzi.getBytes(StandardCharsets.UTF_8));
    }
}
