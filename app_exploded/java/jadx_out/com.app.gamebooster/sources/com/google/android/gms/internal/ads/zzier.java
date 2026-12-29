package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
abstract class zzier implements Iterator {
    zzies zza;
    zzies zzb;
    int zzc;
    final /* synthetic */ zziet zzd;

    public zzier(zziet zzietVar) {
        Objects.requireNonNull(zzietVar);
        this.zzd = zzietVar;
        this.zza = zzietVar.zzd.zzd;
        this.zzb = null;
        this.zzc = zzietVar.zzc;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza != this.zzd.zzd;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzies zziesVar = this.zzb;
        if (zziesVar == null) {
            throw new IllegalStateException();
        }
        zziet zzietVar = this.zzd;
        zzietVar.zzd(zziesVar, true);
        this.zzb = null;
        this.zzc = zzietVar.zzc;
    }

    public final zzies zza() {
        zziet zzietVar = this.zzd;
        zzies zziesVar = this.zza;
        if (zziesVar == zzietVar.zzd) {
            throw new NoSuchElementException();
        }
        if (zzietVar.zzc != this.zzc) {
            throw new ConcurrentModificationException();
        }
        this.zza = zziesVar.zzd;
        this.zzb = zziesVar;
        return zziesVar;
    }
}
