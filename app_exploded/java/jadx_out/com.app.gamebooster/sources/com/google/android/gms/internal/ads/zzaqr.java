package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqr implements zzaqp {
    private static final double[] zzc = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zza;
    private zzaia zzb;
    private final zzash zzd;
    private final String zze;
    private final zzey zzf;
    private final zzarg zzg;
    private final boolean[] zzh = new boolean[4];
    private final zzaqq zzi = new zzaqq(128);
    private long zzj;
    private boolean zzk;
    private boolean zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private boolean zzq;
    private boolean zzr;

    public zzaqr(zzash zzashVar, String str) {
        zzey zzeyVar;
        this.zzd = zzashVar;
        this.zze = str;
        if (zzashVar != null) {
            this.zzg = new zzarg(178, 128);
            zzeyVar = new zzey();
        } else {
            zzeyVar = null;
            this.zzg = null;
        }
        this.zzf = zzeyVar;
        this.zzn = C1848C.TIME_UNSET;
        this.zzp = C1848C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        zzgv.zzj(this.zzh);
        this.zzi.zza();
        zzarg zzargVar = this.zzg;
        if (zzargVar != null) {
            zzargVar.zza();
        }
        this.zzj = 0L;
        this.zzk = false;
        this.zzn = C1848C.TIME_UNSET;
        this.zzp = C1848C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zza = zzasdVar.zzc();
        this.zzb = zzagrVar.zzt(zzasdVar.zzb(), 2);
        zzash zzashVar = this.zzd;
        if (zzashVar != null) {
            zzashVar.zza(zzagrVar, zzasdVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        this.zzn = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c6  */
    @Override // com.google.android.gms.internal.ads.zzaqp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzd(com.google.android.gms.internal.ads.zzey r22) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqr.zzd(com.google.android.gms.internal.ads.zzey):void");
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzm() {
        zzaia zzaiaVar = this.zzb;
        zzaiaVar.getClass();
        long j = this.zzp;
        if (j != C1848C.TIME_UNSET) {
            boolean z = this.zzq;
            zzaiaVar.zze(j, z ? 1 : 0, (int) (this.zzj - this.zzo), 0, null);
        }
    }
}
