package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzftx {
    private final Context zza;
    private final Executor zzb;
    private final zzhes zzc;
    private final com.google.android.gms.ads.internal.util.client.zzu zzd;
    private final zzftp zze;
    private final zzfrw zzf;
    private final zzcol zzg;

    public zzftx(Context context, Executor executor, zzhes zzhesVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzftp zzftpVar, zzfrw zzfrwVar, zzcol zzcolVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzhesVar;
        this.zzd = zzuVar;
        this.zze = zzftpVar;
        this.zzf = zzfrwVar;
        this.zzg = zzcolVar;
    }

    public final void zza(List list, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzb((String) it.next(), zzvVar, null, null);
        }
    }

    public final void zzb(final String str, com.google.android.gms.ads.internal.util.client.zzv zzvVar, zzfrt zzfrtVar, zzdgr zzdgrVar) {
        ListenableFuture submit;
        zzfrj zzfrjVar = null;
        if (zzfrw.zza() && ((Boolean) zzbll.zzd.zze()).booleanValue()) {
            zzfrjVar = zzfrj.zzn(this.zza, 14);
            zzfrjVar.zza();
        }
        if (zzvVar != null) {
            submit = new zzfto(zzvVar.zza(), this.zzd, this.zzc, this.zze, this.zzg).zza(str);
        } else {
            submit = this.zzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzftw
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return zzftx.this.zzc(str);
                }
            });
        }
        zzheh.zzs(submit, new zzftv(this, zzfrjVar, zzfrtVar, zzdgrVar), this.zzb);
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzt zzc(String str) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkv)).booleanValue() || (!com.google.android.gms.ads.internal.zzt.zzc().zzh(str) && !com.google.android.gms.ads.internal.zzt.zzc().zzi(str))) {
            return this.zzd.zzc(str, null);
        }
        String zzb = this.zzg.zzb();
        HashMap hashMap = new HashMap();
        if (zzb != null) {
            hashMap.put((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkw), zzb);
        }
        return this.zzd.zzc(str, hashMap);
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzu zzd() {
        return this.zzd;
    }

    public final /* synthetic */ zzfrw zze() {
        return this.zzf;
    }
}
