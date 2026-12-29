package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzait implements zzafz {
    private final zzahb zza;
    private final int zzb;
    private final zzagv zzc = new zzagv();

    public /* synthetic */ zzait(zzahb zzahbVar, int i, byte[] bArr) {
        this.zza = zzahbVar;
        this.zzb = i;
    }

    private final long zzc(zzagp zzagpVar) throws IOException {
        while (zzagpVar.zzm() < zzagpVar.zzo() - 6) {
            zzahb zzahbVar = this.zza;
            int i = this.zzb;
            zzagv zzagvVar = this.zzc;
            long zzm = zzagpVar.zzm();
            zzey zzeyVar = new zzey(17);
            zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
            if (zzeyVar.zzo() != i) {
                zzagpVar.zzl();
                zzagpVar.zzk((int) (zzm - zzagpVar.zzn()));
            } else {
                zzeyVar.zzf(zzags.zzb(zzagpVar, zzeyVar.zzi(), 2, 15) + 2);
                zzagpVar.zzl();
                zzagpVar.zzk((int) (zzm - zzagpVar.zzn()));
                if (zzagw.zza(zzeyVar, zzahbVar, i, zzagvVar)) {
                    break;
                }
            }
            zzagpVar.zzk(1);
        }
        if (zzagpVar.zzm() < zzagpVar.zzo() - 6) {
            return this.zzc.zza;
        }
        zzagpVar.zzk((int) (zzagpVar.zzo() - zzagpVar.zzm()));
        return this.zza.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    public final zzafy zza(zzagp zzagpVar, long j) throws IOException {
        long zzn = zzagpVar.zzn();
        long zzc = zzc(zzagpVar);
        long zzm = zzagpVar.zzm();
        zzagpVar.zzk(Math.max(6, this.zza.zzc));
        long zzc2 = zzc(zzagpVar);
        return (zzc > j || zzc2 <= j) ? zzc2 <= j ? zzafy.zzb(zzc2, zzagpVar.zzm()) : zzafy.zza(zzc, zzn) : zzafy.zzc(zzm);
    }
}
