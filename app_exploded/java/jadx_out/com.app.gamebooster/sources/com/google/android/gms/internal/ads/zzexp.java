package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzexp implements zzfdv {
    private final zzher zza;
    private final VersionInfoParcel zzb;

    public zzexp(VersionInfoParcel versionInfoParcel, zzher zzherVar) {
        this.zzb = versionInfoParcel;
        this.zza = zzherVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzexo
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzexp.this.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 54;
    }

    public final /* synthetic */ zzexq zzc() {
        return zzexq.zzb(this.zzb);
    }
}
