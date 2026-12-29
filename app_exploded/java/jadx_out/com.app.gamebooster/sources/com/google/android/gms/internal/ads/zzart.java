package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzart implements zzafz {
    private final zzfn zza;
    private final zzey zzb = new zzey();
    private final int zzc;

    public zzart(int i, zzfn zzfnVar, int i2) {
        this.zzc = i;
        this.zza = zzfnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    public final zzafy zza(zzagp zzagpVar, long j) throws IOException {
        int zza;
        int zza2;
        long zzn = zzagpVar.zzn();
        int min = (int) Math.min(112800L, zzagpVar.zzo() - zzn);
        zzey zzeyVar = this.zzb;
        zzeyVar.zza(min);
        zzagpVar.zzi(zzeyVar.zzi(), 0, min);
        int zze = zzeyVar.zze();
        long j2 = -1;
        long j3 = -9223372036854775807L;
        long j4 = -1;
        while (zzeyVar.zzd() >= 188 && (zza2 = (zza = zzasf.zza(zzeyVar.zzi(), zzeyVar.zzg(), zze)) + 188) <= zze) {
            long zzb = zzasf.zzb(zzeyVar, zza, this.zzc);
            if (zzb != C1848C.TIME_UNSET) {
                long zze2 = this.zza.zze(zzb);
                if (zze2 > j) {
                    return j3 == C1848C.TIME_UNSET ? zzafy.zza(zze2, zzn) : zzafy.zzc(zzn + j4);
                }
                j4 = zza;
                if (100000 + zze2 > j) {
                    return zzafy.zzc(zzn + j4);
                }
                j3 = zze2;
            }
            zzeyVar.zzh(zza2);
            j2 = zza2;
        }
        return j3 != C1848C.TIME_UNSET ? zzafy.zzb(j3, zzn + j2) : zzafy.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    public final void zzb() {
        byte[] bArr = zzfq.zzb;
        int length = bArr.length;
        this.zzb.zzb(bArr, 0);
    }
}
