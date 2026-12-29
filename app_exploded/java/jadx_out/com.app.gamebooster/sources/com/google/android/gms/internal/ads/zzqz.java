package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzqz {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;

    public final zzqz zza(boolean z) {
        this.zza = z;
        return this;
    }

    public final zzqz zzb(boolean z) {
        this.zzb = z;
        return this;
    }

    public final zzqz zzc(boolean z) {
        this.zzc = z;
        return this;
    }

    public final zzra zzd() {
        if (this.zza || !(this.zzb || this.zzc)) {
            return new zzra(this, null);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }

    public final /* synthetic */ boolean zze() {
        return this.zza;
    }

    public final /* synthetic */ boolean zzf() {
        return this.zzb;
    }

    public final /* synthetic */ boolean zzg() {
        return this.zzc;
    }
}
