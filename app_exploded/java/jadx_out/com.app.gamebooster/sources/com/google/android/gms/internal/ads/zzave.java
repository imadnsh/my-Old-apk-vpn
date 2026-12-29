package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzave implements zzauv {
    final /* synthetic */ Context zza;
    private File zzb = null;

    public zzave(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzauv
    public final File zza() {
        if (this.zzb == null) {
            this.zzb = new File(this.zza.getCacheDir(), "volley");
        }
        return this.zzb;
    }
}
