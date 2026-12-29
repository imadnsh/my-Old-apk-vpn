package io.sentry.config;

import io.sentry.util.AbstractC7401q;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.config.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7154c implements InterfaceC7155d {
    /* renamed from: e */
    public static String m31060e(String str) {
        return "SENTRY_" + str.replace(".", "_").replace("-", "_").toUpperCase(Locale.ROOT);
    }

    @Override // io.sentry.config.InterfaceC7155d
    /* renamed from: b */
    public final Map mo31059b() {
        String m31308d;
        String str = m31060e("tags") + "_";
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : System.getenv().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith(str) && (m31308d = AbstractC7401q.m31308d(entry.getValue())) != null) {
                concurrentHashMap.put(key.substring(str.length()).toLowerCase(Locale.ROOT), m31308d);
            }
        }
        return concurrentHashMap;
    }

    @Override // io.sentry.config.InterfaceC7155d
    public final String getProperty(String str) {
        return AbstractC7401q.m31308d(System.getenv(m31060e(str)));
    }
}
