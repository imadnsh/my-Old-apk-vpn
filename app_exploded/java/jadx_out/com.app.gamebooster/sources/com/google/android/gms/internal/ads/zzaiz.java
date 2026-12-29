package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzaiz implements zzago {
    private zzagr zzf;
    private boolean zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private boolean zzn;
    private zzaix zzo;
    private zzajd zzp;
    private final zzey zza = new zzey(4);
    private final zzey zzb = new zzey(9);
    private final zzey zzc = new zzey(11);
    private final zzey zzd = new zzey();
    private final zzaja zze = new zzaja();
    private int zzg = 1;

    private final zzey zzh(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zzd;
        if (this.zzl > zzeyVar.zzj()) {
            int zzj = zzeyVar.zzj();
            zzeyVar.zzb(new byte[Math.max(zzj + zzj, this.zzl)], 0);
        } else {
            zzeyVar.zzh(0);
        }
        zzeyVar.zzf(this.zzl);
        zzagpVar.zzc(zzeyVar.zzi(), 0, this.zzl);
        return zzeyVar;
    }

    private final void zzi() {
        if (this.zzn) {
            return;
        }
        this.zzf.zzx(new zzahq(C1848C.TIME_UNSET, 0L));
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzagpVar.zzi(zzeyVar.zzi(), 0, 3);
        zzeyVar.zzh(0);
        if (zzeyVar.zzx() != 4607062) {
            return false;
        }
        zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
        zzeyVar.zzh(0);
        if ((zzeyVar.zzt() & 250) != 0) {
            return false;
        }
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        zzeyVar.zzh(0);
        int zzB = zzeyVar.zzB();
        zzagpVar.zzl();
        zzagpVar.zzk(zzB);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        zzeyVar.zzh(0);
        return zzeyVar.zzB() == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzf = zzagrVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0006 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzago
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzd(com.google.android.gms.internal.ads.zzagp r15, com.google.android.gms.internal.ads.zzaho r16) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaiz.zzd(com.google.android.gms.internal.ads.zzagp, com.google.android.gms.internal.ads.zzaho):int");
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        if (j == 0) {
            this.zzg = 1;
            this.zzh = false;
        } else {
            this.zzg = 3;
        }
        this.zzj = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
