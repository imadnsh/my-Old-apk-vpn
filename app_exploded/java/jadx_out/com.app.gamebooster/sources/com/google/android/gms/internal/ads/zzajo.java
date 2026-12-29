package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Objects;
import p000.AbstractC8323vk;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzajo implements zzajn {
    private final long zza;
    private final long zzb;
    private final boolean zzc;
    private final zzx zzd;

    public zzajo(long j, long j2, boolean z, zzx zzxVar) {
        boolean z2 = true;
        if (j != C1848C.TIME_UNSET && j2 != C1848C.TIME_UNSET && j > j2) {
            z2 = false;
        }
        zzgvz.zza(z2);
        this.zza = j;
        this.zzb = j2;
        this.zzc = z;
        this.zzd = zzxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajo.class == obj.getClass()) {
            zzajo zzajoVar = (zzajo) obj;
            if (this.zza == zzajoVar.zza && this.zzb == zzajoVar.zzb && this.zzc == zzajoVar.zzc && Objects.equals(this.zzd, zzajoVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.zzb) + ((Long.hashCode(this.zza) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
        zzx zzxVar = this.zzd;
        return (((hashCode * 31) + (this.zzc ? 1 : 0)) * 31) + (zzxVar != null ? zzxVar.hashCode() : 0);
    }

    public final String toString() {
        long j = this.zza;
        Object valueOf = j == C1848C.TIME_UNSET ? "UNSET" : Long.valueOf(j);
        long j2 = this.zzb;
        String obj = valueOf.toString();
        String m4661j = j2 == C1848C.TIME_UNSET ? "" : MA2.m4661j(j2, ", endTimeMs=", new StringBuilder(String.valueOf(j2).length() + 12));
        boolean z = this.zzc;
        zzx zzxVar = this.zzd;
        String concat = zzxVar == null ? "" : ", title=".concat(zzxVar.toString());
        String str = true == z ? ", hidden" : "";
        StringBuilder sb = new StringBuilder(str.length() + m4661j.length() + obj.length() + 21 + concat.length());
        AbstractC8323vk.m35210u(sb, "Chapter: startTimeMs=", obj, m4661j, str);
        sb.append(concat);
        return sb.toString();
    }
}
