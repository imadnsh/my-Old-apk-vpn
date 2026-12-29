package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzarh implements zzarp {
    private zzv zza;
    private zzfn zzb;
    private zzaia zzc;

    public zzarh(String str, String str2) {
        zzt zztVar = new zzt();
        zztVar.zzn(MimeTypes.VIDEO_MP2T);
        zztVar.zzo(str);
        this.zza = zztVar.zzQ();
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
        this.zzb = zzfnVar;
        zzasdVar.zza();
        zzaia zzt = zzagrVar.zzt(zzasdVar.zzb(), 5);
        this.zzc = zzt;
        zzt.zzD(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zzb(zzey zzeyVar) {
        this.zzb.getClass();
        String str = zzfq.zza;
        long zzb = this.zzb.zzb();
        long zzc = this.zzb.zzc();
        if (zzb == C1848C.TIME_UNSET || zzc == C1848C.TIME_UNSET) {
            return;
        }
        zzv zzvVar = this.zza;
        if (zzc != zzvVar.zzu) {
            zzt zza = zzvVar.zza();
            zza.zzt(zzc);
            zzv zzQ = zza.zzQ();
            this.zza = zzQ;
            this.zzc.zzD(zzQ);
        }
        int zzd = zzeyVar.zzd();
        this.zzc.zzc(zzeyVar, zzd);
        this.zzc.zze(zzb, 1, zzd, 0, null);
    }
}
