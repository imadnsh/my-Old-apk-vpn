package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzib implements zzhv {
    private final Context zza;
    private final zzhv zzb;

    public zzib(Context context) {
        zzid zzidVar = new zzid();
        this.zza = context.getApplicationContext();
        this.zzb = zzidVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    public final /* bridge */ /* synthetic */ zzhw zza() {
        return new zzic(this.zza, this.zzb.zza());
    }
}
