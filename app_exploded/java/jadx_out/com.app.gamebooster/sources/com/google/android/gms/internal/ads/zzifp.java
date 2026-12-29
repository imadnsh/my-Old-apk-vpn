package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzifp extends zzifq {
    final /* synthetic */ zzifx zza;
    private int zzb;
    private final int zzc;

    public zzifp(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza = zzifxVar;
        this.zzb = 0;
        this.zzc = zzifxVar.zzb();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzifs
    public final byte zza() {
        int i = this.zzb;
        if (i >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i + 1;
        return this.zza.zza(i);
    }
}
