package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.EnumC6867V1;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7295n implements InterfaceC6831M0 {

    /* renamed from: a */
    public final /* synthetic */ int f49086a = 1;

    /* renamed from: b */
    public final String f49087b;

    /* renamed from: c */
    public final Object f49088c;

    /* renamed from: d */
    public AbstractMap f49089d;

    public C7295n(String str, Object obj) {
        this.f49087b = str;
        if (obj == null || !str.equals("string")) {
            this.f49088c = obj;
        } else {
            this.f49088c = obj.toString();
        }
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        switch (this.f49086a) {
            case 0:
                interfaceC7263p1.beginObject();
                interfaceC7263p1.mo30639l("value").mo30645s((Number) this.f49088c);
                String str = this.f49087b;
                if (str != null) {
                    interfaceC7263p1.mo30639l("unit").mo30640n(str);
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f49089d;
                if (concurrentHashMap != null) {
                    for (String str2 : concurrentHashMap.keySet()) {
                        AbstractC7162e.m31097a((ConcurrentHashMap) this.f49089d, str2, interfaceC7263p1, str2, iLogger);
                    }
                }
                interfaceC7263p1.endObject();
                break;
            default:
                interfaceC7263p1.beginObject();
                interfaceC7263p1.mo30639l("type").mo30647u(iLogger, this.f49087b);
                interfaceC7263p1.mo30639l("value").mo30647u(iLogger, this.f49088c);
                HashMap hashMap = (HashMap) this.f49089d;
                if (hashMap != null) {
                    for (String str3 : hashMap.keySet()) {
                        interfaceC7263p1.mo30639l(str3).mo30647u(iLogger, ((HashMap) this.f49089d).get(str3));
                    }
                }
                interfaceC7263p1.endObject();
                break;
        }
    }

    public C7295n(EnumC6867V1 enumC6867V1, Object obj) {
        this(enumC6867V1.apiName(), obj);
    }

    public C7295n(Number number, String str) {
        this.f49088c = number;
        this.f49087b = str;
    }
}
