package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzara implements zzaqp {
    private final String zza;
    private final int zzb;
    private final String zzc = MimeTypes.VIDEO_MP2T;
    private final zzey zzd;
    private final zzet zze;
    private zzaia zzf;
    private String zzg;
    private zzv zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private boolean zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;
    private long zzs;
    private int zzt;
    private long zzu;
    private int zzv;
    private String zzw;

    public zzara(String str, int i, String str2) {
        this.zza = str;
        this.zzb = i;
        zzey zzeyVar = new zzey(1024);
        this.zzd = zzeyVar;
        byte[] zzi = zzeyVar.zzi();
        this.zze = new zzet(zzi, zzi.length);
        this.zzm = C1848C.TIME_UNSET;
    }

    private final int zzg(zzet zzetVar) throws zzat {
        int zzc = zzetVar.zzc();
        zzafl zzb = zzafm.zzb(zzetVar, true);
        this.zzw = zzb.zzc;
        this.zzt = zzb.zza;
        this.zzv = zzb.zzb;
        return zzc - zzetVar.zzc();
    }

    private static long zzh(zzet zzetVar) {
        return zzetVar.zzj((zzetVar.zzj(2) + 1) * 8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzi = 0;
        this.zzm = C1848C.TIME_UNSET;
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzf = zzagrVar.zzt(zzasdVar.zzb(), 1);
        this.zzg = zzasdVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        this.zzm = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x015a, code lost:
    
        if (r14.zzn == false) goto L89;
     */
    @Override // com.google.android.gms.internal.ads.zzaqp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzd(com.google.android.gms.internal.ads.zzey r15) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzara.zzd(com.google.android.gms.internal.ads.zzey):void");
    }
}
