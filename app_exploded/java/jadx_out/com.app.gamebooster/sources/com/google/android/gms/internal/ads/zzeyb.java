package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzeyb implements zzfdt {
    private final double zza;
    private final boolean zzb;

    public zzeyb(double d, boolean z) {
        this.zza = d;
        this.zzb = z;
    }

    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle zza = zzfmy.zza(bundle, C5126m4.i.f35930J);
        bundle.putBundle(C5126m4.i.f35930J, zza);
        Bundle zza2 = zzfmy.zza(zza, "battery");
        zza.putBundle("battery", zza2);
        zza2.putBoolean("is_charging", this.zzb);
        zza2.putDouble("battery_level", this.zza);
    }
}
