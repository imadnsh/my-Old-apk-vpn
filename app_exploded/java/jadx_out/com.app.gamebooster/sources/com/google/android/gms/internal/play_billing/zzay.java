package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;
import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzay extends zzbl {
    @Override // com.google.android.gms.internal.play_billing.zzbl
    public final long zza() {
        return SystemClock.elapsedRealtime() * C1848C.MICROS_PER_SECOND;
    }
}
