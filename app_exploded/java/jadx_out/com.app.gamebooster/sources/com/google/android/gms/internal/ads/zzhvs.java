package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhvs extends zzihc implements zziij {
    private static final zzhvs zze;
    private String zza = "";
    private int zzb;
    private int zzc;
    private int zzd;

    static {
        zzhvs zzhvsVar = new zzhvs();
        zze = zzhvsVar;
        zzihc.zzbv(zzhvs.class, zzhvsVar);
    }

    private zzhvs() {
    }

    public static zzhvr zza() {
        return (zzhvr) zze.zzbn();
    }

    public final /* synthetic */ void zzb(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void zzc(int i) {
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zze, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (ordinal == 3) {
            return new zzhvs();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhvr(bArr);
    }

    public final /* synthetic */ void zze(int i) {
        this.zzb = zzhvh.zza(i);
    }

    public final /* synthetic */ void zzg(int i) {
        this.zzd = i == 1 ? zzihp.zza() : i - 2;
    }
}
