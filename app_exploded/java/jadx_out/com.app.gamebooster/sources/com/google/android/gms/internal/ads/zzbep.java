package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbep extends zzihc implements zziij {
    private static final zzbep zzc;
    private int zza;
    private zzaxn zzb;

    static {
        zzbep zzbepVar = new zzbep();
        zzc = zzbepVar;
        zzihc.zzbv(zzbep.class, zzbepVar);
    }

    private zzbep() {
    }

    public static zzbeo zza() {
        return (zzbeo) zzc.zzbn();
    }

    public final /* synthetic */ void zzb(zzaxn zzaxnVar) {
        Objects.requireNonNull(zzaxnVar);
        this.zzb = zzaxnVar;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0001\u0000\u0001\u0012\u0012\u0001\u0000\u0000\u0000\u0012ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzbep();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzbeo(bArr);
    }
}
