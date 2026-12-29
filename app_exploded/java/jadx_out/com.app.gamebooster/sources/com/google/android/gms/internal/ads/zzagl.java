package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzagl implements zzaia {
    private final byte[] zza = new byte[4096];

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzD(zzv zzvVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final int zzb(zzj zzjVar, int i, boolean z, int i2) throws IOException {
        int zza = zzjVar.zza(this.zza, 0, Math.min(4096, i));
        if (zza != -1) {
            return zza;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzd(zzey zzeyVar, int i, int i2) {
        zzeyVar.zzk(i);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zze(long j, int i, int i2, int i3, zzahz zzahzVar) {
    }
}
