package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcqn {
    private zzcoq zza;
    private zzcrk zzb;
    private zzfqz zzc;
    private zzcry zzd;
    private zzfnm zze;

    private zzcqn() {
        throw null;
    }

    public final zzcqn zza(zzcoq zzcoqVar) {
        this.zza = zzcoqVar;
        return this;
    }

    public final zzcqn zzb(zzcrk zzcrkVar) {
        this.zzb = zzcrkVar;
        return this;
    }

    public final zzcoo zzc() {
        zzipn.zzc(this.zza, zzcoq.class);
        zzipn.zzc(this.zzb, zzcrk.class);
        if (this.zzc == null) {
            this.zzc = new zzfqz();
        }
        if (this.zzd == null) {
            this.zzd = new zzcry();
        }
        if (this.zze == null) {
            this.zze = new zzfnm();
        }
        return new zzcqc(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public /* synthetic */ zzcqn(byte[] bArr) {
    }
}
