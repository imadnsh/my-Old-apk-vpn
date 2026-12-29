package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzmn {
    private final zznu zzc;
    private final zzea zzd;
    private long zze;
    private int zzf;
    private boolean zzg;
    private zzkb zzh;
    private zzmk zzi;
    private zzmk zzl;
    private zzmk zzm;
    private int zzn;
    private Object zzo;
    private long zzp;
    private final zzlv zzr;
    private final zzbd zza = new zzbd();
    private final zzbe zzb = new zzbe();
    private List zzq = new ArrayList();
    private final zzmk[] zzj = new zzmk[2];
    private final zzmk[] zzk = new zzmk[2];

    public zzmn(zznu zznuVar, zzea zzeaVar, zzlv zzlvVar, zzkb zzkbVar, int i) {
        this.zzc = zznuVar;
        this.zzd = zzeaVar;
        this.zzr = zzlvVar;
        this.zzh = zzkbVar;
    }

    private static zzxt zzD(zzbf zzbfVar, Object obj, long j, long j2, zzbe zzbeVar, zzbd zzbdVar) {
        zzbfVar.zzo(obj, zzbdVar);
        zzbfVar.zzb(zzbdVar.zzc, zzbeVar, 0L);
        zzbfVar.zze(obj);
        zzbdVar.zzb();
        zzbfVar.zzo(obj, zzbdVar);
        int zze = zzbdVar.zze(j);
        return zze == -1 ? new zzxt(obj, j2, zzbdVar.zzf(j)) : new zzxt(obj, zze, zzbdVar.zzd(zze), j2);
    }

    private final void zzE() {
        int i = zzgzb.zzd;
        final zzgyy zzgyyVar = new zzgyy();
        for (zzmk zzmkVar = this.zzi; zzmkVar != null; zzmkVar = zzmkVar.zzp()) {
            zzgyyVar.zzf(zzmkVar.zzg.zza);
        }
        zzmk zzmkVar2 = this.zzj[0];
        final zzxt zzxtVar = zzmkVar2 == null ? null : zzmkVar2.zzg.zza;
        this.zzd.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzmn.this.zzC(zzgyyVar, zzxtVar);
            }
        });
    }

    private final long zzF(Object obj) {
        for (int i = 0; i < this.zzq.size(); i++) {
            zzmk zzmkVar = (zzmk) this.zzq.get(i);
            if (zzmkVar.zzb.equals(obj)) {
                return zzmkVar.zzg.zza.zzd;
            }
        }
        return -1L;
    }

    private final int zzG(zzbf zzbfVar) {
        zzbf zzbfVar2;
        zzmk zzmkVar = this.zzi;
        if (zzmkVar == null) {
            return 0;
        }
        int zze = zzbfVar.zze(zzmkVar.zzb);
        while (true) {
            zzbfVar2 = zzbfVar;
            zze = zzbfVar2.zzl(zze, this.zza, this.zzb, this.zzf, this.zzg);
            while (true) {
                zzmkVar.getClass();
                if (zzmkVar.zzp() == null || zzmkVar.zzg.zzg) {
                    break;
                }
                zzmkVar = zzmkVar.zzp();
            }
            zzmk zzp = zzmkVar.zzp();
            if (zze == -1 || zzp == null || zzbfVar2.zze(zzp.zzb) != zze) {
                break;
            }
            zzmkVar = zzp;
            zzbfVar = zzbfVar2;
        }
        int zzv = zzv(zzmkVar);
        zzmkVar.zzg = zzA(zzbfVar2, zzmkVar.zzg);
        return zzv;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.internal.ads.zzml zzH(com.google.android.gms.internal.ads.zzbf r22, com.google.android.gms.internal.ads.zzmk r23, long r24) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmn.zzH(com.google.android.gms.internal.ads.zzbf, com.google.android.gms.internal.ads.zzmk, long):com.google.android.gms.internal.ads.zzml");
    }

    private final zzml zzI(zzbf zzbfVar, zzxt zzxtVar, long j, long j2, long j3) {
        Object obj = zzxtVar.zza;
        zzbfVar.zzo(obj, this.zza);
        return zzxtVar.zzb() ? zzJ(zzbfVar, obj, zzxtVar.zzb, zzxtVar.zzc, j, zzxtVar.zzd) : zzK(zzbfVar, obj, j2, j3, j, zzxtVar.zzd);
    }

    private final zzml zzJ(zzbf zzbfVar, Object obj, int i, int i2, long j, long j2) {
        zzxt zzxtVar = new zzxt(obj, i, i2, j2);
        Object obj2 = zzxtVar.zza;
        int i3 = zzxtVar.zzb;
        int i4 = zzxtVar.zzc;
        zzbd zzbdVar = this.zza;
        long zzh = zzbfVar.zzo(obj2, zzbdVar).zzh(i3, i4);
        if (i2 == zzbdVar.zzd(i)) {
            zzbdVar.zzi();
        }
        zzbdVar.zzj(i3);
        long j3 = 0;
        if (zzh != C1848C.TIME_UNSET && zzh <= 0) {
            j3 = Math.max(0L, (-1) + zzh);
        }
        return new zzml(zzxtVar, j3, C1848C.TIME_UNSET, j, zzh, false, false, false, false);
    }

    private final zzml zzK(zzbf zzbfVar, Object obj, long j, long j2, long j3, long j4) {
        long j5 = j;
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        int zzf = zzbdVar.zzf(j5);
        if (zzf != -1) {
            zzbdVar.zzj(zzf);
        }
        if (zzf != -1) {
            zzbdVar.zzj(zzf);
        }
        zzxt zzxtVar = new zzxt(obj, j4, zzf);
        boolean zzR = zzR(zzxtVar);
        boolean zzL = zzL(zzbfVar, zzxtVar);
        boolean zzM = zzM(zzbfVar, zzxtVar, zzR);
        long zzN = zzN(zzbfVar, zzxtVar);
        if (zzN != C1848C.TIME_UNSET && j5 >= zzN) {
            j5 = Math.max(0L, zzN - 1);
        }
        return new zzml(zzxtVar, j5, j2, j3, zzN, false, zzR, zzL, zzM);
    }

    private final boolean zzL(zzbf zzbfVar, zzxt zzxtVar) {
        if (!zzR(zzxtVar)) {
            return false;
        }
        Object obj = zzxtVar.zza;
        return zzbfVar.zzb(zzbfVar.zzo(obj, this.zza).zzc, this.zzb, 0L).zzo == zzbfVar.zze(obj);
    }

    private final boolean zzM(zzbf zzbfVar, zzxt zzxtVar, boolean z) {
        int zze = zzbfVar.zze(zzxtVar.zza);
        zzbd zzbdVar = this.zza;
        int i = zzbfVar.zzd(zze, zzbdVar, false).zzc;
        zzbe zzbeVar = this.zzb;
        return !zzbfVar.zzb(i, zzbeVar, 0L).zzi && zzbfVar.zzl(zze, zzbdVar, zzbeVar, this.zzf, this.zzg) == -1 && z;
    }

    private final long zzN(zzbf zzbfVar, zzxt zzxtVar) {
        Object obj = zzxtVar.zza;
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        if (zzxtVar.zzb()) {
            return zzbdVar.zzh(zzxtVar.zzb, zzxtVar.zzc);
        }
        int i = zzxtVar.zze;
        if (i == -1) {
            return zzbdVar.zzd;
        }
        zzbdVar.zzc(i);
        return 0L;
    }

    private final long zzO(zzbf zzbfVar, Object obj, int i) {
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        zzbdVar.zzc(i);
        long j = zzbdVar.zzg.zza(i).zzi;
        return 0L;
    }

    private static boolean zzP(zzbf zzbfVar, int i, long j, zzbe zzbeVar) {
        if (j == C1848C.TIME_UNSET) {
            zzbfVar.zzb(i, zzbeVar, 0L);
            if (zzbeVar.zzi && !zzbeVar.zzk) {
                return true;
            }
        }
        return false;
    }

    private static final boolean zzQ(zzmk[] zzmkVarArr, long[] jArr, zzmk zzmkVar, long j) {
        for (int i = 0; i < 2; i++) {
            zzmk zzmkVar2 = zzmkVarArr[i];
            if (zzmkVar2 != null) {
                for (zzmk zzp = zzmkVar.zzp(); zzp != null; zzp = zzp.zzp()) {
                    if (zzp.equals(zzmkVar2)) {
                        return true;
                    }
                }
                if (zzmkVar2.equals(zzmkVar)) {
                    long j2 = jArr[i];
                    if (j2 == Long.MIN_VALUE || j2 >= j) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    private static final boolean zzR(zzxt zzxtVar) {
        return !zzxtVar.zzb() && zzxtVar.zze == -1;
    }

    public final zzml zzA(zzbf zzbfVar, zzml zzmlVar) {
        zzxt zzxtVar = zzmlVar.zza;
        boolean zzR = zzR(zzxtVar);
        boolean zzL = zzL(zzbfVar, zzxtVar);
        boolean zzM = zzM(zzbfVar, zzxtVar, zzR);
        long zzN = zzN(zzbfVar, zzxtVar);
        Object obj = zzxtVar.zza;
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        if (zzxtVar.zzb()) {
            zzbdVar.zzj(zzxtVar.zzb);
        } else {
            int i = zzxtVar.zze;
            if (i != -1) {
                zzbdVar.zzj(i);
            }
        }
        return new zzml(zzxtVar, zzmlVar.zzb, zzmlVar.zzc, zzmlVar.zzd, zzN, false, zzR, zzL, zzM);
    }

    public final zzxt zzB(zzna zznaVar, zzbf zzbfVar, Object obj, long j, boolean z, boolean z2) {
        long zzF;
        int zze;
        Object obj2 = obj;
        zzbd zzbdVar = this.zza;
        int i = zzbfVar.zzo(obj2, zzbdVar).zzc;
        Object obj3 = this.zzo;
        if (obj3 == null || (zze = zzbfVar.zze(obj3)) == -1 || zzbfVar.zzd(zze, zzbdVar, false).zzc != i) {
            zzmk zzmkVar = this.zzi;
            while (true) {
                if (zzmkVar == null) {
                    zzmk zzmkVar2 = this.zzi;
                    while (true) {
                        if (zzmkVar2 != null) {
                            int zze2 = zzbfVar.zze(zzmkVar2.zzb);
                            if (zze2 != -1 && zzbfVar.zzd(zze2, zzbdVar, false).zzc == i) {
                                zzF = zzmkVar2.zzg.zza.zzd;
                                break;
                            }
                            zzmkVar2 = zzmkVar2.zzp();
                        } else {
                            zzF = zzF(obj2);
                            if (zzF == -1) {
                                zzF = this.zze;
                                this.zze = 1 + zzF;
                                if (this.zzi == null) {
                                    this.zzo = obj2;
                                    this.zzp = zzF;
                                }
                            }
                        }
                    }
                } else {
                    if (zzmkVar.zzb.equals(obj2)) {
                        zzF = zzmkVar.zzg.zza.zzd;
                        break;
                    }
                    zzmkVar = zzmkVar.zzp();
                }
            }
        } else {
            zzF = this.zzp;
        }
        long j2 = zzF;
        if (!z && !z2) {
            zzxt zzxtVar = zznaVar.zzb;
            zzxt zzD = zzD(zzbfVar, obj2, j, j2, this.zzb, zzbdVar);
            if (zzxtVar.zzb() && zzxtVar.equals(zzD)) {
                return zzxtVar;
            }
            zzbfVar.zzo(obj2, zzbdVar);
            return new zzxt(obj2, j2, zzbdVar.zzf(j));
        }
        zzbfVar.zzo(obj2, zzbdVar);
        int i2 = zzbdVar.zzc;
        zzbe zzbeVar = this.zzb;
        zzbfVar.zzb(i2, zzbeVar, 0L);
        for (int zze3 = zzbfVar.zze(obj); zze3 >= zzbeVar.zzn; zze3--) {
            zzbfVar.zzd(zze3, zzbdVar, true);
            zzbdVar.zzb();
            if (zzbdVar.zze(zzbdVar.zzd) != -1) {
                obj2 = zzbdVar.zzb;
                obj2.getClass();
            }
        }
        zzxt zzD2 = zzD(zzbfVar, obj2, j, j2, zzbeVar, zzbdVar);
        int i3 = zzD2.zzb;
        if (i3 == -1 || z) {
            return zzD2;
        }
        Object obj4 = zzD2.zza;
        zzbfVar.zzo(obj4, zzbdVar);
        long j3 = zzbdVar.zzg.zza(i3).zza;
        return j != 0 ? new zzxt(obj4, zzD2.zzd, zzbdVar.zzf(j)) : zzD2;
    }

    public final /* synthetic */ void zzC(zzgyy zzgyyVar, zzxt zzxtVar) {
        this.zzc.zzz(zzgyyVar.zzi(), zzxtVar);
    }

    public final int zza(zzbf zzbfVar, int i) {
        this.zzf = i;
        return zzG(zzbfVar);
    }

    public final int zzb(zzbf zzbfVar, boolean z) {
        this.zzg = z;
        return zzG(zzbfVar);
    }

    public final void zzc(zzbf zzbfVar, zzkb zzkbVar) {
        this.zzh = zzkbVar;
        long j = zzkbVar.zzb;
        zzj();
    }

    public final boolean zzd(zzxr zzxrVar) {
        zzmk zzmkVar = this.zzl;
        return zzmkVar != null && zzmkVar.zza == zzxrVar;
    }

    public final boolean zze(zzxr zzxrVar) {
        zzmk zzmkVar = this.zzm;
        return zzmkVar != null && zzmkVar.zza == zzxrVar;
    }

    public final void zzf(long j) {
        zzmk zzmkVar = this.zzl;
        if (zzmkVar != null) {
            zzmkVar.zzi(j);
        }
    }

    public final boolean zzg() {
        zzmk zzmkVar = this.zzl;
        if (zzmkVar != null) {
            return !zzmkVar.zzg.zzi && zzmkVar.zzd() && this.zzl.zzg.zze != C1848C.TIME_UNSET && this.zzn < 100;
        }
        return true;
    }

    public final zzml zzh(long j, zzna zznaVar) {
        zzmk zzmkVar = this.zzl;
        return zzmkVar == null ? zzI(zznaVar.zza, zznaVar.zzb, zznaVar.zzc, zznaVar.zzt, C1848C.TIME_UNSET) : zzH(zznaVar.zza, zzmkVar, j);
    }

    public final zzmk zzi(zzml zzmlVar) {
        zzmk zzmkVar;
        zzmk zzmkVar2 = this.zzl;
        long zza = zzmkVar2 == null ? 1000000000000L : (zzmkVar2.zza() + zzmkVar2.zzg.zze) - zzmlVar.zzb;
        int i = 0;
        while (true) {
            if (i >= this.zzq.size()) {
                zzmkVar = null;
                break;
            }
            zzml zzmlVar2 = ((zzmk) this.zzq.get(i)).zzg;
            long j = zzmlVar2.zze;
            long j2 = zzmlVar.zze;
            if ((j == C1848C.TIME_UNSET || j == j2) && zzmlVar2.zzb == zzmlVar.zzb && zzmlVar2.zza.equals(zzmlVar.zza)) {
                zzmkVar = (zzmk) this.zzq.remove(i);
                break;
            }
            i++;
        }
        if (zzmkVar == null) {
            zzmkVar = this.zzr.zza(zzmlVar, zza);
        } else {
            zzmkVar.zzg = zzmlVar;
            zzmkVar.zzb(zza);
        }
        zzmk zzmkVar3 = this.zzl;
        if (zzmkVar3 != null) {
            zzmkVar3.zzo(zzmkVar);
        } else {
            this.zzi = zzmkVar;
            Arrays.fill(this.zzj, zzmkVar);
            Arrays.fill(this.zzk, zzmkVar);
        }
        this.zzo = null;
        this.zzl = zzmkVar;
        this.zzn++;
        zzE();
        return zzmkVar;
    }

    public final void zzj() {
        if (this.zzq.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.zzq.size(); i++) {
            ((zzmk) this.zzq.get(i)).zzn();
        }
        this.zzq = arrayList;
        this.zzm = null;
        zzw();
    }

    public final zzmk zzk() {
        return this.zzl;
    }

    public final zzmk zzl() {
        return this.zzm;
    }

    public final zzmk zzm() {
        return this.zzi;
    }

    public final zzmk zzn(int i) {
        return this.zzj[i];
    }

    public final zzmk zzo() {
        for (zzmk zzmkVar = this.zzi; zzmkVar != null; zzmkVar = zzmkVar.zzp()) {
            zzmk[] zzmkVarArr = this.zzj;
            for (int i = 0; i < 2; i++) {
                if (zzmkVar.equals(zzmkVarArr[i])) {
                    return zzmkVar;
                }
            }
        }
        return null;
    }

    public final zzmk zzp() {
        Object[] objArr = this.zzj;
        zzmk zzmkVar = objArr[0];
        for (zzmk zzmkVar2 = this.zzi; zzmkVar2 != null; zzmkVar2 = zzmkVar2.zzp()) {
            int i = 0;
            while (true) {
                if (i >= 2) {
                    break;
                }
                if (zzmkVar2.equals(objArr[i])) {
                    zzmkVar = zzmkVar2;
                    break;
                }
                i++;
            }
        }
        return zzmkVar;
    }

    public final zzmk zzq(int i) {
        return this.zzk[i];
    }

    public final zzmk zzr() {
        for (zzmk zzmkVar = this.zzi; zzmkVar != null; zzmkVar = zzmkVar.zzp()) {
            zzmk[] zzmkVarArr = this.zzk;
            for (int i = 0; i < 2; i++) {
                if (zzmkVar.equals(zzmkVarArr[i])) {
                    return zzmkVar;
                }
            }
        }
        return null;
    }

    public final zzmk zzs() {
        int i = 0;
        while (true) {
            zzmk[] zzmkVarArr = this.zzj;
            if (i >= 2) {
                zzmk zzmkVar = zzmkVarArr[0];
                zzmkVar.getClass();
                return zzmkVar;
            }
            zzmk[] zzmkVarArr2 = this.zzk;
            if (Objects.equals(zzmkVarArr2[i], zzmkVarArr[i])) {
                zzmk zzmkVar2 = zzmkVarArr[i];
                zzmkVar2.getClass();
                zzmkVarArr2[i] = zzmkVar2.zzp();
            }
            zzmk zzmkVar3 = zzmkVarArr[i];
            zzmkVar3.getClass();
            zzmkVarArr[i] = zzmkVar3.zzp();
            zzE();
            zzmkVarArr[i].getClass();
            i++;
        }
    }

    public final void zzt() {
        int i = 0;
        while (true) {
            zzmk[] zzmkVarArr = this.zzk;
            if (i >= 2) {
                return;
            }
            zzmk zzmkVar = zzmkVarArr[i];
            zzmkVar.getClass();
            zzmkVarArr[i] = zzmkVar.zzp();
            zzE();
            i++;
        }
    }

    public final zzmk zzu() {
        if (this.zzi == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            zzmk[] zzmkVarArr = this.zzj;
            if (i2 >= 2) {
                break;
            }
            if (this.zzi.equals(zzmkVarArr[i2])) {
                zzmkVarArr[i2] = this.zzi.zzp();
            }
            i2++;
        }
        this.zzi.getClass();
        while (true) {
            zzmk[] zzmkVarArr2 = this.zzk;
            if (i >= 2) {
                break;
            }
            if (this.zzi.equals(zzmkVarArr2[i])) {
                zzmkVarArr2[i] = this.zzi.zzp();
            }
            i++;
        }
        zzmk zzmkVar = this.zzi;
        zzmkVar.getClass();
        zzmkVar.zzn();
        int i3 = this.zzn - 1;
        this.zzn = i3;
        if (i3 == 0) {
            this.zzl = null;
            zzmk zzmkVar2 = this.zzi;
            this.zzo = zzmkVar2.zzb;
            this.zzp = zzmkVar2.zzg.zza.zzd;
        }
        this.zzi = this.zzi.zzp();
        zzE();
        return this.zzi;
    }

    public final int zzv(zzmk zzmkVar) {
        zzmk[] zzmkVarArr;
        zzmkVar.getClass();
        if (zzmkVar.equals(this.zzl)) {
            return 0;
        }
        this.zzl = zzmkVar;
        int i = 0;
        while (zzmkVar.zzp() != null) {
            zzmkVar = zzmkVar.zzp();
            zzmkVar.getClass();
            int i2 = 0;
            while (true) {
                zzmkVarArr = this.zzj;
                if (i2 >= 2) {
                    break;
                }
                if (zzmkVar.equals(zzmkVarArr[i2])) {
                    zzmk zzmkVar2 = this.zzi;
                    zzmkVarArr[i2] = zzmkVar2;
                    this.zzk[i2] = zzmkVar2;
                    i = 3;
                }
                i2++;
            }
            int i3 = 0;
            while (true) {
                zzmk[] zzmkVarArr2 = this.zzk;
                if (i3 < 2) {
                    if (zzmkVar.equals(zzmkVarArr2[i3])) {
                        zzmkVarArr2[i3] = zzmkVarArr[i3];
                        i |= 2;
                    }
                    i3++;
                }
            }
            zzmkVar.zzn();
            this.zzn--;
        }
        zzmk zzmkVar3 = this.zzl;
        zzmkVar3.getClass();
        zzmkVar3.zzo(null);
        zzE();
        return i;
    }

    public final void zzw() {
        zzmk zzmkVar = this.zzm;
        if (zzmkVar == null || zzmkVar.zze()) {
            this.zzm = null;
            for (int i = 0; i < this.zzq.size(); i++) {
                zzmk zzmkVar2 = (zzmk) this.zzq.get(i);
                if (!zzmkVar2.zze()) {
                    this.zzm = zzmkVar2;
                    return;
                }
            }
        }
    }

    public final zzmk zzx(zzxr zzxrVar) {
        for (int i = 0; i < this.zzq.size(); i++) {
            zzmk zzmkVar = (zzmk) this.zzq.get(i);
            if (zzmkVar.zza == zzxrVar) {
                return zzmkVar;
            }
        }
        return null;
    }

    public final void zzy() {
        if (this.zzn == 0) {
            return;
        }
        zzmk zzmkVar = this.zzi;
        zzmkVar.getClass();
        this.zzo = zzmkVar.zzb;
        this.zzp = zzmkVar.zzg.zza.zzd;
        while (zzmkVar != null) {
            zzmkVar.zzn();
            zzmkVar = zzmkVar.zzp();
        }
        this.zzi = null;
        this.zzl = null;
        Arrays.fill(this.zzj, (Object) null);
        Arrays.fill(this.zzk, (Object) null);
        this.zzn = 0;
        zzE();
    }

    public final int zzz(zzbf zzbfVar, long j, long[] jArr, long[] jArr2) {
        zzml zzH;
        long j2;
        zzml zzmlVar;
        int i;
        zzml zzmlVar2;
        zzmk zzmkVar = null;
        for (zzmk zzmkVar2 = this.zzi; zzmkVar2 != null; zzmkVar2 = zzmkVar2.zzp()) {
            zzml zzmlVar3 = zzmkVar2.zzg;
            if (zzmkVar != null) {
                zzH = zzH(zzbfVar, zzmkVar, j);
                if (zzH != null && zzmlVar3.zza.equals(zzH.zza)) {
                    long j3 = zzmlVar3.zzb;
                    long j4 = zzH.zzb;
                    if (j3 == j4) {
                        zzmlVar = zzmlVar3;
                        j2 = C1848C.TIME_UNSET;
                        i = 0;
                    } else {
                        j2 = C1848C.TIME_UNSET;
                        long j5 = zzmlVar3.zzc;
                        if (j5 != C1848C.TIME_UNSET) {
                            zzmlVar = zzmlVar3;
                            i = 0;
                            long j6 = zzH.zzc;
                            if (j6 != C1848C.TIME_UNSET) {
                                if (Math.abs((j4 - j6) - (j3 - j5)) >= 5000000) {
                                }
                            }
                        }
                    }
                    if (j3 != j4) {
                        zzmlVar2 = zzmlVar;
                        zzH = zzH.zza(j3, zzmlVar2.zzc);
                    } else {
                        zzmlVar2 = zzmlVar;
                    }
                }
                return zzv(zzmkVar);
            }
            zzH = zzA(zzbfVar, zzmlVar3);
            zzmlVar2 = zzmlVar3;
            j2 = C1848C.TIME_UNSET;
            i = 0;
            zzmkVar2.zzg = zzH.zzb(zzmlVar2.zzd);
            long j7 = zzmlVar2.zze;
            long j8 = zzH.zze;
            if (j7 != j8) {
                long zza = j8 == j2 ? Long.MAX_VALUE : j8 + zzmkVar2.zza();
                boolean z = zzmkVar2.zzg.zzf;
                boolean zzQ = zzQ(this.zzj, jArr, zzmkVar2, zza);
                boolean zzQ2 = zzQ(this.zzk, jArr2, zzmkVar2, zza);
                int zzv = zzv(zzmkVar2);
                if (zzv != 0) {
                    return zzv;
                }
                int i2 = (!zzQ || (j7 == j2 && zzmlVar2.zza.zze == -1)) ? i : 1;
                return zzQ2 ? i2 | 2 : i2;
            }
            zzmkVar = zzmkVar2;
        }
        return 0;
    }
}
