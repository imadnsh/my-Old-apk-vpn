package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfyw {
    private static int zza = 2;

    public static void zza(Context context) {
        context.registerReceiver(new zzfyv(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
    }

    public static int zzb() {
        if (zzfyq.zzb() != zzfwp.CTV) {
            return 2;
        }
        return zza;
    }
}
