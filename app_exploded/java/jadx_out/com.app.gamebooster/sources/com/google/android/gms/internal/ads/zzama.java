package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzama implements zzalx {
    private final int zza;
    private final int zzb;
    private final zzey zzc;

    public zzama(zzge zzgeVar, zzv zzvVar) {
        zzey zzeyVar = zzgeVar.zza;
        this.zzc = zzeyVar;
        zzeyVar.zzh(12);
        int zzH = zzeyVar.zzH();
        if (MimeTypes.AUDIO_RAW.equals(zzvVar.zzp)) {
            int zzI = zzfq.zzI(zzvVar.zzL) * zzvVar.zzI;
            if (zzH % zzI != 0) {
                zzeh.zzc("BoxParsers", AbstractC9327Mm1.m4804k(zzI, zzH, "Audio sample size mismatch. stsd sample size: ", ", stsz sample size: ", new StringBuilder(String.valueOf(zzI).length() + 66 + String.valueOf(zzH).length())));
                zzH = zzI;
            }
        }
        this.zza = zzH == 0 ? -1 : zzH;
        this.zzb = zzeyVar.zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zzc() {
        int i = this.zza;
        return i == -1 ? this.zzc.zzH() : i;
    }
}
