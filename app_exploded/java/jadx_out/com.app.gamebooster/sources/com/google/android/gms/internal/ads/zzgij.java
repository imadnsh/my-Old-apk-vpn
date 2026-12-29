package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzgij extends zzihc implements zziij {
    private static final zzgij zzf;
    private int zza;
    private zzgil zzb;
    private zzifx zzc;
    private zzifx zzd;
    private int zze;

    static {
        zzgij zzgijVar = new zzgij();
        zzf = zzgijVar;
        zzihc.zzbv(zzgij.class, zzgijVar);
    }

    private zzgij() {
        zzifx zzifxVar = zzifx.zza;
        this.zzc = zzifxVar;
        this.zzd = zzifxVar;
    }

    public static zzgii zzd() {
        return (zzgii) zzf.zzbn();
    }

    public final zzgil zza() {
        zzgil zzgilVar = this.zzb;
        return zzgilVar == null ? zzgil.zzi() : zzgilVar;
    }

    public final zzifx zzb() {
        return this.zzc;
    }

    public final zzifx zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002\u0004᠌\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", zzgiz.zza});
        }
        if (ordinal == 3) {
            return new zzgij();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzgii(bArr);
    }

    public final /* synthetic */ void zze(zzgil zzgilVar) {
        Objects.requireNonNull(zzgilVar);
        this.zzb = zzgilVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzg(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 2;
        this.zzc = zzifxVar;
    }

    public final /* synthetic */ void zzh(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 4;
        this.zzd = zzifxVar;
    }

    public final int zzj() {
        int zza = zzgja.zza(this.zze);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final /* synthetic */ void zzk(int i) {
        this.zze = i - 1;
        this.zza |= 8;
    }
}
