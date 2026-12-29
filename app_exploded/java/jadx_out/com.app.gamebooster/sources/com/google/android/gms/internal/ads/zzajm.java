package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzajm {
    private long zza = C1848C.TIME_UNSET;
    private long zzb = C1848C.TIME_UNSET;
    private boolean zzc;
    private zzx zzd;

    public final zzajm zza(long j) {
        this.zza = j;
        return this;
    }

    public final zzajm zzb(long j) {
        this.zzb = j;
        return this;
    }

    public final zzajm zzc(boolean z) {
        this.zzc = z;
        return this;
    }

    public final zzajm zzd(zzx zzxVar) {
        this.zzd = zzxVar;
        return this;
    }

    public final zzajn zze() {
        return new zzajo(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
