package io.sentry.util;

import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.hints.InterfaceC7194i;

/* renamed from: io.sentry.util.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7392h implements InterfaceC7194i {
    /* renamed from: a */
    public static boolean m31293a(C6864U2 c6864u2, String str) {
        return m31294b(str, c6864u2 != null ? c6864u2.getLogger() : null);
    }

    /* renamed from: b */
    public static boolean m31294b(String str, ILogger iLogger) {
        return m31295c(iLogger, str, false) != null;
    }

    /* renamed from: c */
    public static Class m31295c(ILogger iLogger, String str, boolean z) {
        try {
            return Class.forName(str, z, C7392h.class.getClassLoader());
        } catch (ClassNotFoundException unused) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo30505i(EnumC7361t2.INFO, "Class not available: ".concat(str), new Object[0]);
            return null;
        } catch (UnsatisfiedLinkError e) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo30504f(EnumC7361t2.ERROR, "Failed to load (UnsatisfiedLinkError) ".concat(str), e);
            return null;
        } catch (Throwable th) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo30504f(EnumC7361t2.ERROR, "Failed to initialize ".concat(str), th);
            return null;
        }
    }
}
