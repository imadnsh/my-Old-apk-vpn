package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzaxl extends zzihc implements zziij {
    private static final zzaxl zzj;
    private int zza;
    private int zzb;
    private boolean zze;
    private zzayc zzg;
    private zzayi zzh;
    private boolean zzi;
    private boolean zzc = true;
    private String zzd = "unknown_host";
    private boolean zzf = true;

    static {
        zzaxl zzaxlVar = new zzaxl();
        zzj = zzaxlVar;
        zzihc.zzbv(zzaxl.class, zzaxlVar);
    }

    private zzaxl() {
    }

    public static zzaxk zze() {
        return (zzaxk) zzj.zzbn();
    }

    public final String zza() {
        return this.zzd;
    }

    @Deprecated
    public final boolean zzb() {
        return this.zze;
    }

    public final zzayc zzc() {
        zzayc zzaycVar = this.zzg;
        return zzaycVar == null ? zzayc.zzd() : zzaycVar;
    }

    public final zzayi zzd() {
        zzayi zzayiVar = this.zzh;
        return zzayiVar == null ? zzayi.zza() : zzayiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzj, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဇ\u0007", new Object[]{"zza", "zzb", zzaxo.zza, "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (ordinal == 3) {
            return new zzaxl();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzaxk(bArr);
    }

    public final /* synthetic */ void zzg(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zzd = str;
    }

    public final /* synthetic */ void zzh(boolean z) {
        this.zza |= 8;
        this.zze = z;
    }
}
