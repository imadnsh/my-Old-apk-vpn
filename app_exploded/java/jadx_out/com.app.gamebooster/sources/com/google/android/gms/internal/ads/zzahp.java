package com.google.android.gms.internal.ads;

import com.ironsource.C5126m4;
import p000.AbstractC8432xM;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzahp {
    public final zzahs zza;
    public final zzahs zzb;

    public zzahp(zzahs zzahsVar, zzahs zzahsVar2) {
        this.zza = zzahsVar;
        this.zzb = zzahsVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahp.class == obj.getClass()) {
            zzahp zzahpVar = (zzahp) obj;
            if (this.zza.equals(zzahpVar.zza) && this.zzb.equals(zzahpVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode() + (this.zza.hashCode() * 31);
    }

    public final String toString() {
        zzahs zzahsVar = this.zza;
        zzahs zzahsVar2 = this.zzb;
        String zzahsVar3 = zzahsVar.toString();
        String concat = zzahsVar.equals(zzahsVar2) ? "" : ", ".concat(zzahsVar2.toString());
        return AbstractC8432xM.m35722h(new StringBuilder(MA2.m4656e(zzahsVar3.length() + 1, 1, concat)), C5126m4.j.f36037d, zzahsVar3, concat, C5126m4.j.f36039e);
    }
}
