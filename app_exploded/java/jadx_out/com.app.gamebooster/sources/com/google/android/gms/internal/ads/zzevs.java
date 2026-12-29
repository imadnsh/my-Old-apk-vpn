package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzevs implements zzfdv {
    private final Clock zza;
    private final zzfmj zzb;
    private final long zzc;

    public zzevs(Clock clock, zzfmj zzfmjVar, long j) {
        this.zza = clock;
        this.zzb = zzfmjVar;
        this.zzc = j;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return zzheh.zza(new zzevt(this.zzb, this.zza.currentTimeMillis(), this.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 4;
    }
}
