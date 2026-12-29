package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.HashMap;

/* renamed from: io.sentry.protocol.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7304t implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49142a;

    /* renamed from: b */
    public Integer f49143b;

    /* renamed from: c */
    public Integer f49144c;

    /* renamed from: d */
    public Integer f49145d;

    /* renamed from: e */
    public HashMap f49146e;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49142a != null) {
            interfaceC7263p1.mo30639l("sdk_name").mo30640n(this.f49142a);
        }
        if (this.f49143b != null) {
            interfaceC7263p1.mo30639l("version_major").mo30645s(this.f49143b);
        }
        if (this.f49144c != null) {
            interfaceC7263p1.mo30639l("version_minor").mo30645s(this.f49144c);
        }
        if (this.f49145d != null) {
            interfaceC7263p1.mo30639l("version_patchlevel").mo30645s(this.f49145d);
        }
        HashMap hashMap = this.f49146e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49146e.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
