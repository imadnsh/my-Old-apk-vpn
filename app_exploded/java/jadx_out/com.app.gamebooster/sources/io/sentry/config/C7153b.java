package io.sentry.config;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.config.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7153b implements InterfaceC7155d {

    /* renamed from: a */
    public final ArrayList f48656a;

    public C7153b(ArrayList arrayList) {
        this.f48656a = arrayList;
    }

    @Override // io.sentry.config.InterfaceC7155d
    /* renamed from: b */
    public final Map mo31059b() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator it = this.f48656a.iterator();
        while (it.hasNext()) {
            concurrentHashMap.putAll(((InterfaceC7155d) it.next()).mo31059b());
        }
        return concurrentHashMap;
    }

    @Override // io.sentry.config.InterfaceC7155d
    public final String getProperty(String str) {
        Iterator it = this.f48656a.iterator();
        while (it.hasNext()) {
            String property = ((InterfaceC7155d) it.next()).getProperty(str);
            if (property != null) {
                return property;
            }
        }
        return null;
    }
}
