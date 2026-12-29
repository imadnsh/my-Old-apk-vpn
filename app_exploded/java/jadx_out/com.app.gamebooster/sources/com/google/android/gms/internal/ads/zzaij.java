package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaij implements zzago {
    private final zzey zza;
    private final zzaii zzb;
    private final boolean zzc;
    private final zzaof zzd;
    private int zze;
    private zzagr zzf;
    private zzaik zzg;
    private long zzh;
    private zzaim[] zzi;
    private long zzj;
    private zzaim zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private boolean zzp;

    @Deprecated
    public zzaij() {
        this(1, zzaof.zza);
    }

    private final zzaim zzi(int i) {
        for (zzaim zzaimVar : this.zzi) {
            if (zzaimVar.zzc(i)) {
                return zzaimVar;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzagpVar.zzi(zzeyVar.zzi(), 0, 12);
        zzeyVar.zzh(0);
        if (zzeyVar.zzC() != 1179011410) {
            return false;
        }
        zzeyVar.zzk(4);
        return zzeyVar.zzC() == 541677121;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zze = 0;
        if (this.zzc) {
            zzagrVar = new zzaoi(zzagrVar, this.zzd);
        }
        this.zzf = zzagrVar;
        this.zzj = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3, types: [int] */
    /* JADX WARN: Type inference failed for: r20v4 */
    @Override // com.google.android.gms.internal.ads.zzago
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzd(com.google.android.gms.internal.ads.zzagp r22, com.google.android.gms.internal.ads.zzaho r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaij.zzd(com.google.android.gms.internal.ads.zzagp, com.google.android.gms.internal.ads.zzaho):int");
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzj = -1L;
        this.zzk = null;
        for (zzaim zzaimVar : this.zzi) {
            zzaimVar.zzf(j);
        }
        if (j == 0) {
            this.zze = this.zzi.length != 0 ? 3 : 0;
        } else {
            this.zze = 6;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public final /* synthetic */ zzaim[] zzh() {
        return this.zzi;
    }

    public zzaij(int i, zzaof zzaofVar) {
        this.zzd = zzaofVar;
        this.zzc = 1 == (i ^ 1);
        this.zza = new zzey(12);
        this.zzb = new zzaii(null);
        this.zzf = new zzahn();
        this.zzi = new zzaim[0];
        this.zzm = -1L;
        this.zzn = -1L;
        this.zzl = -1;
        this.zzh = C1848C.TIME_UNSET;
    }
}
