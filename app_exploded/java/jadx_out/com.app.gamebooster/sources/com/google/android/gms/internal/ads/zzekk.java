package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzekk {
    private final zzekg zza;
    private final zzher zzb;

    public zzekk(zzekg zzekgVar, zzher zzherVar) {
        this.zza = zzekgVar;
        this.zzb = zzherVar;
    }

    public final void zza(zzfpv zzfpvVar) {
        final zzekg zzekgVar = this.zza;
        Objects.requireNonNull(zzekgVar);
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzekj
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzekg.this.getWritableDatabase();
            }
        };
        zzher zzherVar = this.zzb;
        zzheh.zzs(zzherVar.submit(callable), new zzeki(this, zzfpvVar), zzherVar);
    }
}
