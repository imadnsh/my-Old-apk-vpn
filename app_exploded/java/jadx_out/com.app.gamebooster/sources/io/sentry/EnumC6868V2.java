package io.sentry;

import java.io.IOException;
import java.util.Locale;

/* renamed from: io.sentry.V2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum EnumC6868V2 implements InterfaceC6831M0 {
    SESSION,
    BUFFER;

    @Override // io.sentry.InterfaceC6831M0
    public void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) throws IOException {
        interfaceC7263p1.mo30640n(name().toLowerCase(Locale.ROOT));
    }
}
