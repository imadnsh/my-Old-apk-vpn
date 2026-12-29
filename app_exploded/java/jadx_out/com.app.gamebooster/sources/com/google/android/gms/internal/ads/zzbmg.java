package com.google.android.gms.internal.ads;

import com.unity3d.ads.adplayer.DisplayRecoverer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbmg {
    public static final zzblb zza;

    static {
        zzblb.zzb("gads:ad_loader:timeout_ms", 60000L);
        zza = zzblb.zzb("gads:rendering:timeout_ms", 60000L);
        zzblb.zzb("gads:resolve_future:default_timeout_ms", DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS);
    }
}
