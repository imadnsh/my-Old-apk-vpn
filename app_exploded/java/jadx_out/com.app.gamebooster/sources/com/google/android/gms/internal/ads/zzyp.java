package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzyp extends zzahe {
    private final zzzl zza;
    private final zzagl zzb;
    private final AtomicBoolean zzc;

    public zzyp(zzzl zzzlVar) {
        super(zzzlVar);
        this.zza = zzzlVar;
        this.zzb = new zzagl();
        this.zzc = new AtomicBoolean(false);
    }

    private final zzaia zzi() {
        return this.zzc.get() ? this.zzb : this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final int zza(zzj zzjVar, int i, boolean z) throws IOException {
        return zzi().zza(zzjVar, i, z);
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final int zzb(zzj zzjVar, int i, boolean z, int i2) throws IOException {
        return zzi().zzb(zzjVar, i, z, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final void zzc(zzey zzeyVar, int i) {
        zzi().zzc(zzeyVar, i);
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final void zzd(zzey zzeyVar, int i, int i2) {
        zzi().zzd(zzeyVar, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final void zze(long j, int i, int i2, int i3, zzahz zzahzVar) {
        zzi().zze(j, i, i2, i3, zzahzVar);
    }

    public final void zzf(boolean z) {
        this.zzc.set(!z);
        if (z) {
            return;
        }
        this.zza.zzB();
    }

    public final boolean zzg() {
        return !this.zzc.get();
    }
}
