package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzexw implements zzfdv {
    private final zzfmj zza;

    public zzexw(zzfmj zzfmjVar) {
        this.zza = zzfmjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return zzheh.zza(new zzexx(this.zza.zzq));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 58;
    }
}
