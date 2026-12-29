package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhtv extends zzihc implements zziij {
    private static final zzhtv zzd;
    private int zza;
    private zzhtx zzb;
    private int zzc;

    static {
        zzhtv zzhtvVar = new zzhtv();
        zzd = zzhtvVar;
        zzihc.zzbv(zzhtv.class, zzhtvVar);
    }

    private zzhtv() {
    }

    public static zzhtv zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhtv) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhtu zzd() {
        return (zzhtu) zzd.zzbn();
    }

    public final zzhtx zza() {
        zzhtx zzhtxVar = this.zzb;
        return zzhtxVar == null ? zzhtx.zzc() : zzhtxVar;
    }

    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzhtv();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhtu(bArr);
    }

    public final /* synthetic */ void zze(zzhtx zzhtxVar) {
        Objects.requireNonNull(zzhtxVar);
        this.zzb = zzhtxVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzg(int i) {
        this.zzc = i;
    }
}
