package io.sentry.config;

import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7401q;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import p000.AbstractC0804Lz;

/* renamed from: io.sentry.config.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7156e implements InterfaceC7155d {

    /* renamed from: a */
    public final String f48657a;

    /* renamed from: b */
    public final Properties f48658b;

    public C7156e(String str, Properties properties) {
        this.f48657a = str;
        AbstractC7386b.m31279t(properties, "properties are required");
        this.f48658b = properties;
    }

    @Override // io.sentry.config.InterfaceC7155d
    /* renamed from: b */
    public final Map mo31059b() {
        String m4595l = AbstractC0804Lz.m4595l(this.f48657a, "tags.", new StringBuilder());
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f48658b.entrySet()) {
            if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                String str = (String) entry.getKey();
                if (str.startsWith(m4595l)) {
                    hashMap.put(str.substring(m4595l.length()), AbstractC7401q.m31308d((String) entry.getValue()));
                }
            }
        }
        return hashMap;
    }

    @Override // io.sentry.config.InterfaceC7155d
    public final String getProperty(String str) {
        return AbstractC7401q.m31308d(this.f48658b.getProperty(this.f48657a + str));
    }

    public C7156e(Properties properties) {
        this("", properties);
    }
}
