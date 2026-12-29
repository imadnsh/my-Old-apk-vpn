package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqu implements zzaqp {
    private static final float[] zza = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private final zzash zzb;
    private zzaqt zzg;
    private long zzh;
    private String zzi;
    private zzaia zzj;
    private boolean zzk;
    private final boolean[] zzd = new boolean[4];
    private final zzaqs zze = new zzaqs(128);
    private long zzl = C1848C.TIME_UNSET;
    private final zzarg zzf = new zzarg(178, 128);
    private final zzey zzc = new zzey();

    public zzaqu(zzash zzashVar, String str) {
        this.zzb = zzashVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        zzgv.zzj(this.zzd);
        this.zze.zza();
        zzaqt zzaqtVar = this.zzg;
        if (zzaqtVar != null) {
            zzaqtVar.zza();
        }
        this.zzf.zza();
        this.zzh = 0L;
        this.zzl = C1848C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzi = zzasdVar.zzc();
        zzaia zzt = zzagrVar.zzt(zzasdVar.zzb(), 2);
        this.zzj = zzt;
        this.zzg = new zzaqt(zzt);
        this.zzb.zza(zzagrVar, zzasdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        this.zzl = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    @Override // com.google.android.gms.internal.ads.zzaqp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzd(com.google.android.gms.internal.ads.zzey r19) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqu.zzd(com.google.android.gms.internal.ads.zzey):void");
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzm() {
        zzaqt zzaqtVar = this.zzg;
        zzaqtVar.getClass();
        zzaqtVar.zzd(this.zzh, 0, this.zzk);
        this.zzg.zza();
    }
}
