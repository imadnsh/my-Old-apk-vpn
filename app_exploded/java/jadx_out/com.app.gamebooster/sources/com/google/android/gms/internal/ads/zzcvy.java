package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcvy {
    private final zzeaw zza;
    private final zzfmb zzb;

    public zzcvy(zzeaw zzeawVar, zzfmb zzfmbVar) {
        this.zza = zzeawVar;
        this.zzb = zzfmbVar;
    }

    public final void zza(long j, int i) {
        zzeav zza = this.zza.zza();
        zza.zza(this.zzb.zzb.zzb);
        zza.zzc("action", "ad_closed");
        zza.zzc("show_time", String.valueOf(j));
        zza.zzc("ad_format", "app_open_ad");
        int i2 = i - 1;
        zza.zzc("acr", i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "u" : "ac" : "cb" : "cc" : "bb" : "h");
        zza.zzd();
    }
}
