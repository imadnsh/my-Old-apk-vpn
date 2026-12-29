package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zztl {
    private final Context zza;
    private zztt zzb;
    private zzqp zzc;
    private zztr zzd;

    public zztl(Context context) {
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzb = zztt.zza;
        if (context == null) {
            this.zzc = zzqp.zza;
        }
    }

    public final zztl zza(zztt zzttVar) {
        this.zzb = zzttVar;
        return this;
    }

    public final zztl zzb(zzqp zzqpVar) {
        if (this.zza == null) {
            this.zzc = zzqpVar;
        }
        return this;
    }

    public final zztn zzc() {
        if (this.zzd == null) {
            this.zzd = new zztr(this.zza);
        }
        return new zztn(this, null);
    }

    public final /* synthetic */ Context zzd() {
        return this.zza;
    }

    public final /* synthetic */ zzqp zze() {
        return this.zzc;
    }

    public final zztl zzf(zztr zztrVar) {
        this.zzd = zztrVar;
        return this;
    }

    public final /* synthetic */ zztr zzg() {
        return this.zzd;
    }
}
