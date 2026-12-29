package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzasr implements zzago {
    private final zzey zza = new zzey(4);
    private final zzaht zzb = new zzaht(-1, -1, MimeTypes.IMAGE_WEBP);

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzeyVar.zza(4);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        if (zzeyVar.zzz() != 1380533830) {
            return false;
        }
        zzagpVar.zzk(4);
        zzeyVar.zza(4);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        return zzeyVar.zzz() == 1464156752;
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
