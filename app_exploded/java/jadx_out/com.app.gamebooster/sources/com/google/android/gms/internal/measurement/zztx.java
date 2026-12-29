package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executor;
import p000.AbstractC12931rf0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zztx extends zzuw {
    private static final zzuw zza = new zztx();

    private zztx() {
    }

    @Override // com.google.android.gms.internal.measurement.zzuw
    public final String zza(zzti zztiVar) {
        zztiVar.getClass();
        return "singleproc";
    }

    @Override // com.google.android.gms.internal.measurement.zzuw
    public final zzuv zzb(zztr zztrVar, String str, Executor executor, zzru zzruVar, zzti zztiVar) {
        zztiVar.getClass();
        return new zzui(str, AbstractC12931rf0.m33869d(zztrVar.zza()), zzve.zzd(zztrVar.zzb(), zztrVar.zzf() ? zzadf.zzb() : zzadf.zza()), executor, zzruVar, zztrVar.zzc(), zzwb.zzb());
    }
}
