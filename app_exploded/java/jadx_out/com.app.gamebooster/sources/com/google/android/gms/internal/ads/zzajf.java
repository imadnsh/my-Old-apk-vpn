package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.media3.common.MimeTypes;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzajf implements zzago {
    private final zzago zza;
    private final zzago zzb;
    private zzagr zzc;
    private zzago zzd;
    private Pair zze;

    public zzajf() {
        this(0);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        if (zzajg.zza(zzagpVar, true)) {
            return true;
        }
        zzagpVar.zzl();
        return zzajg.zza(zzagpVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzc = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        if (this.zzd == null) {
            zzago zzagoVar = this.zzb;
            if (!zzagoVar.zza(zzagpVar)) {
                zzagoVar = this.zza;
            }
            this.zzd = zzagoVar;
            zzagpVar.zzl();
            Pair pair = this.zze;
            if (pair != null) {
                this.zzd.zze(((Long) pair.first).longValue(), ((Long) this.zze.second).longValue());
                this.zze = null;
            }
            zzago zzagoVar2 = this.zzd;
            zzagr zzagrVar = this.zzc;
            zzagrVar.getClass();
            zzagoVar2.zzc(zzagrVar);
        }
        return this.zzd.zzd(zzagpVar, zzahoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        zzago zzagoVar = this.zzd;
        if (zzagoVar != null) {
            zzagoVar.zze(j, j2);
        } else {
            this.zze = Pair.create(Long.valueOf(j), Long.valueOf(j2));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
        this.zzb.zzf();
    }

    public zzajf(int i) {
        this.zza = new zzaht(-1, -1, MimeTypes.IMAGE_HEIF);
        this.zzb = new zzaje();
    }
}
