package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfsc extends zzihc implements zziij {
    private static final zzfsc zzc;
    private int zza;
    private zzfrz zzb;

    static {
        zzfsc zzfscVar = new zzfsc();
        zzc = zzfscVar;
        zzihc.zzbv(zzfsc.class, zzfscVar);
    }

    private zzfsc() {
    }

    public static zzfsb zza() {
        return (zzfsb) zzc.zzbn();
    }

    public final /* synthetic */ void zzb(zzfrz zzfrzVar) {
        Objects.requireNonNull(zzfrzVar);
        this.zzb = zzfrzVar;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzfsc();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzfsb(bArr);
    }
}
