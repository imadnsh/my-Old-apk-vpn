package com.google.android.gms.internal.playcore_hsdp;

import java.io.Serializable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzj {
    public static zzg zza(zzg zzgVar) {
        return ((zzgVar instanceof zzi) || (zzgVar instanceof zzh)) ? zzgVar : zzgVar instanceof Serializable ? new zzh(zzgVar) : new zzi(zzgVar);
    }
}
