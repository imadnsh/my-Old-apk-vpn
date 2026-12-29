package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.Objects;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzakn {
    public final long zza;
    public final long zzb;
    public final int zzc;

    public zzakn(long j, long j2, int i) {
        zzgvz.zza(j < j2);
        this.zza = j;
        this.zzb = j2;
        this.zzc = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzakn.class == obj.getClass()) {
            zzakn zzaknVar = (zzakn) obj;
            if (this.zza == zzaknVar.zza && this.zzb == zzaknVar.zzb && this.zzc == zzaknVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Long.valueOf(this.zzb), Integer.valueOf(this.zzc));
    }

    public final String toString() {
        long j = this.zza;
        long j2 = this.zzb;
        int i = this.zzc;
        String str = zzfq.zza;
        Locale locale = Locale.US;
        StringBuilder m4815v = AbstractC9327Mm1.m4815v(j, "Segment: startTimeMs=", ", endTimeMs=");
        m4815v.append(j2);
        m4815v.append(", speedDivisor=");
        m4815v.append(i);
        return m4815v.toString();
    }
}
