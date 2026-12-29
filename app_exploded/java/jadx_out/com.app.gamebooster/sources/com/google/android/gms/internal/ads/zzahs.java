package com.google.android.gms.internal.ads;

import com.ironsource.C5126m4;
import p000.AbstractC0804Lz;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzahs {
    public static final zzahs zza = new zzahs(0, 0);
    public final long zzb;
    public final long zzc;

    public zzahs(long j, long j2) {
        this.zzb = j;
        this.zzc = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahs.class == obj.getClass()) {
            zzahs zzahsVar = (zzahs) obj;
            if (this.zzb == zzahsVar.zzb && this.zzc == zzahsVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.zzb) * 31) + ((int) this.zzc);
    }

    public final String toString() {
        long j = this.zzb;
        int length = String.valueOf(j).length();
        long j2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(j2).length() + 1);
        AbstractC0804Lz.m4607x(sb, "[timeUs=", j, ", position=");
        return GD0.m2527i(j2, C5126m4.j.f36039e, sb);
    }
}
