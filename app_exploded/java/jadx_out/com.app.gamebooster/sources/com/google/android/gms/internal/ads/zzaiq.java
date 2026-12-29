package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaiq implements zzago {
    private final zzey zza = new zzey(4);
    private final zzaht zzb = new zzaht(-1, -1, MimeTypes.IMAGE_AVIF);

    private final boolean zzh(zzagp zzagpVar, int i) throws IOException {
        zzey zzeyVar = this.zza;
        zzeyVar.zza(4);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        return zzeyVar.zzz() == ((long) i);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzagpVar.zzk(4);
        return zzh(zzagpVar, 1718909296) && zzh(zzagpVar, 1635150182);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzb.zzc(zzagrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        return this.zzb.zzd(zzagpVar, zzahoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzb.zze(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
