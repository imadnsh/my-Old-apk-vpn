package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class zzblb {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzblb(String str, Object obj, int i) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i;
    }

    public static zzblb zza(String str, boolean z) {
        return new zzblb(str, Boolean.valueOf(z), 1);
    }

    public static zzblb zzb(String str, long j) {
        return new zzblb(str, Long.valueOf(j), 2);
    }

    public static zzblb zzc(String str, double d) {
        return new zzblb(str, Double.valueOf(d), 3);
    }

    public static zzblb zzd(String str, String str2) {
        return new zzblb("gad:dynamite_module:experiment_id", "", 4);
    }

    public final Object zze() {
        zzbmi zza = zzbmk.zza();
        if (zza != null) {
            int i = this.zzc - 1;
            return i != 0 ? i != 1 ? i != 2 ? zza.zzd(this.zza, (String) this.zzb) : zza.zzc(this.zza, ((Double) this.zzb).doubleValue()) : zza.zzb(this.zza, ((Long) this.zzb).longValue()) : zza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (zzbmk.zzb() != null) {
            zzbmk.zzb().zza();
        }
        return this.zzb;
    }
}
