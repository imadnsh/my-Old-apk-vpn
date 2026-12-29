package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzimj extends zzihc implements zziij {
    private static final zzimj zzl;
    private int zza;
    private int zzb;
    private zzilp zzd;
    private zzilt zze;
    private int zzf;
    private int zzi;
    private byte zzk = 2;
    private String zzc = "";
    private zzihk zzg = zzihc.zzbD();
    private String zzh = "";
    private zziho zzj = zzihc.zzbN();

    static {
        zzimj zzimjVar = new zzimj();
        zzl = zzimjVar;
        zzihc.zzbv(zzimj.class, zzimjVar);
    }

    private zzimj() {
    }

    public static zzimi zze() {
        return (zzimi) zzl.zzbn();
    }

    public final String zzc() {
        return this.zzc;
    }

    public final int zzd() {
        return this.zzj.size();
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 0) {
            return Byte.valueOf(this.zzk);
        }
        byte[] bArr = null;
        if (ordinal == 1) {
            this.zzk = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (ordinal == 2) {
            return zzihc.zzbx(zzl, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\b᠌\u0006\t\u001a", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzimg.zza, "zzj"});
        }
        if (ordinal == 3) {
            return new zzimj();
        }
        if (ordinal != 4) {
            return null;
        }
        return new zzimi(bArr);
    }

    public final /* synthetic */ void zzg(int i) {
        this.zza |= 1;
        this.zzb = i;
    }

    public final /* synthetic */ void zzh(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    public final /* synthetic */ void zzi(zzilp zzilpVar) {
        Objects.requireNonNull(zzilpVar);
        this.zzd = zzilpVar;
        this.zza |= 4;
    }

    public final /* synthetic */ void zzj(String str) {
        Objects.requireNonNull(str);
        zziho zzihoVar = this.zzj;
        if (!zzihoVar.zza()) {
            this.zzj = zzihc.zzbO(zzihoVar);
        }
        this.zzj.add(str);
    }

    public final /* synthetic */ void zzl(int i) {
        this.zzi = i - 1;
        this.zza |= 64;
    }
}
