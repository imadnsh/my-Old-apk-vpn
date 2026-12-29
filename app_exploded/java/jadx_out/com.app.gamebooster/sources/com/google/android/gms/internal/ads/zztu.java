package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zztu {
    private final Context zza;
    private final zzqp zzb;
    private boolean zzc;
    private zztt zzd;
    private zzrn zze;
    private zztw zzf;
    private zztr zzg;

    @Deprecated
    public zztu() {
        this.zza = null;
        this.zzb = zzqp.zza;
    }

    public final zzub zza() {
        zzgvz.zzh(!this.zzc);
        this.zzc = true;
        if (this.zzf == null) {
            this.zzf = new zztw(new zzcp[0]);
        }
        if (this.zze == null) {
            if (this.zzg == null) {
                this.zzg = new zztr(this.zza);
            }
            if (this.zzd == null) {
                this.zzd = zztt.zza;
            }
            Context context = this.zza;
            zztl zztlVar = new zztl(context);
            zztlVar.zzb(context != null ? null : this.zzb);
            zztlVar.zzf(this.zzg);
            zztlVar.zza(this.zzd);
            this.zze = zztlVar.zzc();
        } else {
            zzgvz.zzh(this.zzg == null);
            zzgvz.zzh(this.zzd == null);
        }
        return new zzub(this, null);
    }

    public final /* synthetic */ Context zzb() {
        return this.zza;
    }

    public final /* synthetic */ zzrn zzc() {
        return this.zze;
    }

    public final /* synthetic */ zztw zzd() {
        return this.zzf;
    }

    public zztu(Context context) {
        this.zza = context;
        this.zzb = zzqp.zza;
    }
}
