package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfbp implements zzfdt {
    public final Bundle zza;

    public zzfbp(Bundle bundle) {
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle zza = zzfmy.zza(bundle, C5126m4.i.f35930J);
        zza.putBundle("android_mem_info", this.zza);
        bundle.putBundle(C5126m4.i.f35930J, zza);
    }
}
