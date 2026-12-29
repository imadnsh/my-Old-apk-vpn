package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfsw extends zzihc implements zziij {
    private static final zzfsw zzc;
    private zziho zza = zzihc.zzbN();
    private long zzb;

    static {
        zzfsw zzfswVar = new zzfsw();
        zzc = zzfswVar;
        zzihc.zzbv(zzfsw.class, zzfswVar);
    }

    private zzfsw() {
    }

    public static zzfsv zza() {
        return (zzfsv) zzc.zzbn();
    }

    public final /* synthetic */ void zzb(zzfrg zzfrgVar) {
        Objects.requireNonNull(zzfrgVar);
        zziho zzihoVar = this.zza;
        if (!zzihoVar.zza()) {
            this.zza = zzihc.zzbO(zzihoVar);
        }
        this.zza.add(zzfrgVar);
    }

    public final /* synthetic */ void zzc(long j) {
        this.zzb = j;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0002", new Object[]{"zza", zzfrg.class, "zzb"});
        }
        if (ordinal == 3) {
            return new zzfsw();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzfsv(bArr);
    }
}
