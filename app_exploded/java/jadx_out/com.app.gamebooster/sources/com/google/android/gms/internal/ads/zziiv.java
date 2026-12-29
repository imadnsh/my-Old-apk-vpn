package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zziiv extends zzifq {
    final zziix zza;
    zzifs zzb;
    final /* synthetic */ zziiy zzc;

    public zziiv(zziiy zziiyVar) {
        Objects.requireNonNull(zziiyVar);
        this.zzc = zziiyVar;
        this.zza = new zziix(zziiyVar, null);
        this.zzb = zzb();
    }

    private final zzifs zzb() {
        zziix zziixVar = this.zza;
        if (zziixVar.hasNext()) {
            return zziixVar.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // com.google.android.gms.internal.ads.zzifs
    public final byte zza() {
        zzifs zzifsVar = this.zzb;
        if (zzifsVar == null) {
            throw new NoSuchElementException();
        }
        byte zza = zzifsVar.zza();
        if (!this.zzb.hasNext()) {
            this.zzb = zzb();
        }
        return zza;
    }
}
