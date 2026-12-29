package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgfc extends zzgfb {
    private static zzgfc zzd;

    private zzgfc(Context context) {
        super(context, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
    }

    public static final zzgfc zzh(Context context) {
        zzgfc zzgfcVar;
        synchronized (zzgfc.class) {
            try {
                if (zzd == null) {
                    zzd = new zzgfc(context);
                }
                zzgfcVar = zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgfcVar;
    }

    public final zzgey zzi(long j, boolean z) throws IOException {
        zzgey zza;
        synchronized (zzgfc.class) {
            zza = zza(null, null, j, z);
        }
        return zza;
    }

    public final zzgey zzj(String str, String str2, long j, boolean z) throws IOException {
        zzgey zza;
        synchronized (zzgfc.class) {
            zza = zza(str, str2, j, z);
        }
        return zza;
    }

    public final void zzk() throws IOException {
        synchronized (zzgfc.class) {
            zzc(false);
        }
    }

    public final void zzl() throws IOException {
        synchronized (zzgfc.class) {
            zzc(true);
        }
    }
}
