package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhvg extends zzihc implements zziij {
    private static final zzhvg zzd;
    private String zza = "";
    private zzifx zzb = zzifx.zza;
    private int zzc;

    static {
        zzhvg zzhvgVar = new zzhvg();
        zzd = zzhvgVar;
        zzihc.zzbv(zzhvg.class, zzhvgVar);
    }

    private zzhvg() {
    }

    public static zzhvf zzc() {
        return (zzhvf) zzd.zzbn();
    }

    public static zzhvg zzd() {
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
            return new zzhvg();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhvf(bArr);
    }

    public final /* synthetic */ void zze(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void zzg(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzb = zzifxVar;
    }

    public final int zzi() {
        int i = this.zzc;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? 0 : 6 : 5 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final /* synthetic */ void zzj(int i) {
        this.zzc = i - 2;
    }
}
