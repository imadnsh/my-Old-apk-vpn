package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzrh {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;
    private int zzd = 0;

    public final zzrh zza(boolean z) {
        this.zza = z;
        return this;
    }

    public final zzrh zzb(boolean z) {
        this.zzb = z;
        return this;
    }

    public final zzrh zzc(boolean z) {
        this.zzc = z;
        return this;
    }

    public final zzrh zzd(int i) {
        this.zzd = i;
        return this;
    }

    public final zzri zze() {
        if (this.zza || !(this.zzb || this.zzc)) {
            return new zzri(this, null);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
    }

    public final /* synthetic */ boolean zzf() {
        return this.zza;
    }

    public final /* synthetic */ boolean zzg() {
        return this.zzb;
    }

    public final /* synthetic */ boolean zzh() {
        return this.zzc;
    }

    public final /* synthetic */ int zzi() {
        return this.zzd;
    }
}
