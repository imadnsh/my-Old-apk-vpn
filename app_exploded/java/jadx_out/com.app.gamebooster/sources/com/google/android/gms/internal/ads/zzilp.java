package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzilp extends zzihc implements zziij {
    private static final zzilp zzh;
    private int zza;
    private zzilo zzb;
    private zzifx zzd;
    private zzifx zze;
    private int zzf;
    private byte zzg = 2;
    private zziho zzc = zzihc.zzbN();

    static {
        zzilp zzilpVar = new zzilp();
        zzh = zzilpVar;
        zzihc.zzbv(zzilp.class, zzilpVar);
    }

    private zzilp() {
        zzifx zzifxVar = zzifx.zza;
        this.zzd = zzifxVar;
        this.zze = zzifxVar;
    }

    public static zzilm zzc() {
        return (zzilm) zzh.zzbn();
    }

    public final /* synthetic */ void zzd(zzill zzillVar) {
        Objects.requireNonNull(zzillVar);
        zziho zzihoVar = this.zzc;
        if (!zzihoVar.zza()) {
            this.zzc = zzihc.zzbO(zzihoVar);
        }
        this.zzc.add(zzillVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 0) {
            return Byte.valueOf(this.zzg);
        }
        byte[] bArr = null;
        if (ordinal == 1) {
            this.zzg = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (ordinal == 2) {
            return zzihc.zzbx(zzh, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zza", "zzb", "zzc", zzill.class, "zzd", "zze", "zzf"});
        }
        if (ordinal == 3) {
            return new zzilp();
        }
        if (ordinal != 4) {
            return null;
        }
        return new zzilm(bArr);
    }
}
