package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbbh implements Runnable {
    final /* synthetic */ zzbbi zza;

    public zzbbh(zzbbi zzbbiVar) {
        Objects.requireNonNull(zzbbiVar);
        this.zza = zzbbiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConditionVariable conditionVariable;
        boolean z;
        ConditionVariable conditionVariable2;
        zzbbi zzbbiVar = this.zza;
        if (zzbbiVar.zzb != null) {
            return;
        }
        conditionVariable = zzbbi.zzd;
        synchronized (conditionVariable) {
            if (zzbbiVar.zzb != null) {
                return;
            }
            boolean z2 = false;
            try {
                z = ((Boolean) zzbjr.zzdC.zze()).booleanValue();
            } catch (IllegalStateException unused) {
                z = false;
            }
            if (z) {
                try {
                    zzbbi.zza = zzgbu.zzb(this.zza.zzb().zza, "ADSHIELD", null);
                } catch (Throwable unused2) {
                }
            }
            z2 = z;
            this.zza.zzb = Boolean.valueOf(z2);
            conditionVariable2 = zzbbi.zzd;
            conditionVariable2.open();
        }
    }
}
