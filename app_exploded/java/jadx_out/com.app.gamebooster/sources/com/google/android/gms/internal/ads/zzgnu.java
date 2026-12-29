package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgnu {
    private final zzgri zza;
    private final zzgpm zzb;
    private final zzgqg zzc;
    private final zzgsw zzd;
    private final zzghg zze;
    private final boolean zzf;
    private final long zzg;
    private final long zzh;

    public zzgnu(zzgri zzgriVar, zzgpm zzgpmVar, zzgqg zzgqgVar, zzgsw zzgswVar, zzghg zzghgVar, boolean z, long j, long j2) {
        this.zza = zzgriVar;
        this.zzb = zzgpmVar;
        this.zzc = zzgqgVar;
        this.zzd = zzgswVar;
        this.zze = zzghgVar;
        this.zzf = z;
        this.zzg = j;
        this.zzh = j2;
    }

    private final ListenableFuture zzh(final int i) {
        zzhdy zzhdyVar = (zzhdy) zzheh.zzg((zzhdy) zzheh.zzg((zzhdy) zzheh.zzg((zzhdy) zzheh.zzk((zzhdy) zzheh.zzj((zzhdy) zzheh.zzk(zzhdy.zzw(this.zzb.zza()), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgnl
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzgij zzgijVar = (zzgij) obj;
                zzgnu.this.zzd(zzgijVar);
                return zzgijVar;
            }
        }, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgnm
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgnu.this.zze((zzgij) obj);
            }
        }, zzhey.zza()), zzgnn.zza, zzhey.zza()), zzgng.class, zzgno.zza, zzhey.zza()), zzgnh.class, zzgnp.zza, zzhey.zza()), zzgnf.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgnq
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzgnu.this.zzf(i, (zzgnf) obj);
            }
        }, zzhey.zza());
        this.zzd.zze(1002, zzhdyVar);
        return zzhdyVar;
    }

    public final void zza(long j) {
        if (j > 0) {
            this.zze.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgns
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzgnu.this.zzb();
                }
            }, j);
        } else {
            zzb();
        }
    }

    public final ListenableFuture zzb() {
        zzhdy zzhdyVar = (zzhdy) zzheh.zzg(zzhdy.zzw(this.zzc.zzb()), Throwable.class, zzgnj.zza, zzhey.zza());
        final zzgri zzgriVar = this.zza;
        Objects.requireNonNull(zzgriVar);
        return (zzhdy) zzheh.zzj((zzhdy) zzheh.zzk(zzhdyVar, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgni
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return new Boolean(zzgri.this.zza((zzgil) obj));
            }
        }, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgnk
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgnu.this.zzc((Boolean) obj);
            }
        }, zzhey.zza());
    }

    public final /* synthetic */ ListenableFuture zzc(Boolean bool) {
        if (bool.booleanValue()) {
            return zzh(0);
        }
        this.zzd.zzb(1003);
        return zzheh.zza(zzgnt.RESULT_NOOP_LOCAL_PROGRAM_STILL_VALID);
    }

    public final /* synthetic */ zzgij zzd(zzgij zzgijVar) {
        int zzj = zzgijVar.zzj() - 1;
        if (zzj == 1 || zzj == 2) {
            return zzgijVar;
        }
        if (zzj == 3) {
            zzgsw zzgswVar = this.zzd;
            int zzj2 = zzgijVar.zzj() - 1;
            StringBuilder sb = new StringBuilder(String.valueOf(zzj2).length());
            sb.append(zzj2);
            zzgswVar.zzc(1004, sb.toString());
            throw new zzgnh(zzgijVar.zzj() - 1);
        }
        if (zzj != 12) {
            zzgsw zzgswVar2 = this.zzd;
            int zzj3 = zzgijVar.zzj() - 1;
            StringBuilder sb2 = new StringBuilder(String.valueOf(zzj3).length());
            sb2.append(zzj3);
            zzgswVar2.zzc(1005, sb2.toString());
            throw new zzgng(zzgijVar.zzj() - 1);
        }
        zzgsw zzgswVar3 = this.zzd;
        int zzj4 = zzgijVar.zzj() - 1;
        StringBuilder sb3 = new StringBuilder(String.valueOf(zzj4).length());
        sb3.append(zzj4);
        zzgswVar3.zzc(1005, sb3.toString());
        throw new zzgnf(zzgijVar.zzj() - 1);
    }

    public final /* synthetic */ ListenableFuture zze(zzgij zzgijVar) {
        if (zzgijVar.zzj() == 2) {
            return this.zzc.zzd(zzgijVar.zza(), zzgijVar.zzb().zzA());
        }
        if (zzgijVar.zzj() == 3) {
            return this.zzc.zzc(zzgijVar.zza(), zzgijVar.zzc().zzA(), zzgijVar.zzb().zzA());
        }
        throw new AssertionError("Unreachable");
    }

    public final /* synthetic */ zzgnt zzf(final int i, zzgnf zzgnfVar) {
        if (this.zzf && i < this.zzg) {
            this.zze.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgnr
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzgnu.this.zzg(i);
                }
            }, this.zzh * ((long) Math.pow(2.0d, i)));
        }
        return zzgnt.RESULT_FAILURE_FETCHER_HTTP_RUNTIME_EXCEPTION;
    }

    public final /* synthetic */ void zzg(int i) {
        zzh(i + 1);
    }
}
