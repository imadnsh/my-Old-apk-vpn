package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzecx implements zzhed {
    final /* synthetic */ zzedh zza;

    public zzecx(zzedh zzedhVar) {
        Objects.requireNonNull(zzedhVar);
        this.zza = zzedhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        synchronized (this) {
            zzedh zzedhVar = this.zza;
            zzedhVar.zzn(true);
            zzedhVar.zzm("com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - zzedhVar.zzo()));
            zzedhVar.zzp().zzd(new Exception());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        final String str = (String) obj;
        synchronized (this) {
            zzedh zzedhVar = this.zza;
            zzedhVar.zzn(true);
            zzedhVar.zzm("com.google.android.gms.ads.MobileAds", true, "", (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - zzedhVar.zzo()));
            zzedhVar.zzq().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzecx.this.zza.zzl(str);
                }
            });
        }
    }
}
