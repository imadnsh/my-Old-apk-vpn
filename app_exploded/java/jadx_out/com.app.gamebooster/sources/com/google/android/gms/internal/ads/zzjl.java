package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzjl implements zzabv {
    final /* synthetic */ zzjn zza;
    private final HashMap zzb;
    private final zzqn zzc;

    public zzjl(zzjn zzjnVar, zzqn zzqnVar) {
        Objects.requireNonNull(zzjnVar);
        this.zza = zzjnVar;
        this.zzb = new HashMap();
        this.zzc = zzqnVar;
    }

    private final void zze(zzabt zzabtVar) {
        zzqn zzqnVar = (zzqn) this.zzb.remove(zzabtVar);
        zzqnVar.getClass();
        zzjm zzjmVar = (zzjm) this.zza.zzl().get(zzqnVar);
        if (zzjmVar != null) {
            zzjmVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized zzabt zza() {
        zzabt zza;
        zzjn zzjnVar = this.zza;
        zzacb zzk = zzjnVar.zzk();
        HashMap hashMap = this.zzb;
        zza = zzk.zza();
        zzqn zzqnVar = this.zzc;
        hashMap.put(zza, zzqnVar);
        zzjm zzjmVar = (zzjm) zzjnVar.zzl().get(zzqnVar);
        if (zzjmVar != null) {
            zzjmVar.zza();
        }
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized void zzb(zzabt zzabtVar) {
        this.zza.zzk().zzb(zzabtVar);
        zze(zzabtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized void zzc(zzabu zzabuVar) {
        this.zza.zzk().zzc(zzabuVar);
        while (zzabuVar != null) {
            zze(zzabuVar.zzd());
            zzabuVar = zzabuVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized void zzd() {
        this.zza.zzk().zzd();
    }
}
