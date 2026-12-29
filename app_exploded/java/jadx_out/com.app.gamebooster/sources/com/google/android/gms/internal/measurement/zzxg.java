package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import androidx.media3.common.C1848C;
import p000.AbstractC8924Fa2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzxg extends AbstractC8924Fa2 {
    @Override // p000.AbstractC8924Fa2
    public final long read() {
        return SystemClock.elapsedRealtime() * C1848C.MICROS_PER_SECOND;
    }
}
