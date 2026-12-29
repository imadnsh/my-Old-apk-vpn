package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgar extends zzihc implements zziij {
    private static final zzgar zzf;
    private int zza;
    private zzihk zzb = zzihc.zzbD();
    private String zzc = "";
    private String zzd = "";
    private String zze = "";

    static {
        zzgar zzgarVar = new zzgar();
        zzf = zzgarVar;
        zzihc.zzbv(zzgar.class, zzgarVar);
    }

    private zzgar() {
    }

    public static zzgaq zza() {
        return (zzgaq) zzf.zzbn();
    }

    public final /* synthetic */ void zzb(zzgap zzgapVar) {
        Objects.requireNonNull(zzgapVar);
        zzihk zzihkVar = this.zzb;
        if (!zzihkVar.zza()) {
            this.zzb = zzihc.zzbE(zzihkVar);
        }
        this.zzb.zzi(zzgapVar.zza());
    }

    public final /* synthetic */ void zzc(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zza", "zzb", zzgao.zza, "zzc", "zzd", "zze"});
        }
        if (ordinal == 3) {
            return new zzgar();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzgaq(bArr);
    }
}
