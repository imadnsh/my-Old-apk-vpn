package p000;

import android.os.Build;
import android.util.Log;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: wj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13758wj0 {

    /* renamed from: e */
    public static final boolean f59900e;

    /* renamed from: f */
    public static final boolean f59901f;

    /* renamed from: g */
    public static final File f59902g;

    /* renamed from: h */
    public static volatile C13758wj0 f59903h;

    /* renamed from: b */
    public int f59905b;

    /* renamed from: c */
    public boolean f59906c = true;

    /* renamed from: d */
    public final AtomicBoolean f59907d = new AtomicBoolean(false);

    /* renamed from: a */
    public final int f59904a = BrandSafetyUtils.f38774h;

    static {
        int i = Build.VERSION.SDK_INT;
        f59900e = i < 29;
        f59901f = i >= 28;
        f59902g = new File("/proc/self/fd");
    }

    /* renamed from: a */
    public static C13758wj0 m35497a() {
        if (f59903h == null) {
            synchronized (C13758wj0.class) {
                try {
                    if (f59903h == null) {
                        f59903h = new C13758wj0();
                    }
                } finally {
                }
            }
        }
        return f59903h;
    }

    /* renamed from: b */
    public final int m35498b() {
        if (Build.VERSION.SDK_INT == 28) {
            Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
            while (it.hasNext()) {
                if (Build.MODEL.startsWith((String) it.next())) {
                    return 500;
                }
            }
        }
        return this.f59904a;
    }

    /* renamed from: c */
    public final boolean m35499c(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        if (z) {
            if (f59901f) {
                if (!f59900e || this.f59907d.get()) {
                    if (z2) {
                        if (Log.isLoggable("HardwareConfig", 2)) {
                            Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
                            return false;
                        }
                    } else if (i >= 0 && i2 >= 0) {
                        synchronized (this) {
                            try {
                                int i3 = this.f59905b + 1;
                                this.f59905b = i3;
                                if (i3 >= 50) {
                                    this.f59905b = 0;
                                    int length = f59902g.list().length;
                                    long m35498b = m35498b();
                                    boolean z4 = ((long) length) < m35498b;
                                    this.f59906c = z4;
                                    if (!z4 && Log.isLoggable("Downsampler", 5)) {
                                        AbstractC6925S.m30769z("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + m35498b);
                                    }
                                }
                                z3 = this.f59906c;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z3) {
                            return true;
                        }
                        if (Log.isLoggable("HardwareConfig", 2)) {
                            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                            return false;
                        }
                    } else if (Log.isLoggable("HardwareConfig", 2)) {
                        Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
                    }
                } else if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed by app state");
                    return false;
                }
            } else if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
                return false;
            }
        } else if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by caller");
            return false;
        }
        return false;
    }
}
