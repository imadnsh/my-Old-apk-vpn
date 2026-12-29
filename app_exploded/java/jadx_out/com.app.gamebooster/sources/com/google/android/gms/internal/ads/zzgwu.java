package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzgwu {
    public static zzgwr zza(zzgwr zzgwrVar) {
        return ((zzgwrVar instanceof zzgwt) || (zzgwrVar instanceof zzgws)) ? zzgwrVar : zzgwrVar instanceof Serializable ? new zzgws(zzgwrVar) : new zzgwt(zzgwrVar);
    }
}
