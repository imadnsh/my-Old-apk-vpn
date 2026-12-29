package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzayf extends zzihc implements zziij {
    private static final zzayf zzi;
    private int zza;
    private long zzb;
    private long zzc;
    private int zzd;
    private long zzg;
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        zzayf zzayfVar = new zzayf();
        zzi = zzayfVar;
        zzihc.zzbv(zzayf.class, zzayfVar);
    }

    private zzayf() {
    }

    public static zzaye zza() {
        return (zzaye) zzi.zzbn();
    }

    public final /* synthetic */ void zzb(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    public final /* synthetic */ void zzc(long j) {
        this.zza |= 2;
        this.zzc = j;
    }

    public final /* synthetic */ void zzd(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzi, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဈ\u0006", new Object[]{"zza", "zzb", "zzc", "zzd", zzayg.zza, "zze", "zzf", "zzg", "zzh"});
        }
        if (ordinal == 3) {
            return new zzayf();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzaye(bArr);
    }

    public final /* synthetic */ void zze(String str) {
        Objects.requireNonNull(str);
        this.zza |= 16;
        this.zzf = str;
    }

    public final /* synthetic */ void zzg(long j) {
        this.zza |= 32;
        this.zzg = j;
    }

    public final /* synthetic */ void zzh(String str) {
        Objects.requireNonNull(str);
        this.zza |= 64;
        this.zzh = str;
    }

    public final /* synthetic */ void zzj(int i) {
        this.zzd = i - 1;
        this.zza |= 4;
    }
}
