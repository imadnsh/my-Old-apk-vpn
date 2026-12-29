package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbae extends zzihc implements zziij {
    private static final zzbae zzf;
    private int zza;
    private zziho zzb = zzihc.zzbN();
    private zzifx zzc = zzifx.zza;
    private int zzd = 1;
    private int zze = 1;

    static {
        zzbae zzbaeVar = new zzbae();
        zzf = zzbaeVar;
        zzihc.zzbv(zzbae.class, zzbaeVar);
    }

    private zzbae() {
    }

    public static zzbad zza() {
        return (zzbad) zzf.zzbn();
    }

    public final /* synthetic */ void zzb(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        zziho zzihoVar = this.zzb;
        if (!zzihoVar.zza()) {
            this.zzb = zzihc.zzbO(zzihoVar);
        }
        this.zzb.add(zzifxVar);
    }

    public final /* synthetic */ void zzc(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 1;
        this.zzc = zzifxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zza", "zzb", "zzc", "zzd", zzazy.zza, "zze", zzazt.zza});
        }
        if (ordinal == 3) {
            return new zzbae();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzbad(bArr);
    }

    public final /* synthetic */ void zze(int i) {
        this.zzd = 4;
        this.zza |= 2;
    }

    public final /* synthetic */ void zzg(int i) {
        this.zze = i - 1;
        this.zza |= 4;
    }
}
