package io.sentry.react;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class RNSentryTurboModulePerfTracker {

    /* renamed from: a */
    public static final AtomicBoolean f49211a = new AtomicBoolean(false);

    /* renamed from: b */
    public static final AtomicBoolean f49212b = new AtomicBoolean(false);

    /* renamed from: a */
    public static boolean m31231a() {
        AtomicBoolean atomicBoolean = f49212b;
        if (atomicBoolean.get()) {
            return !f49211a.get();
        }
        synchronized (RNSentryTurboModulePerfTracker.class) {
            if (atomicBoolean.get()) {
                return !f49211a.get();
            }
            try {
                System.loadLibrary("sentry-tm-perf-logger");
                atomicBoolean.set(true);
                return true;
            } catch (UnsatisfiedLinkError e) {
                f49211a.set(true);
                f49212b.set(true);
                Log.i(NativeRNSentrySpec.NAME, "libsentry-tm-perf-logger.so not loaded; TurboModule perf tracking unavailable: " + e.getMessage());
                return false;
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m31232b(boolean z) {
        synchronized (RNSentryTurboModulePerfTracker.class) {
            if (f49211a.get()) {
                return;
            }
            if (z || f49212b.get()) {
                if (m31231a()) {
                    try {
                        nativeSetEnabled(z);
                    } catch (UnsatisfiedLinkError e) {
                        f49211a.set(true);
                        Log.i(NativeRNSentrySpec.NAME, "TurboModule perf-logger native symbol not found; tracking disabled: " + e.getMessage());
                    }
                }
            }
        }
    }

    private static native void nativeSetEnabled(boolean z);
}
