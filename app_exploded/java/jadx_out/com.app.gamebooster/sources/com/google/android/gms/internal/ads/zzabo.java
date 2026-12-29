package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.Arrays;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzabo extends zzabr {
    public abstract Pair zzj(zzabn zzabnVar, int[][][] iArr, int[] iArr2, zzxt zzxtVar, zzbf zzbfVar) throws zzjr;

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzs(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final zzabs zzt(zznk[] zznkVarArr, zzzx zzzxVar, zzxt zzxtVar, zzbf zzbfVar) throws zzjr {
        int[] iArr;
        int[] iArr2 = new int[3];
        zzbg[][] zzbgVarArr = new zzbg[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i = 0; i < 3; i++) {
            int i2 = zzzxVar.zzb;
            zzbgVarArr[i] = new zzbg[i2];
            iArr3[i] = new int[i2][];
        }
        int i3 = 2;
        int[] iArr4 = new int[2];
        for (int i4 = 0; i4 < 2; i4++) {
            iArr4[i4] = zznkVarArr[i4].zzu();
        }
        int i5 = 0;
        while (i5 < zzzxVar.zzb) {
            zzbg zza = zzzxVar.zza(i5);
            int i6 = zza.zzc;
            int i7 = i3;
            int i8 = 0;
            int i9 = 0;
            boolean z = true;
            while (i8 < i3) {
                zznk zznkVar = zznkVarArr[i8];
                int i10 = 0;
                for (int i11 = 0; i11 < zza.zza; i11++) {
                    i10 = Math.max(i10, zznkVar.zzae(zza.zza(i11)) & 7);
                }
                boolean z2 = iArr2[i8] == 0;
                if (i10 > i9) {
                    z = z2;
                    i7 = i8;
                    i9 = i10;
                } else if (i10 == i9 && i6 == 5 && !z && z2) {
                    i7 = i8;
                    i9 = i10;
                    z = true;
                }
                i8++;
                i3 = 2;
            }
            if (i7 == i3) {
                iArr = new int[zza.zza];
            } else {
                zznk zznkVar2 = zznkVarArr[i7];
                int i12 = zza.zza;
                int[] iArr5 = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr5[i13] = zznkVar2.zzae(zza.zza(i13));
                }
                iArr = iArr5;
            }
            int i14 = iArr2[i7];
            zzbgVarArr[i7][i14] = zza;
            iArr3[i7][i14] = iArr;
            iArr2[i7] = i14 + 1;
            i5++;
            i3 = 2;
        }
        zzzx[] zzzxVarArr = new zzzx[i3];
        String[] strArr = new String[i3];
        int[] iArr6 = new int[i3];
        int i15 = 0;
        while (i15 < i3) {
            int i16 = iArr2[i15];
            zzzxVarArr[i15] = new zzzx((zzbg[]) zzfq.zzb(zzbgVarArr[i15], i16));
            iArr3[i15] = (int[][]) zzfq.zzb(iArr3[i15], i16);
            strArr[i15] = zznkVarArr[i15].zzV();
            iArr6[i15] = zznkVarArr[i15].zza();
            i15++;
            i3 = 2;
        }
        int i17 = i3;
        zzabn zzabnVar = new zzabn(strArr, iArr6, zzzxVarArr, iArr4, iArr3, new zzzx((zzbg[]) zzfq.zzb(zzbgVarArr[i17], iArr2[i17])));
        Pair zzj = zzj(zzabnVar, iArr3, iArr4, zzxtVar, zzbfVar);
        zzabp[] zzabpVarArr = (zzabp[]) zzj.second;
        int length = zzabpVarArr.length;
        List[] listArr = new List[length];
        for (int i18 = 0; i18 < zzabpVarArr.length; i18++) {
            zzabp zzabpVar = zzabpVarArr[i18];
            listArr[i18] = zzabpVar != null ? zzgzb.zzj(zzabpVar) : zzgzb.zzi();
        }
        zzgyy zzgyyVar = new zzgyy();
        for (int i19 = 0; i19 < 2; i19++) {
            zzzx zzb = zzabnVar.zzb(i19);
            int i20 = 0;
            while (i20 < zzb.zzb) {
                zzbg zza2 = zzb.zza(i20);
                boolean z3 = zzabnVar.zzd(i19, i20, false) != 0;
                int i21 = zza2.zza;
                int[] iArr7 = new int[i21];
                boolean[] zArr = new boolean[i21];
                for (int i22 = 0; i22 < i21; i22++) {
                    iArr7[i22] = zzabnVar.zzc(i19, i20, i22) & 7;
                    int i23 = 0;
                    boolean z4 = false;
                    while (i23 < length) {
                        List list = listArr[i23];
                        int i24 = length;
                        List[] listArr2 = listArr;
                        int i25 = 0;
                        while (true) {
                            if (i25 < list.size()) {
                                zzabp zzabpVar2 = (zzabp) list.get(i25);
                                int i26 = i25;
                                if (zzabpVar2.zza().equals(zza2) && zzabpVar2.zzg(i22) != -1) {
                                    z4 = true;
                                    break;
                                }
                                i25 = i26 + 1;
                            }
                        }
                        i23++;
                        length = i24;
                        listArr = listArr2;
                    }
                    zArr[i22] = z4;
                }
                zzgyyVar.zzf(new zzbm(zza2, z3, iArr7, zArr));
                i20++;
                length = length;
            }
        }
        zzzx zze = zzabnVar.zze();
        for (int i27 = 0; i27 < zze.zzb; i27++) {
            zzbg zza3 = zze.zza(i27);
            int i28 = zza3.zza;
            int[] iArr8 = new int[i28];
            Arrays.fill(iArr8, 0);
            zzgyyVar.zzf(new zzbm(zza3, false, iArr8, new boolean[i28]));
        }
        return new zzabs((zznl[]) zzj.first, (zzabk[]) zzj.second, new zzbn(zzgyyVar.zzi()), zzabnVar);
    }
}
