package io.sentry;

import java.util.HashMap;
import java.util.List;

/* renamed from: io.sentry.B2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6789B2 implements InterfaceC6831M0 {

    /* renamed from: a */
    public final List f47350a;

    /* renamed from: b */
    public HashMap f47351b;

    public C6789B2(List list) {
        this.f47350a = list;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("items").mo30647u(iLogger, this.f47350a);
        HashMap hashMap = this.f47351b;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f47351b.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
