package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzhnv {
    final zzhnw zza;
    final long[] zzb;

    public zzhnv(zzhnw zzhnwVar, long[] jArr) {
        this.zza = zzhnwVar;
        this.zzb = jArr;
    }

    public zzhnv() {
        this(new zzhnw(), new long[10]);
    }

    public zzhnv(zzhnv zzhnvVar) {
        this.zza = new zzhnw(zzhnvVar.zza);
        this.zzb = Arrays.copyOf(zzhnvVar.zzb, 10);
    }
}
