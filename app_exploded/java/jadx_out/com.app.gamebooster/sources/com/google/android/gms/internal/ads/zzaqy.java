package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqy implements zzaqp {
    private final zzars zza;
    private String zzb;
    private zzaia zzc;
    private zzaqx zzd;
    private boolean zze;
    private long zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzarg zzg = new zzarg(32, 128);
    private final zzarg zzh = new zzarg(33, 128);
    private final zzarg zzi = new zzarg(34, 128);
    private final zzarg zzj = new zzarg(39, 128);
    private final zzarg zzk = new zzarg(40, 128);
    private long zzm = C1848C.TIME_UNSET;
    private final zzey zzn = new zzey();

    public zzaqy(zzars zzarsVar, String str) {
        this.zza = zzarsVar;
    }

    private final void zzg(long j, int i, int i2, long j2) {
        this.zzd.zzb(j, i, i2, j2, this.zze);
        if (!this.zze) {
            this.zzg.zzc(i2);
            this.zzh.zzc(i2);
            this.zzi.zzc(i2);
        }
        this.zzj.zzc(i2);
        this.zzk.zzc(i2);
    }

    private final void zzh(byte[] bArr, int i, int i2) {
        this.zzd.zzc(bArr, i, i2);
        if (!this.zze) {
            this.zzg.zzd(bArr, i, i2);
            this.zzh.zzd(bArr, i, i2);
            this.zzi.zzd(bArr, i, i2);
        }
        this.zzj.zzd(bArr, i, i2);
        this.zzk.zzd(bArr, i, i2);
    }

    private final void zzi(long j, int i, int i2, long j2) {
        this.zzd.zzd(j, i, this.zze);
        if (!this.zze) {
            zzarg zzargVar = this.zzg;
            zzargVar.zze(i2);
            zzarg zzargVar2 = this.zzh;
            zzargVar2.zze(i2);
            zzarg zzargVar3 = this.zzi;
            zzargVar3.zze(i2);
            if (zzargVar.zzb() && zzargVar2.zzb() && zzargVar3.zzb()) {
                String str = this.zzb;
                int i3 = zzargVar.zzb;
                byte[] bArr = new byte[zzargVar2.zzb + i3 + zzargVar3.zzb];
                System.arraycopy(zzargVar.zza, 0, bArr, 0, i3);
                System.arraycopy(zzargVar2.zza, 0, bArr, zzargVar.zzb, zzargVar2.zzb);
                System.arraycopy(zzargVar3.zza, 0, bArr, zzargVar.zzb + zzargVar2.zzb, zzargVar3.zzb);
                String str2 = null;
                zzgp zzg = zzgv.zzg(zzargVar2.zza, 3, zzargVar2.zzb, null);
                zzgk zzgkVar = zzg.zzb;
                if (zzgkVar != null) {
                    int i4 = zzgkVar.zzf;
                    int[] iArr = zzgkVar.zze;
                    int i5 = zzgkVar.zzd;
                    str2 = zzdr.zzc(zzgkVar.zza, zzgkVar.zzb, zzgkVar.zzc, i5, iArr, i4);
                }
                zzt zztVar = new zzt();
                zztVar.zza(str);
                zztVar.zzn(MimeTypes.VIDEO_MP2T);
                zztVar.zzo("video/hevc");
                zztVar.zzk(str2);
                zztVar.zzv(zzg.zze);
                zztVar.zzw(zzg.zzf);
                zztVar.zzx(zzg.zzg);
                zztVar.zzy(zzg.zzh);
                zzh zzhVar = new zzh();
                zzhVar.zza(zzg.zzk);
                zzhVar.zzb(zzg.zzl);
                zzhVar.zzc(zzg.zzm);
                zzhVar.zze(zzg.zzc + 8);
                zzhVar.zzf(zzg.zzd + 8);
                zztVar.zzF(zzhVar.zzg());
                zztVar.zzC(zzg.zzi);
                zztVar.zzq(zzg.zzj);
                zztVar.zzG(zzg.zza + 1);
                zztVar.zzr(Collections.singletonList(bArr));
                zzv zzQ = zztVar.zzQ();
                this.zzc.zzD(zzQ);
                int i6 = zzQ.zzr;
                zzgvz.zzh(i6 != -1);
                this.zza.zzb(i6);
                this.zze = true;
            }
        }
        zzarg zzargVar4 = this.zzj;
        if (zzargVar4.zze(i2)) {
            int zza = zzgv.zza(zzargVar4.zza, zzargVar4.zzb);
            zzey zzeyVar = this.zzn;
            zzeyVar.zzb(zzargVar4.zza, zza);
            zzeyVar.zzk(5);
            this.zza.zzc(j2, zzeyVar);
        }
        zzarg zzargVar5 = this.zzk;
        if (zzargVar5.zze(i2)) {
            int zza2 = zzgv.zza(zzargVar5.zza, zzargVar5.zzb);
            zzey zzeyVar2 = this.zzn;
            zzeyVar2.zzb(zzargVar5.zza, zza2);
            zzeyVar2.zzk(5);
            this.zza.zzc(j2, zzeyVar2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzl = 0L;
        this.zzm = C1848C.TIME_UNSET;
        zzgv.zzj(this.zzf);
        this.zzg.zza();
        this.zzh.zza();
        this.zzi.zza();
        this.zzj.zza();
        this.zzk.zza();
        this.zza.zze();
        zzaqx zzaqxVar = this.zzd;
        if (zzaqxVar != null) {
            zzaqxVar.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzb = zzasdVar.zzc();
        zzaia zzt = zzagrVar.zzt(zzasdVar.zzb(), 2);
        this.zzc = zzt;
        this.zzd = new zzaqx(zzt);
        this.zza.zza(zzagrVar, zzasdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        this.zzm = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        this.zzc.getClass();
        String str = zzfq.zza;
        while (zzeyVar.zzd() > 0) {
            int zzg = zzeyVar.zzg();
            int zze = zzeyVar.zze();
            byte[] zzi = zzeyVar.zzi();
            this.zzl += zzeyVar.zzd();
            this.zzc.zzc(zzeyVar, zzeyVar.zzd());
            while (zzg < zze) {
                int zzi2 = zzgv.zzi(zzi, zzg, zze, this.zzf);
                if (zzi2 == zze) {
                    zzh(zzi, zzg, zze);
                    return;
                }
                int i = zzi[zzi2 + 3] & 126;
                int i2 = 3;
                if (zzi2 > 0) {
                    int i3 = zzi2 - 1;
                    if (zzi[i3] == 0) {
                        i2 = 4;
                        zzi2 = i3;
                    }
                }
                int i4 = zzi2 - zzg;
                if (i4 > 0) {
                    zzh(zzi, zzg, zzi2);
                }
                int i5 = zze - zzi2;
                long j = this.zzl - i5;
                zzi(j, i5, i4 < 0 ? -i4 : 0, this.zzm);
                zzg(j, i5, i >> 1, this.zzm);
                zzg = zzi2 + i2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzm() {
        this.zzc.getClass();
        String str = zzfq.zza;
        this.zza.zzd();
        zzi(this.zzl, 0, 0, this.zzm);
        zzg(this.zzl, 0, 48, this.zzm);
    }
}
