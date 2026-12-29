package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzjj {
    public final String zza;
    public final zzv zzb;
    public final zzv zzc;
    public final int zzd;
    public final int zze;

    public zzjj(String str, zzv zzvVar, zzv zzvVar2, int i, int i2) {
        boolean z;
        if (i != 0) {
            z = false;
            i2 = i2 == 0 ? 0 : i2;
            zzgvz.zza(z);
            zzgvz.zza(true ^ TextUtils.isEmpty(str));
            this.zza = str;
            this.zzb = zzvVar;
            zzvVar2.getClass();
            this.zzc = zzvVar2;
            this.zzd = i;
            this.zze = i2;
        }
        z = true;
        zzgvz.zza(z);
        zzgvz.zza(true ^ TextUtils.isEmpty(str));
        this.zza = str;
        this.zzb = zzvVar;
        zzvVar2.getClass();
        this.zzc = zzvVar2;
        this.zzd = i;
        this.zze = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzjj.class == obj.getClass()) {
            zzjj zzjjVar = (zzjj) obj;
            if (this.zzd == zzjjVar.zzd && this.zze == zzjjVar.zze && this.zza.equals(zzjjVar.zza) && this.zzb.equals(zzjjVar.zzb) && this.zzc.equals(zzjjVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzd + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        String str = this.zza;
        int hashCode = str.hashCode() + (((i * 31) + this.zze) * 31);
        int hashCode2 = this.zzb.hashCode() + (hashCode * 31);
        return this.zzc.hashCode() + (hashCode2 * 31);
    }
}
