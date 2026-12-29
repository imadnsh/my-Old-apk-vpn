package com.google.android.gms.internal.measurement;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzaet {
    private static final zzafa zzb = new zzaer();
    private final zzafa zza;

    public zzaet() {
        zzado zza = zzado.zza();
        int i = zzacf.zza;
        this.zza = new zzaes(zza, zzb);
    }

    public final zzafp zza(Class cls) {
        int i = zzafq.zza;
        if (!zzadu.class.isAssignableFrom(cls)) {
            int i2 = zzacf.zza;
        }
        zzaez zzc = this.zza.zzc(cls);
        if (zzc.zza()) {
            int i3 = zzacf.zza;
            return zzafg.zzh(zzafq.zzB(), zzadi.zza(), zzc.zzb());
        }
        int i4 = zzacf.zza;
        return zzaff.zzm(cls, zzc, zzafi.zza(), zzaep.zza(), zzafq.zzB(), zzc.zzc() + (-1) != 1 ? zzadi.zza() : null, zzaey.zza());
    }
}
