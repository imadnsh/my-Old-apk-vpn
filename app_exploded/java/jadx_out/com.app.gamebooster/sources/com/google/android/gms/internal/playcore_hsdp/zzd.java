package com.google.android.gms.internal.playcore_hsdp;

import android.os.Process;
import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzd {
    private final String zza = GD0.m2525g(Process.myUid(), "UID: [", Process.myPid(), "]  PID: [", "] ").concat("PhoneskyVerificationUtils");

    public zzd(String str) {
    }

    public final int zza(String str, Object... objArr) {
        if (!Log.isLoggable("PlayCore", 5)) {
            return 0;
        }
        return AbstractC6925S.m30769z("PlayCore", this.zza + " : " + str);
    }
}
