package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzarm {
    private final zzaqp zza;
    private final zzfn zzb;
    private final zzet zzc = new zzet(new byte[64], 64);
    private final boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private long zzh;

    public /* synthetic */ zzarm(zzaqp zzaqpVar, zzfn zzfnVar, boolean z, byte[] bArr) {
        this.zza = zzaqpVar;
        this.zzb = zzfnVar;
        this.zzd = z;
    }

    public final void zza() {
        this.zzg = false;
        this.zza.zza();
    }

    public final void zzb(zzey zzeyVar) throws zzat {
        int zzn;
        char c;
        zzet zzetVar = this.zzc;
        zzeyVar.zzm(zzetVar.zza, 0, 3);
        zzetVar.zzf(0);
        zzetVar.zzh(8);
        this.zze = zzetVar.zzi();
        this.zzf = zzetVar.zzi();
        zzetVar.zzh(6);
        zzeyVar.zzm(zzetVar.zza, 0, zzetVar.zzj(8));
        zzetVar.zzf(0);
        this.zzh = 0L;
        if (this.zze) {
            zzetVar.zzh(4);
            long zzj = zzetVar.zzj(3);
            zzetVar.zzh(1);
            int zzj2 = zzetVar.zzj(15) << 15;
            zzetVar.zzh(1);
            long zzj3 = zzetVar.zzj(15);
            zzetVar.zzh(1);
            if (this.zzg || !this.zzf) {
                c = 30;
            } else {
                zzetVar.zzh(4);
                zzetVar.zzh(1);
                int zzj4 = zzetVar.zzj(15) << 15;
                zzetVar.zzh(1);
                long zzj5 = zzetVar.zzj(15);
                zzetVar.zzh(1);
                c = 30;
                this.zzb.zze((zzetVar.zzj(3) << 30) | zzj4 | zzj5);
                this.zzg = true;
            }
            this.zzh = this.zzb.zze((zzj << c) | zzj2 | zzj3);
        }
        if (this.zzd && zzeyVar.zzd() >= 4 && (((zzn = zzeyVar.zzn()) >= 128 && zzn <= 143) || (zzn >= 160 && zzn <= 167))) {
            zzeyVar.zzk(4);
        }
        zzaqp zzaqpVar = this.zza;
        zzaqpVar.zzc(this.zzh, 4);
        zzaqpVar.zzd(zzeyVar);
        zzaqpVar.zzf();
    }

    public final /* synthetic */ void zzc() {
        this.zza.zzm();
    }
}
