package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Objects;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgxw extends zzhav implements Serializable {
    final zzgvq zza;
    final zzhav zzb;

    public zzgxw(zzgvq zzgvqVar, zzhav zzhavVar) {
        this.zza = zzgvqVar;
        this.zzb = zzhavVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhav, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzgvq zzgvqVar = this.zza;
        return this.zzb.compare(zzgvqVar.apply(obj), zzgvqVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgxw) {
            zzgxw zzgxwVar = (zzgxw) obj;
            if (this.zza.equals(zzgxwVar.zza) && this.zzb.equals(zzgxwVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    public final String toString() {
        String obj = this.zzb.toString();
        int length = obj.length();
        String obj2 = this.zza.toString();
        return AbstractC8432xM.m35722h(new StringBuilder(length + 12 + obj2.length() + 1), obj, ".onResultOf(", obj2, ")");
    }
}
