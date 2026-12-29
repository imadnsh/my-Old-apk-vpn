package com.iab.omid.library.vungle.utils;

import android.content.Context;
import com.iab.omid.library.vungle.adsession.DeviceCategory;

/* renamed from: com.iab.omid.library.vungle.utils.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3261a {

    /* renamed from: a */
    private static Context f27883a;

    /* renamed from: b */
    private static volatile DeviceCategory f27884b;

    /* renamed from: a */
    public static DeviceCategory m17352a() {
        if (f27884b == null && f27883a != null) {
            m17355b();
        }
        return f27884b == null ? DeviceCategory.OTHER : f27884b;
    }

    /* renamed from: b */
    private static synchronized void m17355b() {
        synchronized (C3261a.class) {
            if (f27883a == null || f27884b != null) {
                return;
            }
            try {
                f27884b = m17353a(f27883a.getResources().getConfiguration().uiMode & 15);
            } catch (RuntimeException unused) {
            }
        }
    }

    /* renamed from: a */
    private static DeviceCategory m17353a(int i) {
        return i != 1 ? i != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    /* renamed from: a */
    public static void m17354a(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            f27883a = applicationContext;
            if (applicationContext == null) {
                f27883a = context;
            }
        }
        f27884b = null;
    }
}
