package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.concurrent.Executor;
import p000.Cg2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zztu {
    private Executor zza;
    private zzru zzb;
    private final zzvc zzd = zzvc.zza;
    private final HashMap zzc = new HashMap();

    public final zztu zza(Executor executor) {
        this.zza = executor;
        return this;
    }

    public final zztu zzb(zzru zzruVar) {
        this.zzb = zzruVar;
        return this;
    }

    public final zztu zzc(zzuw zzuwVar) {
        zzti.ALLOWED.getClass();
        HashMap hashMap = this.zzc;
        Cg2.m1350v(!hashMap.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
        hashMap.put("singleproc", zzuwVar);
        return this;
    }

    public final zztt zzd() {
        return new zztt(this.zza, this.zzb, this.zzd, this.zzc, null);
    }
}
