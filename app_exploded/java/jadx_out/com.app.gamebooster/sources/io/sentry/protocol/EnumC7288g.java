package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.io.IOException;
import java.util.Locale;

/* renamed from: io.sentry.protocol.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum EnumC7288g implements InterfaceC6831M0 {
    PORTRAIT,
    LANDSCAPE;

    @Override // io.sentry.InterfaceC6831M0
    public void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) throws IOException {
        interfaceC7263p1.mo30640n(toString().toLowerCase(Locale.ROOT));
    }
}
