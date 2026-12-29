package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzarw implements zzarp {
    final /* synthetic */ zzarz zza;
    private final zzet zzb;

    public zzarw(zzarz zzarzVar) {
        Objects.requireNonNull(zzarzVar);
        this.zza = zzarzVar;
        this.zzb = new zzet(new byte[4], 4);
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zzb(zzey zzeyVar) {
        if (zzeyVar.zzs() == 0 && (zzeyVar.zzs() & 128) != 0) {
            zzeyVar.zzk(6);
            int zzd = zzeyVar.zzd() / 4;
            for (int i = 0; i < zzd; i++) {
                zzet zzetVar = this.zzb;
                zzeyVar.zzl(zzetVar, 4);
                int zzj = zzetVar.zzj(16);
                zzetVar.zzh(3);
                if (zzj == 0) {
                    zzetVar.zzh(13);
                } else {
                    int zzj2 = zzetVar.zzj(13);
                    zzarz zzarzVar = this.zza;
                    if (zzarzVar.zzj().get(zzj2) == null) {
                        zzarzVar.zzj().put(zzj2, new zzarq(new zzarx(zzarzVar, zzj2)));
                        zzarzVar.zzo(zzarzVar.zzn() + 1);
                    }
                }
            }
            this.zza.zzj().remove(0);
        }
    }
}
