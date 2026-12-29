package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzani implements zzahv {
    public final int zza;
    public final zzhcn zzb;

    public zzani(int i, int[] iArr) {
        this.zza = i;
        this.zzb = iArr != null ? zzhcn.zzf(iArr) : zzhcn.zza();
    }

    public final String toString() {
        zzhcn zzhcnVar = this.zzb;
        ArrayList arrayList = new ArrayList(zzhcnVar.zzg());
        for (int i = 0; i < zzhcnVar.zzg(); i++) {
            arrayList.add(zzfq.zzA(zzhcnVar.zzh(i)));
        }
        String zzA = zzfq.zzA(this.zza);
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder(MA2.m4656e(zzA.length() + 37, 1, obj));
        sb.append("UnsupportedBrands{major=");
        sb.append(zzA);
        sb.append(", compatible=");
        sb.append(obj);
        sb.append("}");
        return sb.toString();
    }
}
