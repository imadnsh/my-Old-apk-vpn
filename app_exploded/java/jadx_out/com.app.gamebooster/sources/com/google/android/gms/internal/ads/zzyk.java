package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzyk extends zzxa {
    private static final zzak zza;
    private final zzxv[] zzb;
    private final List zzc;
    private final zzbf[] zzd;
    private final ArrayList zze;
    private int zzf = -1;
    private long[][] zzg;
    private zzyi zzh;
    private final zzxd zzi;

    static {
        zzz zzzVar = new zzz();
        zzzVar.zza("MergingMediaSource");
        zza = zzzVar.zzc();
    }

    public zzyk(boolean z, boolean z2, zzxd zzxdVar, zzxv... zzxvVarArr) {
        this.zzb = zzxvVarArr;
        this.zzi = zzxdVar;
        this.zze = new ArrayList(Arrays.asList(zzxvVarArr));
        this.zzc = new ArrayList(zzxvVarArr.length);
        int i = 0;
        while (true) {
            int length = zzxvVarArr.length;
            if (i >= length) {
                this.zzd = new zzbf[length];
                this.zzg = new long[0][];
                new HashMap();
                zzhaq.zzb(8).zzb(2).zza();
                return;
            }
            this.zzc.add(new ArrayList());
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzB(zzak zzakVar) {
        this.zzb[0].zzB(zzakVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzE(zzxr zzxrVar) {
        zzyh zzyhVar = (zzyh) zzxrVar;
        int i = 0;
        while (true) {
            zzxv[] zzxvVarArr = this.zzb;
            if (i >= zzxvVarArr.length) {
                return;
            }
            List list = (List) this.zzc.get(i);
            zzxr zza2 = zzyhVar.zza(i);
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((zzyj) list.get(i2)).zzb().equals(zza2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            zzxvVarArr[i].zzE(zzyhVar.zza(i));
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final zzxr zzH(zzxt zzxtVar, zzabv zzabvVar, long j) {
        zzbf[] zzbfVarArr = this.zzd;
        zzxv[] zzxvVarArr = this.zzb;
        int length = zzxvVarArr.length;
        zzxr[] zzxrVarArr = new zzxr[length];
        int zze = zzbfVarArr[0].zze(zzxtVar.zza);
        for (int i = 0; i < length; i++) {
            zzxt zza2 = zzxtVar.zza(zzbfVarArr[i].zzf(zze));
            zzxrVarArr[i] = zzxvVarArr[i].zzH(zza2, zzabvVar, j - this.zzg[zze][i]);
            ((List) this.zzc.get(i)).add(new zzyj(zza2, zzxrVarArr[i], null));
        }
        return new zzyh(this.zzi, this.zzg[zze], zzxrVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final zzak zzK() {
        zzxv[] zzxvVarArr = this.zzb;
        return zzxvVarArr.length > 0 ? zzxvVarArr[0].zzK() : zza;
    }

    @Override // com.google.android.gms.internal.ads.zzxa, com.google.android.gms.internal.ads.zzwt
    public final void zza(zziu zziuVar) {
        super.zza(zziuVar);
        int i = 0;
        while (true) {
            zzxv[] zzxvVarArr = this.zzb;
            if (i >= zzxvVarArr.length) {
                return;
            }
            zzw(Integer.valueOf(i), zzxvVarArr[i]);
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxa, com.google.android.gms.internal.ads.zzwt
    public final void zzd() {
        super.zzd();
        Arrays.fill(this.zzd, (Object) null);
        this.zzf = -1;
        this.zzh = null;
        ArrayList arrayList = this.zze;
        arrayList.clear();
        Collections.addAll(arrayList, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzxa, com.google.android.gms.internal.ads.zzxv
    public final void zzu() throws IOException {
        zzyi zzyiVar = this.zzh;
        if (zzyiVar != null) {
            throw zzyiVar;
        }
        super.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzxa
    public final /* bridge */ /* synthetic */ void zzv(Object obj, zzxv zzxvVar, zzbf zzbfVar) {
        int i;
        Integer num = (Integer) obj;
        if (this.zzh != null) {
            return;
        }
        if (this.zzf == -1) {
            i = zzbfVar.zzc();
            this.zzf = i;
        } else {
            int zzc = zzbfVar.zzc();
            int i2 = this.zzf;
            if (zzc != i2) {
                this.zzh = new zzyi(0);
                return;
            }
            i = i2;
        }
        if (this.zzg.length == 0) {
            this.zzg = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, this.zzd.length);
        }
        ArrayList arrayList = this.zze;
        arrayList.remove(zzxvVar);
        zzbf[] zzbfVarArr = this.zzd;
        zzbfVarArr[num.intValue()] = zzbfVar;
        if (arrayList.isEmpty()) {
            zze(zzbfVarArr[0]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxa
    public final /* bridge */ /* synthetic */ zzxt zzy(Object obj, zzxt zzxtVar) {
        int intValue = ((Integer) obj).intValue();
        List list = this.zzc;
        List list2 = (List) list.get(intValue);
        for (int i = 0; i < list2.size(); i++) {
            if (((zzyj) list2.get(i)).zza().equals(zzxtVar)) {
                return ((zzyj) ((List) list.get(0)).get(i)).zza();
            }
        }
        return null;
    }
}
