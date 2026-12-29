package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzcit implements Runnable {
    private final zzcif zza;
    private boolean zzb = false;

    public zzcit(zzcif zzcifVar) {
        this.zza = zzcifVar;
    }

    private final void zzc() {
        zzgdf zzgdfVar = com.google.android.gms.ads.internal.util.zzs.zza;
        zzgdfVar.removeCallbacks(this);
        zzgdfVar.postDelayed(this, 250L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzb) {
            return;
        }
        this.zza.zzF();
        zzc();
    }

    public final void zza() {
        this.zzb = true;
        this.zza.zzF();
    }

    public final void zzb() {
        this.zzb = false;
        zzc();
    }
}
