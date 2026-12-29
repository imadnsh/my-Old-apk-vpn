package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzill extends zzihc implements zziij {
    private static final zzill zze;
    private int zza;
    private zzifx zzb;
    private zzifx zzc;
    private byte zzd = 2;

    static {
        zzill zzillVar = new zzill();
        zze = zzillVar;
        zzihc.zzbv(zzill.class, zzillVar);
    }

    private zzill() {
        zzifx zzifxVar = zzifx.zza;
        this.zzb = zzifxVar;
        this.zzc = zzifxVar;
    }

    public static zzilk zzc() {
        return (zzilk) zze.zzbn();
    }

    public final /* synthetic */ void zzd(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 1;
        this.zzb = zzifxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 0) {
            return Byte.valueOf(this.zzd);
        }
        byte[] bArr = null;
        if (ordinal == 1) {
            this.zzd = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (ordinal == 2) {
            return zzihc.zzbx(zze, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzill();
        }
        if (ordinal != 4) {
            return null;
        }
        return new zzilk(bArr);
    }

    public final /* synthetic */ void zze(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 2;
        this.zzc = zzifxVar;
    }
}
