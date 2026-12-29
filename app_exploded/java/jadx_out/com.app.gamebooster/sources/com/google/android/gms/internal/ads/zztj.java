package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final /* synthetic */ class zztj implements zzgwr {
    static final /* synthetic */ zztj zza = new zztj();

    private /* synthetic */ zztj() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwr
    public final /* synthetic */ Object zza() {
        int i = zztn.zza;
        boolean z = false;
        if (Build.VERSION.SDK_INT > 37 && Objects.equals(zzfq.zzW("persist.audio.compressed_offload_implicit_aac"), "false")) {
            z = true;
        }
        return new Boolean(z);
    }
}
