package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzcey {
    private Context zza;
    private Clock zzb;
    private com.google.android.gms.ads.internal.util.zzg zzc;
    private zzcfd zzd;

    private zzcey() {
        throw null;
    }

    public final zzcey zza(Context context) {
        context.getClass();
        this.zza = context;
        return this;
    }

    public final zzcey zzb(Clock clock) {
        clock.getClass();
        this.zzb = clock;
        return this;
    }

    public final zzcey zzc(com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zzc = zzgVar;
        return this;
    }

    public final zzcey zzd(zzcfd zzcfdVar) {
        this.zzd = zzcfdVar;
        return this;
    }

    public final zzcfe zze() {
        zzipn.zzc(this.zza, Context.class);
        zzipn.zzc(this.zzb, Clock.class);
        zzipn.zzc(this.zzc, com.google.android.gms.ads.internal.util.zzg.class);
        zzipn.zzc(this.zzd, zzcfd.class);
        return new zzcez(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public /* synthetic */ zzcey(byte[] bArr) {
    }
}
