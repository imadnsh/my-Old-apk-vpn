package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.media3.common.C1848C;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzua {
    final /* synthetic */ zzub zza;
    private Exception zzb;
    private long zzc;
    private long zzd;

    public zzua(zzub zzubVar) {
        Objects.requireNonNull(zzubVar);
        this.zza = zzubVar;
        this.zzc = C1848C.TIME_UNSET;
        this.zzd = C1848C.TIME_UNSET;
    }

    public final void zza(Exception exc) throws Exception {
        boolean zzp;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzb == null) {
            this.zzb = exc;
        }
        if (this.zzc == C1848C.TIME_UNSET) {
            zzp = zzth.zzp();
            if (!zzp) {
                this.zzc = 200 + elapsedRealtime;
            }
        }
        long j = this.zzc;
        if (j == C1848C.TIME_UNSET || elapsedRealtime < j) {
            this.zzd = elapsedRealtime + 50;
            return;
        }
        Exception exc2 = this.zzb;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = this.zzb;
        zzc();
        throw exc3;
    }

    public final boolean zzb() {
        boolean zzp;
        if (this.zzb == null) {
            return false;
        }
        zzp = zzth.zzp();
        return zzp || SystemClock.elapsedRealtime() < this.zzd;
    }

    public final void zzc() {
        this.zzb = null;
        this.zzc = C1848C.TIME_UNSET;
        this.zzd = C1848C.TIME_UNSET;
    }
}
