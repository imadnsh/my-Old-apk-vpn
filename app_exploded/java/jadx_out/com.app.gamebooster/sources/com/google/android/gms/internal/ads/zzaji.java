package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzaji implements zzago {
    private zzagr zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private zzajp zzg;
    private zzagp zzh;
    private zzahw zzi;
    private zzamx zzj;
    private final zzey zza = new zzey(2);
    private long zzf = -1;

    private final int zzh(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzeyVar.zza(2);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
        return zzeyVar.zzt();
    }

    private final int zzi(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzeyVar.zza(2);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
        return zzeyVar.zzt() - 2;
    }

    private final void zzj() {
        zzagr zzagrVar = this.zzb;
        zzagrVar.getClass();
        zzagrVar.zzw();
        this.zzb.zzx(new zzahq(C1848C.TIME_UNSET, 0L));
        this.zzc = 6;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        int zzi;
        if (zzh(zzagpVar) == 65496) {
            while (true) {
                int zzh = zzh(zzagpVar);
                this.zzd = zzh;
                if (zzh == 65498 || (zzi = zzi(zzagpVar)) < 0) {
                    break;
                }
                if (this.zzd != 65505) {
                    zzagpVar.zzk(zzi);
                } else {
                    zzey zzeyVar = this.zza;
                    zzeyVar.zza(zzi);
                    zzagpVar.zzi(zzeyVar.zzi(), 0, zzi);
                    if (!Objects.equals(zzeyVar.zzM((char) 0), "http://ns.adobe.com/xap/1.0/") ? false : zzajl.zzb(zzeyVar.zzM((char) 0))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzb = zzagrVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0190  */
    @Override // com.google.android.gms.internal.ads.zzago
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzd(com.google.android.gms.internal.ads.zzagp r26, com.google.android.gms.internal.ads.zzaho r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaji.zzd(com.google.android.gms.internal.ads.zzagp, com.google.android.gms.internal.ads.zzaho):int");
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        if (j == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzamx zzamxVar = this.zzj;
            zzamxVar.getClass();
            zzamxVar.zze(j, j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
