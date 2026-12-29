package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhvj extends zzihc implements zziij {
    private static final zzhvj zzd;
    private String zza = "";
    private zzifx zzb = zzifx.zza;
    private int zzc;

    static {
        zzhvj zzhvjVar = new zzhvj();
        zzd = zzhvjVar;
        zzihc.zzbv(zzhvj.class, zzhvjVar);
    }

    private zzhvj() {
    }

    public static zzhvj zzc(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (zzhvj) zzihc.zzbW(zzd, bArr, zzigmVar);
    }

    public static zzhvi zzd() {
        return (zzhvi) zzd.zzbn();
    }

    public static zzhvi zze(zzhvj zzhvjVar) {
        return (zzhvi) zzd.zzbo(zzhvjVar);
    }

    public static zzhvj zzg() {
        return zzd;
    }

    public final String zza() {
        return this.zza;
    }

    public final zzifx zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzhvj();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhvi(bArr);
    }

    public final /* synthetic */ void zzh(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void zzi(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzb = zzifxVar;
    }

    public final int zzk() {
        int zza = zzhwc.zza(this.zzc);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final /* synthetic */ void zzl(int i) {
        this.zzc = i - 2;
    }
}
