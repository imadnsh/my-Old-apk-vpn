package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdwi {
    private final com.google.android.gms.ads.internal.zza zzb;
    private final Context zzc;
    private final zzeaw zzd;
    private final Executor zze;
    private final zzbbo zzf;
    private final VersionInfoParcel zzg;
    private final zzelr zzi;
    private final zzftx zzj;
    private final zzemc zzk;
    private final zzfmn zzl;
    private final zzdct zzm;
    private ListenableFuture zzn;
    private final zzdvw zza = new zzdvw();
    private final zzbrl zzh = new zzbrl();

    public zzdwi(zzdwg zzdwgVar) {
        this.zzc = zzdwgVar.zzb();
        this.zze = zzdwgVar.zze();
        this.zzf = zzdwgVar.zzf();
        this.zzg = zzdwgVar.zzg();
        this.zzb = zzdwgVar.zza();
        this.zzi = zzdwgVar.zzd();
        this.zzj = zzdwgVar.zzh();
        this.zzd = zzdwgVar.zzc();
        this.zzk = zzdwgVar.zzi();
        this.zzl = zzdwgVar.zzj();
        this.zzm = zzdwgVar.zzk();
    }

    public final synchronized void zza() {
        String str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeT);
        zzbbo zzbboVar = this.zzf;
        com.google.android.gms.ads.internal.zza zzaVar = this.zzb;
        zzemc zzemcVar = this.zzk;
        ListenableFuture zzk = zzheh.zzk(zzcmo.zzb(this.zzc, this.zzg, str, zzbboVar, zzaVar, zzemcVar, this.zzl, this.zzd), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzdwf
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzcly zzclyVar = (zzcly) obj;
                zzdwi.this.zzi(zzclyVar);
                return zzclyVar;
            }
        }, this.zze);
        this.zzn = zzk;
        zzcgy.zza(zzk, "NativeJavascriptExecutor.initializeEngine", zzcgv.zzh);
    }

    public final synchronized void zzb() {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture == null) {
            return;
        }
        zzheh.zzs(listenableFuture, new zzdvx(this), this.zze);
        this.zzn = null;
    }

    public final synchronized ListenableFuture zzc(final String str, final JSONObject jSONObject) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture == null) {
            return zzheh.zza(null);
        }
        return zzheh.zzj(listenableFuture, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdwe
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzdwi.this.zzj(str, jSONObject, (zzcly) obj);
            }
        }, this.zze);
    }

    public final synchronized void zzd(String str, zzbqs zzbqsVar) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture == null) {
            return;
        }
        zzheh.zzs(listenableFuture, new zzdvy(this, str, zzbqsVar), this.zze);
    }

    public final synchronized void zze(String str, zzbqs zzbqsVar) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture == null) {
            return;
        }
        zzheh.zzs(listenableFuture, new zzdvz(this, str, zzbqsVar), this.zze);
    }

    public final synchronized void zzf(String str, Map map) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture == null) {
            return;
        }
        zzheh.zzs(listenableFuture, new zzdwa(this, "sendMessageToNativeJs", map), this.zze);
    }

    public final synchronized void zzg(zzflq zzflqVar, zzflt zzfltVar, zzcuo zzcuoVar) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture == null) {
            return;
        }
        zzheh.zzs(listenableFuture, new zzdwb(this, zzflqVar, zzfltVar, zzcuoVar), this.zze);
    }

    public final void zzh(WeakReference weakReference, String str, zzbqs zzbqsVar) {
        zzd(str, new zzdwh(this, weakReference, str, zzbqsVar, null));
    }

    public final /* synthetic */ zzcly zzi(zzcly zzclyVar) {
        zzclyVar.zzab("/result", this.zzh);
        zzcnx zzP = zzclyVar.zzP();
        com.google.android.gms.ads.internal.zzb zzbVar = new com.google.android.gms.ads.internal.zzb(this.zzc, null, null);
        zzdct zzdctVar = this.zzm;
        zzelr zzelrVar = this.zzi;
        zzftx zzftxVar = this.zzj;
        zzeaw zzeawVar = this.zzd;
        zzdvw zzdvwVar = this.zza;
        zzP.zzab(null, zzdvwVar, zzdvwVar, zzdvwVar, zzdvwVar, false, null, zzbVar, null, null, zzelrVar, zzftxVar, zzeawVar, null, null, null, null, null, null, null, null, null, zzdctVar);
        return zzclyVar;
    }

    public final /* synthetic */ ListenableFuture zzj(String str, JSONObject jSONObject, zzcly zzclyVar) {
        return this.zzh.zzc(zzclyVar, str, jSONObject);
    }

    public final /* synthetic */ zzdvw zzk() {
        return this.zza;
    }

    public final /* synthetic */ zzeaw zzl() {
        return this.zzd;
    }

    public final /* synthetic */ zzelr zzm() {
        return this.zzi;
    }

    public final /* synthetic */ zzftx zzn() {
        return this.zzj;
    }
}
