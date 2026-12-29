package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* synthetic */ class zzhjn implements zzhqa {
    static final /* synthetic */ zzhjn zza = new zzhjn();

    private /* synthetic */ zzhjn() {
    }

    @Override // com.google.android.gms.internal.ads.zzhqa
    public final /* synthetic */ Object zza(zzhgc zzhgcVar) {
        zzhjy zzhjyVar = (zzhjy) zzhgcVar;
        int i = zzhjp.zza;
        String zzb = zzhjyVar.zze().zzb();
        zzhhq zzd = zzhjyVar.zze().zzd();
        zzhfw zzb2 = zzhgr.zza(zzb).zzb();
        int i2 = zzhjm.zza;
        try {
            return zzhmq.zzc(new zzhjm(zzhvj.zzc(zzhhj.zza(zzd, zzhhf.zza()), zzigm.zzb()), zzb2), zzhjyVar.zzc());
        } catch (zzihu e) {
            throw new GeneralSecurityException(e);
        }
    }
}
