package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfxd {
    public static void zza(Context context, String str, zzfwz zzfwzVar) {
        try {
            if (context == null) {
                zzfwc.zza.getClass();
                return;
            }
            if (str != null && !str.trim().isEmpty()) {
                if (!zzfxb.zza(context).zzc(str)) {
                    zzfwc.zza.getClass();
                    return;
                }
                zzfxa zza = zzfxc.zza(str, context);
                if (zza != null) {
                    zza.zzc(zzfwzVar);
                    return;
                } else {
                    zzfwc.zza.getClass();
                    return;
                }
            }
            zzfwc.zza.getClass();
        } catch (Exception e) {
            zzfyu.zza("Error during attestation with mechanism: ".concat(String.valueOf(str)), e);
        }
    }
}
