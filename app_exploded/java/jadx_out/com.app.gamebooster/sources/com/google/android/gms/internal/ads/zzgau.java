package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgau extends zzihc implements zziij {
    private static final zzgau zzf;
    private int zza;
    private int zzb;
    private String zzc = "";
    private String zzd = "";
    private zzgar zze;

    static {
        zzgau zzgauVar = new zzgau();
        zzf = zzgauVar;
        zzihc.zzbv(zzgau.class, zzgauVar);
    }

    private zzgau() {
    }

    public static zzgas zza() {
        return (zzgas) zzf.zzbn();
    }

    public final /* synthetic */ void zzb(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    public final /* synthetic */ void zzc(zzgar zzgarVar) {
        Objects.requireNonNull(zzgarVar);
        this.zze = zzgarVar;
        this.zza |= 8;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zza", "zzb", zzgat.zza, "zzc", "zzd", "zze"});
        }
        if (ordinal == 3) {
            return new zzgau();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzgas(bArr);
    }

    public final /* synthetic */ void zze(int i) {
        this.zzb = 1;
        this.zza = 1 | this.zza;
    }
}
