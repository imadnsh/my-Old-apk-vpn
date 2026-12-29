package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqw implements zzaqp {
    private final zzars zza;
    private long zzf;
    private String zzh;
    private zzaia zzi;
    private zzaqv zzj;
    private boolean zzk;
    private boolean zzm;
    private final String zzb = MimeTypes.VIDEO_MP2T;
    private final boolean[] zzg = new boolean[3];
    private final zzarg zzc = new zzarg(7, 128);
    private final zzarg zzd = new zzarg(8, 128);
    private final zzarg zze = new zzarg(6, 128);
    private long zzl = C1848C.TIME_UNSET;
    private final zzey zzn = new zzey();

    public zzaqw(zzars zzarsVar, boolean z, boolean z2, String str) {
        this.zza = zzarsVar;
    }

    private final void zzg(long j, int i, long j2) {
        if (!this.zzk) {
            this.zzc.zzc(i);
            this.zzd.zzc(i);
        }
        this.zze.zzc(i);
        this.zzj.zzd(j, i, j2, this.zzm);
    }

    private final void zzh(byte[] bArr, int i, int i2) {
        if (!this.zzk) {
            this.zzc.zzd(bArr, i, i2);
            this.zzd.zzd(bArr, i, i2);
        }
        this.zze.zzd(bArr, i, i2);
    }

    private final void zzi(long j, int i, int i2, long j2) {
        if (!this.zzk) {
            zzarg zzargVar = this.zzc;
            zzargVar.zze(i2);
            zzarg zzargVar2 = this.zzd;
            zzargVar2.zze(i2);
            if (this.zzk) {
                if (zzargVar.zzb()) {
                    zzgu zze = zzgv.zze(zzargVar.zza, 4, zzargVar.zzb);
                    this.zza.zzb(zze.zzm);
                    this.zzj.zza(zze);
                    zzargVar.zza();
                } else if (zzargVar2.zzb()) {
                    this.zzj.zzb(zzgv.zzh(zzargVar2.zza, 4, zzargVar2.zzb));
                    zzargVar2.zza();
                }
            } else if (zzargVar.zzb() && zzargVar2.zzb()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(zzargVar.zza, zzargVar.zzb));
                arrayList.add(Arrays.copyOf(zzargVar2.zza, zzargVar2.zzb));
                zzgu zze2 = zzgv.zze(zzargVar.zza, 4, zzargVar.zzb);
                zzgt zzh = zzgv.zzh(zzargVar2.zza, 4, zzargVar2.zzb);
                String zzb = zzdr.zzb(zze2.zza, zze2.zzb, zze2.zzc);
                zzaia zzaiaVar = this.zzi;
                zzt zztVar = new zzt();
                zztVar.zza(this.zzh);
                zztVar.zzn(this.zzb);
                zztVar.zzo("video/avc");
                zztVar.zzk(zzb);
                zztVar.zzv(zze2.zze);
                zztVar.zzw(zze2.zzf);
                zzh zzhVar = new zzh();
                zzhVar.zza(zze2.zzj);
                zzhVar.zzb(zze2.zzk);
                zzhVar.zzc(zze2.zzl);
                zzhVar.zze(zze2.zzh + 8);
                zzhVar.zzf(zze2.zzi + 8);
                zztVar.zzF(zzhVar.zzg());
                zztVar.zzC(zze2.zzg);
                zztVar.zzr(arrayList);
                int i3 = zze2.zzm;
                zztVar.zzq(i3);
                zzaiaVar.zzD(zztVar.zzQ());
                this.zzk = true;
                this.zza.zzb(i3);
                this.zzj.zza(zze2);
                this.zzj.zzb(zzh);
                zzargVar.zza();
                zzargVar2.zza();
            }
        }
        zzarg zzargVar3 = this.zze;
        if (zzargVar3.zze(i2)) {
            int zza = zzgv.zza(zzargVar3.zza, zzargVar3.zzb);
            zzey zzeyVar = this.zzn;
            zzeyVar.zzb(zzargVar3.zza, zza);
            zzeyVar.zzh(4);
            this.zza.zzc(j2, zzeyVar);
        }
        if (this.zzj.zze(j, i, this.zzk)) {
            this.zzm = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzf = 0L;
        this.zzm = false;
        this.zzl = C1848C.TIME_UNSET;
        zzgv.zzj(this.zzg);
        this.zzc.zza();
        this.zzd.zza();
        this.zze.zza();
        this.zza.zze();
        zzaqv zzaqvVar = this.zzj;
        if (zzaqvVar != null) {
            zzaqvVar.zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzh = zzasdVar.zzc();
        zzaia zzt = zzagrVar.zzt(zzasdVar.zzb(), 2);
        this.zzi = zzt;
        this.zzj = new zzaqv(zzt, false, false);
        this.zza.zza(zzagrVar, zzasdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        this.zzl = j;
        int i2 = i & 2;
        this.zzm = (i2 != 0) | this.zzm;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    @Override // com.google.android.gms.internal.ads.zzaqp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzd(com.google.android.gms.internal.ads.zzey r15) {
        /*
            r14 = this;
            com.google.android.gms.internal.ads.zzaia r1 = r14.zzi
            r1.getClass()
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfq.zza
            int r1 = r15.zzg()
            int r7 = r15.zze()
            byte[] r8 = r15.zzi()
            long r2 = r14.zzf
            int r4 = r15.zzd()
            long r4 = (long) r4
            long r2 = r2 + r4
            r14.zzf = r2
            com.google.android.gms.internal.ads.zzaia r2 = r14.zzi
            int r3 = r15.zzd()
            r2.zzc(r15, r3)
        L26:
            boolean[] r2 = r14.zzg
            int r2 = com.google.android.gms.internal.ads.zzgv.zzi(r8, r1, r7, r2)
            if (r2 == r7) goto L68
            int r3 = r2 + 3
            r3 = r8[r3]
            r9 = r3 & 31
            r3 = 3
            if (r2 <= 0) goto L41
            int r4 = r2 + (-1)
            r5 = r8[r4]
            if (r5 != 0) goto L41
            r3 = 4
            r11 = r3
            r10 = r4
            goto L43
        L41:
            r10 = r2
            r11 = r3
        L43:
            int r2 = r10 - r1
            if (r2 <= 0) goto L4a
            r14.zzh(r8, r1, r10)
        L4a:
            int r3 = r7 - r10
            long r4 = r14.zzf
            long r12 = (long) r3
            long r4 = r4 - r12
            if (r2 >= 0) goto L55
            int r1 = -r2
        L53:
            r12 = r4
            goto L57
        L55:
            r1 = 0
            goto L53
        L57:
            long r5 = r14.zzl
            r0 = r14
            r4 = r1
            r1 = r12
            r0.zzi(r1, r3, r4, r5)
            long r4 = r14.zzl
            r3 = r9
            r0.zzg(r1, r3, r4)
            int r1 = r10 + r11
            goto L26
        L68:
            r14.zzh(r8, r1, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqw.zzd(com.google.android.gms.internal.ads.zzey):void");
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzm() {
        this.zzi.getClass();
        String str = zzfq.zza;
        this.zza.zzd();
        zzi(this.zzf, 0, 0, this.zzl);
        zzg(this.zzf, 9, this.zzl);
        zzi(this.zzf, 0, 0, this.zzl);
    }
}
