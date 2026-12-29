package io.sentry.android.core.anr;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.sentry.android.core.anr.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC6940e {

    /* renamed from: a */
    public static final AtomicBoolean f47900a = new AtomicBoolean(true);

    /* renamed from: b */
    public static final Object f47901b = new Object();

    /* renamed from: a */
    public static boolean m30801a(File file) {
        File file2 = new File(file, "anr_profile_old");
        if (file2.exists()) {
            return file2.delete();
        }
        return true;
    }

    /* renamed from: b */
    public static void m30802b(File file) {
        AtomicBoolean atomicBoolean = f47900a;
        if (atomicBoolean.get()) {
            synchronized (f47901b) {
                try {
                    if (atomicBoolean.get()) {
                        File file2 = new File(file, "anr_profile");
                        File file3 = new File(file, "anr_profile_old");
                        try {
                            file3.delete();
                        } catch (Throwable unused) {
                        }
                        try {
                            file2.renameTo(file3);
                        } catch (Throwable unused2) {
                        }
                        f47900a.set(false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
