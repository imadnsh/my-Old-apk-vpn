package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbiw;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfio implements zzfjh {
    private final zzfjh zza;
    private final zzfjh zzb;
    private final zzfou zzc;
    private final String zzd;
    private zzddk zze;
    private final Executor zzf;

    public zzfio(zzfjh zzfjhVar, zzfjh zzfjhVar2, zzfou zzfouVar, String str, Executor executor) {
        this.zza = zzfjhVar;
        this.zzb = zzfjhVar2;
        this.zzc = zzfouVar;
        this.zzd = str;
        this.zzf = executor;
    }

    private final ListenableFuture zzg(zzfoh zzfohVar, zzfji zzfjiVar) {
        zzddk zzddkVar = zzfohVar.zza;
        this.zze = zzddkVar;
        if (zzfohVar.zzc != null) {
            if (zzddkVar.zzc() != null) {
                zzfohVar.zzc.zzp().zzv(zzfohVar.zza.zzc());
            }
            return zzheh.zza(zzfohVar.zzc);
        }
        zzddkVar.zza().zzh(zzfohVar.zzb);
        return ((zzfiy) this.zza).zzb(zzfjiVar, null, zzfohVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzddk zzd() {
        return this.zze;
    }

    public final synchronized ListenableFuture zzb(final zzfji zzfjiVar, final zzfjg zzfjgVar, zzddk zzddkVar) {
        zzddj zza = zzfjgVar.zza(zzfjiVar.zzb);
        zza.zzi(new zzfip(this.zzd));
        final zzddk zzddkVar2 = (zzddk) zza.zzh();
        zzddkVar2.zzb();
        zzddkVar2.zzb();
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzddkVar2.zzb().zzd;
        if (zzmVar.zzs != null || zzmVar.zzx != null) {
            this.zze = zzddkVar2;
            return ((zzfiy) this.zza).zzb(zzfjiVar, zzfjgVar, zzddkVar2);
        }
        zzfmj zzb = zzddkVar2.zzb();
        com.google.android.gms.ads.internal.client.zzm zzmVar2 = zzb.zzd;
        String str = zzb.zzg;
        com.google.android.gms.ads.internal.client.zzx zzxVar = zzb.zzk;
        Executor executor = this.zzf;
        final zzfin zzfinVar = new zzfin(zzfjgVar, zzfjiVar, zzmVar2, str, executor, zzxVar, null);
        return (zzhdy) zzheh.zzj(zzhdy.zzw(((zzfiu) this.zzb).zza(zzfjiVar, zzfjgVar, zzddkVar2)), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfim
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzfio.this.zze(zzfjiVar, zzfinVar, zzfjgVar, zzddkVar2, (zzfit) obj);
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzfji zzfjiVar, zzfjg zzfjgVar, Object obj) {
        return zzb(zzfjiVar, zzfjgVar, null);
    }

    public final /* synthetic */ ListenableFuture zze(zzfji zzfjiVar, zzfin zzfinVar, zzfjg zzfjgVar, zzddk zzddkVar, zzfit zzfitVar) {
        if (zzfitVar != null) {
            zzfin zzfinVar2 = new zzfin(zzfinVar.zza, zzfinVar.zzb, zzfinVar.zzc, zzfinVar.zzd, zzfinVar.zze, zzfinVar.zzf, zzfitVar.zza);
            zzfoh zzfohVar = zzfitVar.zzc;
            if (zzfohVar != null) {
                this.zze = null;
                this.zzc.zza(zzfinVar2);
                return zzg(zzfohVar, zzfjiVar);
            }
            zzfou zzfouVar = this.zzc;
            ListenableFuture zzb = zzfouVar.zzb(zzfinVar2);
            if (zzb != null) {
                this.zze = null;
                return zzheh.zzj(zzb, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfil
                    @Override // com.google.android.gms.internal.ads.zzhdo
                    public final /* synthetic */ ListenableFuture zza(Object obj) {
                        return zzfio.this.zzf((zzfoq) obj);
                    }
                }, this.zzf);
            }
            zzfouVar.zza(zzfinVar2);
            zzfjiVar = new zzfji(zzfjiVar.zzb, zzfitVar.zzb);
        }
        ListenableFuture zzb2 = ((zzfiy) this.zza).zzb(zzfjiVar, zzfjgVar, zzddkVar);
        this.zze = zzddkVar;
        return zzb2;
    }

    public final /* synthetic */ ListenableFuture zzf(zzfoq zzfoqVar) {
        zzfoh zzfohVar;
        zzfos zzfosVar;
        if (zzfoqVar == null || (zzfohVar = zzfoqVar.zza) == null || (zzfosVar = zzfoqVar.zzb) == null) {
            throw new zzefo(1, "Empty prefetch");
        }
        zzbiw.zzb.zzc zzs = zzbiw.zzb.zzs();
        zzbiw.zzb.zza.C8619zza zzs2 = zzbiw.zzb.zza.zzs();
        zzs2.zzc(zzbiw.zzb.zzd.IN_MEMORY);
        zzs2.zzg(zzbiw.zzb.zze.zzs());
        zzs.zzh(zzs2);
        zzfohVar.zza.zza().zzd().zzl(zzs.zzbu());
        return zzg(zzfohVar, ((zzfin) zzfosVar).zzb);
    }
}
