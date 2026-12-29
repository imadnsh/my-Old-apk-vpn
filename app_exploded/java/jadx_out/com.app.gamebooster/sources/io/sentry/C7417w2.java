package io.sentry;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.w2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7417w2 implements InterfaceC6831M0 {

    /* renamed from: a */
    public final /* synthetic */ int f49479a;

    /* renamed from: b */
    public final Object f49480b;

    /* renamed from: c */
    public AbstractMap f49481c;

    public /* synthetic */ C7417w2(Object obj, int i) {
        this.f49479a = i;
        this.f49480b = obj;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        switch (this.f49479a) {
            case 0:
                interfaceC7263p1.beginObject();
                interfaceC7263p1.mo30639l("items").mo30647u(iLogger, (List) this.f49480b);
                HashMap hashMap = (HashMap) this.f49481c;
                if (hashMap != null) {
                    for (String str : hashMap.keySet()) {
                        interfaceC7263p1.mo30639l(str).mo30647u(iLogger, ((HashMap) this.f49481c).get(str));
                    }
                }
                interfaceC7263p1.endObject();
                break;
            default:
                interfaceC7263p1.beginObject();
                String str2 = (String) this.f49480b;
                if (str2 != null) {
                    interfaceC7263p1.mo30639l("source").mo30647u(iLogger, str2);
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f49481c;
                if (concurrentHashMap != null) {
                    for (String str3 : concurrentHashMap.keySet()) {
                        AbstractC7162e.m31097a((ConcurrentHashMap) this.f49481c, str3, interfaceC7263p1, str3, iLogger);
                    }
                }
                interfaceC7263p1.endObject();
                break;
        }
    }
}
