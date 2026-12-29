package io.sentry.android.core.internal.util;

import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: io.sentry.android.core.internal.util.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6982f {

    /* renamed from: c */
    public static final C6982f f48076c = new C6982f();

    /* renamed from: a */
    public final C7385a f48077a = new C7385a();

    /* renamed from: b */
    public final ArrayList f48078b = new ArrayList();

    /* renamed from: a */
    public final ArrayList m30840a() {
        ArrayList arrayList = this.f48078b;
        C7385a c7385a = this.f48077a;
        c7385a.m31259c();
        try {
            if (!arrayList.isEmpty()) {
                c7385a.close();
                return arrayList;
            }
            File[] listFiles = new File("/sys/devices/system/cpu").listFiles();
            if (listFiles == null) {
                ArrayList arrayList2 = new ArrayList();
                c7385a.close();
                return arrayList2;
            }
            for (File file : listFiles) {
                if (file.getName().matches("cpu[0-9]+")) {
                    try {
                        String m31278s = AbstractC7386b.m31278s(new File(file, "cpufreq/cpuinfo_max_freq"));
                        if (m31278s != null) {
                            arrayList.add(Integer.valueOf((int) (Long.parseLong(m31278s.trim()) / 1000)));
                        }
                    } catch (IOException | NumberFormatException unused) {
                    }
                }
            }
            c7385a.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
