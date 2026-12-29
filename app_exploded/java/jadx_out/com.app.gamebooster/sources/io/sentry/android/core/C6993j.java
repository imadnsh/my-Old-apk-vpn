package io.sentry.android.core;

import android.os.Process;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import androidx.media3.common.C1848C;
import io.sentry.C7318r1;
import io.sentry.InterfaceC7158d0;

/* renamed from: io.sentry.android.core.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6993j implements InterfaceC7158d0 {

    /* renamed from: a */
    public long f48121a;

    /* renamed from: b */
    public long f48122b;

    /* renamed from: c */
    public long f48123c;

    /* renamed from: d */
    public boolean f48124d;

    @Override // io.sentry.InterfaceC7158d0
    /* renamed from: a */
    public final void mo30846a() {
        this.f48124d = true;
        this.f48123c = Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        this.f48121a = SystemClock.elapsedRealtimeNanos();
        this.f48122b = Process.getElapsedCpuTime() * C1848C.MICROS_PER_SECOND;
    }

    @Override // io.sentry.InterfaceC7158d0
    /* renamed from: b */
    public final void mo30847b(C7318r1 c7318r1) {
        if (this.f48124d) {
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long j = elapsedRealtimeNanos - this.f48121a;
            this.f48121a = elapsedRealtimeNanos;
            long elapsedCpuTime = Process.getElapsedCpuTime() * C1848C.MICROS_PER_SECOND;
            long j2 = elapsedCpuTime - this.f48122b;
            this.f48122b = elapsedCpuTime;
            c7318r1.f49197a = ((j2 / j) / this.f48123c) * 100.0d;
            c7318r1.f49198b = true;
        }
    }
}
