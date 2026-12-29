package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.HashMap;
import java.util.List;

/* renamed from: io.sentry.protocol.J */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7280J implements InterfaceC6831M0 {

    /* renamed from: a */
    public final String f48976a;

    /* renamed from: b */
    public final List f48977b;

    /* renamed from: c */
    public HashMap f48978c;

    public C7280J(String str, List list) {
        this.f48976a = str;
        this.f48977b = list;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        String str = this.f48976a;
        if (str != null) {
            interfaceC7263p1.mo30639l("rendering_system").mo30640n(str);
        }
        List list = this.f48977b;
        if (list != null) {
            interfaceC7263p1.mo30639l("windows").mo30647u(iLogger, list);
        }
        HashMap hashMap = this.f48978c;
        if (hashMap != null) {
            for (String str2 : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str2).mo30647u(iLogger, this.f48978c.get(str2));
            }
        }
        interfaceC7263p1.endObject();
    }
}
