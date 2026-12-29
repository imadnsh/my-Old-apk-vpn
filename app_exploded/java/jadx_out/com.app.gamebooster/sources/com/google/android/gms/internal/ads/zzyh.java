package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzyh implements zzxr, zzxq {
    private final zzxr[] zza;
    private final boolean[] zzb;
    private zzxq zzf;
    private zzzx zzg;
    private final ArrayList zzd = new ArrayList();
    private final HashMap zze = new HashMap();
    private zzzo zzi = new zzxc(zzgzb.zzi(), zzgzb.zzi());
    private final IdentityHashMap zzc = new IdentityHashMap();
    private zzxr[] zzh = new zzxr[0];

    public zzyh(zzxd zzxdVar, long[] jArr, zzxr... zzxrVarArr) {
        this.zza = zzxrVarArr;
        this.zzb = new boolean[zzxrVarArr.length];
        for (int i = 0; i < zzxrVarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.zzb[i] = true;
                this.zza[i] = new zzzu(zzxrVarArr[i], j);
            }
        }
    }

    public final zzxr zza(int i) {
        return this.zzb[i] ? ((zzzu) this.zza[i]).zza() : this.zza[i];
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzb() {
        return this.zzi.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzc() {
        return this.zzi.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zzd(zzmi zzmiVar) {
        ArrayList arrayList = this.zzd;
        if (arrayList.isEmpty()) {
            return this.zzi.zzd(zzmiVar);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zzxr) arrayList.get(i)).zzd(zzmiVar);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zze() {
        return this.zzi.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final void zzf(long j) {
        this.zzi.zzf(j);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzl(zzxq zzxqVar, long j) {
        this.zzf = zzxqVar;
        ArrayList arrayList = this.zzd;
        zzxr[] zzxrVarArr = this.zza;
        Collections.addAll(arrayList, zzxrVarArr);
        for (zzxr zzxrVar : zzxrVarArr) {
            zzxrVar.zzl(this, j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzm() throws IOException {
        int i = 0;
        while (true) {
            zzxr[] zzxrVarArr = this.zza;
            if (i >= zzxrVarArr.length) {
                return;
            }
            zzxrVarArr[i].zzm();
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final zzzx zzn() {
        zzzx zzzxVar = this.zzg;
        zzzxVar.getClass();
        return zzzxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzo(zzabk[] zzabkVarArr, boolean[] zArr, zzzm[] zzzmVarArr, boolean[] zArr2, long j) {
        int length;
        int[] iArr;
        int length2 = zzabkVarArr.length;
        int[] iArr2 = new int[length2];
        int[] iArr3 = new int[length2];
        int i = 0;
        int i2 = 0;
        while (true) {
            length = zzabkVarArr.length;
            if (i2 >= length) {
                break;
            }
            zzzm zzzmVar = zzzmVarArr[i2];
            Integer num = zzzmVar == null ? null : (Integer) this.zzc.get(zzzmVar);
            iArr2[i2] = num == null ? -1 : num.intValue();
            zzabk zzabkVar = zzabkVarArr[i2];
            if (zzabkVar != null) {
                String str = zzabkVar.zza().zzb;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        IdentityHashMap identityHashMap = this.zzc;
        identityHashMap.clear();
        zzxr[] zzxrVarArr = this.zza;
        zzzm[] zzzmVarArr2 = new zzzm[length];
        zzzm[] zzzmVarArr3 = new zzzm[length];
        zzabk[] zzabkVarArr2 = new zzabk[length];
        ArrayList arrayList = new ArrayList(zzxrVarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < zzxrVarArr.length) {
            int i4 = i;
            while (i4 < zzabkVarArr.length) {
                zzzmVarArr3[i4] = iArr2[i4] == i3 ? zzzmVarArr[i4] : null;
                if (iArr3[i4] == i3) {
                    zzabk zzabkVar2 = zzabkVarArr[i4];
                    zzabkVar2.getClass();
                    iArr = iArr3;
                    zzbg zzbgVar = (zzbg) this.zze.get(zzabkVar2.zza());
                    zzbgVar.getClass();
                    zzabkVarArr2[i4] = new zzyg(zzabkVar2, zzbgVar);
                } else {
                    iArr = iArr3;
                    zzabkVarArr2[i4] = null;
                }
                i4++;
                iArr3 = iArr;
            }
            int[] iArr4 = iArr3;
            ArrayList arrayList2 = arrayList;
            int i5 = i3;
            long zzo = zzxrVarArr[i3].zzo(zzabkVarArr2, zArr, zzzmVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = zzo;
            } else if (zzo != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < zzabkVarArr.length; i6++) {
                if (iArr4[i6] == i5) {
                    zzzm zzzmVar2 = zzzmVarArr3[i6];
                    zzzmVar2.getClass();
                    zzzmVarArr2[i6] = zzzmVar2;
                    identityHashMap.put(zzzmVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr2[i6] == i5) {
                    zzgvz.zzh(zzzmVarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList2.add(zzxrVarArr[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            iArr3 = iArr4;
            i = 0;
        }
        int i7 = i;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(zzzmVarArr2, i7, zzzmVarArr, i7, length);
        this.zzh = (zzxr[]) arrayList3.toArray(new zzxr[i7]);
        this.zzi = new zzxc(arrayList3, zzhab.zzc(arrayList3, zzyf.zza));
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzp(long j, boolean z) {
        for (zzxr zzxrVar : this.zzh) {
            zzxrVar.zzp(j, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void zzq(zzxr zzxrVar) {
        ArrayList arrayList = this.zzd;
        arrayList.remove(zzxrVar);
        if (arrayList.isEmpty()) {
            zzxr[] zzxrVarArr = this.zza;
            int i = 0;
            for (zzxr zzxrVar2 : zzxrVarArr) {
                i += zzxrVar2.zzn().zzb;
            }
            zzbg[] zzbgVarArr = new zzbg[i];
            int i2 = 0;
            for (int i3 = 0; i3 < zzxrVarArr.length; i3++) {
                zzzx zzn = zzxrVarArr[i3].zzn();
                int i4 = zzn.zzb;
                int i5 = 0;
                while (i5 < i4) {
                    zzbg zza = zzn.zza(i5);
                    int i6 = zza.zza;
                    zzv[] zzvVarArr = new zzv[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        zzv zza2 = zza.zza(i7);
                        zzt zza3 = zza2.zza();
                        String str = zza2.zza;
                        if (str == null) {
                            str = "";
                        }
                        zzxr[] zzxrVarArr2 = zzxrVarArr;
                        int i8 = i2;
                        StringBuilder sb = new StringBuilder(str.length() + MA2.m4652a(i3, 1));
                        sb.append(i3);
                        sb.append(":");
                        sb.append(str);
                        zza3.zza(sb.toString());
                        String str2 = zza2.zzn;
                        if (str2 != null) {
                            StringBuilder sb2 = new StringBuilder(MA2.m4652a(i3, 1) + str2.length());
                            sb2.append(i3);
                            sb2.append(":");
                            sb2.append(str2);
                            zza3.zzm(sb2.toString());
                        }
                        zzvVarArr[i7] = zza3.zzQ();
                        i7++;
                        zzxrVarArr = zzxrVarArr2;
                        i2 = i8;
                    }
                    zzxr[] zzxrVarArr3 = zzxrVarArr;
                    int i9 = i2;
                    String str3 = zza.zzb;
                    StringBuilder sb3 = new StringBuilder(MA2.m4652a(i3, 1) + String.valueOf(str3).length());
                    sb3.append(i3);
                    sb3.append(":");
                    sb3.append(str3);
                    zzbg zzbgVar = new zzbg(sb3.toString(), zzvVarArr);
                    this.zze.put(zzbgVar, zza);
                    i2 = i9 + 1;
                    zzbgVarArr[i9] = zzbgVar;
                    i5++;
                    zzxrVarArr = zzxrVarArr3;
                }
            }
            this.zzg = new zzzx(zzbgVarArr);
            zzxq zzxqVar = this.zzf;
            zzxqVar.getClass();
            zzxqVar.zzq(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzr() {
        int i = 0;
        while (true) {
            zzxr[] zzxrVarArr = this.zza;
            if (i >= zzxrVarArr.length) {
                return;
            }
            zzxrVarArr[i].zzr();
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzs() {
        long j = -9223372036854775807L;
        for (zzxr zzxrVar : this.zzh) {
            long zzs = zzxrVar.zzs();
            if (zzs != C1848C.TIME_UNSET) {
                if (j == C1848C.TIME_UNSET) {
                    for (zzxr zzxrVar2 : this.zzh) {
                        if (zzxrVar2 == zzxrVar) {
                            break;
                        }
                        if (zzxrVar2.zzu(zzs) != zzs) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j = zzs;
                } else if (zzs != j) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (j != C1848C.TIME_UNSET && zzxrVar.zzu(j) != j) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzzn
    public final /* bridge */ /* synthetic */ void zzt(zzzo zzzoVar) {
        zzxq zzxqVar = this.zzf;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzu(long j) {
        long zzu = this.zzh[0].zzu(j);
        int i = 1;
        while (true) {
            zzxr[] zzxrVarArr = this.zzh;
            if (i >= zzxrVarArr.length) {
                return zzu;
            }
            if (zzxrVarArr[i].zzu(zzu) != zzu) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzv(long j, zznq zznqVar) {
        zzxr[] zzxrVarArr = this.zzh;
        return (zzxrVarArr.length > 0 ? zzxrVarArr[0] : this.zza[0]).zzv(j, zznqVar);
    }
}
