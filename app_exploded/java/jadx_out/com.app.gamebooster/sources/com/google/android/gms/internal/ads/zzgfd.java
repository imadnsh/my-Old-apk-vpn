package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgfd extends zzgfb {
    private static zzgfd zzd;

    private zzgfd(Context context) {
        super(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
    }

    public static final zzgfd zzh(Context context) {
        zzgfd zzgfdVar;
        synchronized (zzgfd.class) {
            try {
                if (zzd == null) {
                    zzd = new zzgfd(context);
                }
                zzgfdVar = zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgfdVar;
    }

    public final zzgey zzi(long j, boolean z) throws IOException {
        synchronized (zzgfd.class) {
            try {
                if (this.zzc.zzc()) {
                    return zza(null, null, j, z);
                }
                return new zzgey();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzj() throws IOException {
        synchronized (zzgfd.class) {
            try {
                if (zzg(false)) {
                    zzc(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
