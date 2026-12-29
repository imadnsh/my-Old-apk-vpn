package com.google.android.gms.internal.ads;

import android.text.TextUtils;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbjx {
    public static final void zza(zzbjw zzbjwVar, zzbju zzbjuVar) {
        if (zzbjuVar.zzb() == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        }
        if (TextUtils.isEmpty(zzbjuVar.zzc())) {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        zzbjwVar.zza(zzbjuVar.zzb(), zzbjuVar.zzc(), zzbjuVar.zza(), zzbjuVar.zzd());
    }
}
