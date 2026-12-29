package io.sentry.android.core;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7233l0;
import io.sentry.android.core.internal.profiling.C6970a;
import io.sentry.profiling.EnumC7270c;
import java.io.File;
import java.util.function.Consumer;

/* renamed from: io.sentry.android.core.t0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7023t0 {

    /* renamed from: a */
    public final ILogger f48226a;

    /* renamed from: b */
    public final InterfaceC7233l0 f48227b;

    /* renamed from: c */
    public final ProfilingManager f48228c;

    /* renamed from: d */
    public final CancellationSignal f48229d;

    /* renamed from: e */
    public final Object f48230e;

    /* renamed from: f */
    public volatile ProfilingResult f48231f;

    /* renamed from: g */
    public Consumer f48232g;

    /* renamed from: h */
    public volatile boolean f48233h;

    /* renamed from: i */
    public volatile C6970a f48234i;

    public C7023t0(Context context, ILogger iLogger, InterfaceC7233l0 interfaceC7233l0) {
        ProfilingManager m30871b = AbstractC7019r0.m30871b(context.getSystemService("profiling"));
        this.f48229d = new CancellationSignal();
        this.f48230e = new Object();
        this.f48231f = null;
        this.f48232g = null;
        this.f48233h = false;
        this.f48234i = null;
        this.f48226a = iLogger;
        this.f48227b = interfaceC7233l0;
        this.f48228c = m30871b;
    }

    /* renamed from: a */
    public static String m30878a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 7 ? i != 8 ? "UNKNOWN_ERROR_CODE" : "ERROR_UNKNOWN" : "ERROR_FAILED_INVALID_REQUEST" : "ERROR_FAILED_POST_PROCESSING" : "ERROR_FAILED_PROFILING_IN_PROGRESS" : "ERROR_FAILED_RATE_LIMIT_PROCESS" : "ERROR_FAILED_RATE_LIMIT_SYSTEM";
    }

    /* renamed from: b */
    public final File m30879b(ProfilingResult profilingResult) {
        int errorCode;
        String resultFilePath;
        String errorMessage;
        errorCode = profilingResult.getErrorCode();
        C6970a c6970a = this.f48234i;
        if (errorCode != 0) {
            if (errorCode == 1 || errorCode == 2) {
                this.f48226a.mo30505i(EnumC7361t2.INFO, "Perfetto profiling failed: %s. To disable during development run: adb shell device_config put profiling_testing rate_limiter.disabled true", m30878a(errorCode));
                return null;
            }
            ILogger iLogger = this.f48226a;
            EnumC7361t2 enumC7361t2 = EnumC7361t2.WARNING;
            String m30878a = m30878a(errorCode);
            Integer valueOf = Integer.valueOf(errorCode);
            errorMessage = profilingResult.getErrorMessage();
            iLogger.mo30505i(enumC7361t2, "Perfetto profiling failed with %s (error code %d): %s. See https://developer.android.com/reference/android/os/ProfilingResult", m30878a, valueOf, errorMessage);
            return null;
        }
        resultFilePath = profilingResult.getResultFilePath();
        if (resultFilePath == null) {
            if (c6970a != null) {
                c6970a.m30820a(EnumC7270c.NOT_RECORDED);
            }
            this.f48226a.mo30505i(EnumC7361t2.WARNING, "Perfetto profiling result file path is null.", new Object[0]);
            return null;
        }
        File file = new File(resultFilePath);
        if (file.exists() && file.length() != 0) {
            return file;
        }
        if (c6970a != null) {
            c6970a.m30820a(EnumC7270c.NOT_RECORDED);
        }
        this.f48226a.mo30505i(EnumC7361t2.WARNING, "Perfetto trace file does not exist or is empty.", new Object[0]);
        return null;
    }
}
