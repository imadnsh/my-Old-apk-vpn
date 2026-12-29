package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzfwg {
    public static zzfwg zze(zzfwh zzfwhVar, zzfwi zzfwiVar) {
        zzfyx.zza();
        return new zzfwk(zzfwhVar, zzfwiVar, UUID.randomUUID().toString());
    }

    public abstract void zza();

    public abstract void zzb(View view);

    public abstract void zzc();

    public abstract void zzd(View view, zzfwq zzfwqVar, String str);
}
