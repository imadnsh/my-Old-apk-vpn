package com.facebook.common.time;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import p000.InterfaceC7679mV;
import p000.M11;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class RealtimeSinceBootClock implements M11 {

    /* renamed from: a */
    public static final RealtimeSinceBootClock f26665a = new RealtimeSinceBootClock();

    private RealtimeSinceBootClock() {
    }

    @InterfaceC7679mV
    public static RealtimeSinceBootClock get() {
        return f26665a;
    }

    @Override // p000.M11
    public final long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p000.M11
    public final long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
    }
}
