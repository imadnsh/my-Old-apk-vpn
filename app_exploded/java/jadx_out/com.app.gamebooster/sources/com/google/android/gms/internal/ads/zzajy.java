package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzajy extends zzakg implements zzajn {
    public final String zza;
    public final int zzb;
    public final int zzc;
    public final long zzd;
    public final long zze;
    private final zzakg[] zzg;

    public zzajy(String str, int i, int i2, long j, long j2, zzakg[] zzakgVarArr) {
        super("CHAP");
        String str2;
        zzgvz.zza(i <= i2);
        this.zza = str;
        this.zzb = i;
        this.zzc = i2;
        int length = zzakgVarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            zzakg zzakgVar = zzakgVarArr[i3];
            if (zzakgVar instanceof zzakl) {
                zzakl zzaklVar = (zzakl) zzakgVar;
                if (zzaklVar.zzf.equals("TIT2") && !zzaklVar.zzb.isEmpty()) {
                    str2 = (String) zzaklVar.zzb.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new zzx(null, str2);
        }
        this.zzd = j;
        this.zze = j2;
        this.zzg = zzakgVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajy.class == obj.getClass()) {
            zzajy zzajyVar = (zzajy) obj;
            if (this.zzb == zzajyVar.zzb && this.zzc == zzajyVar.zzc && this.zzd == zzajyVar.zzd && this.zze == zzajyVar.zze && Objects.equals(this.zza, zzajyVar.zza) && Arrays.equals(this.zzg, zzajyVar.zzg)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        String str = this.zza;
        long j = this.zze;
        return str.hashCode() + (((((((i * 31) + this.zzc) * 31) + ((int) this.zzd)) * 31) + ((int) j)) * 31);
    }
}
