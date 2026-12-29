package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zztw {
    private final zzcp[] zza;
    private final zzuj zzb;
    private final zzcv zzc;

    public zztw(zzcp... zzcpVarArr) {
        zzuj zzujVar = new zzuj(100000L, 0.2f, 2000000L, 10, (short) 1024);
        zzcv zzcvVar = new zzcv();
        zzcp[] zzcpVarArr2 = {zzujVar, zzcvVar};
        this.zza = zzcpVarArr2;
        System.arraycopy(zzcpVarArr, 0, zzcpVarArr2, 0, 0);
        this.zzb = zzujVar;
        this.zzc = zzcvVar;
    }

    public final zzcp[] zza() {
        return this.zza;
    }

    public final zzav zzb(zzav zzavVar) {
        zzcv zzcvVar = this.zzc;
        zzcvVar.zzk(zzavVar.zzb);
        zzcvVar.zzl(zzavVar.zzc);
        return zzavVar;
    }

    public final boolean zzc(boolean z) {
        this.zzb.zzq(z);
        return z;
    }

    public final long zzd(long j) {
        zzcv zzcvVar = this.zzc;
        return zzcvVar.zzc() ? zzcvVar.zzm(j) : j;
    }

    public final long zze() {
        return this.zzb.zzr();
    }
}
