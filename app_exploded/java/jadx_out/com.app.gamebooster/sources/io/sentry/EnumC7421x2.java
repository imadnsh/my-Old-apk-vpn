package io.sentry;

import java.io.IOException;
import java.util.Locale;

/* renamed from: io.sentry.x2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum EnumC7421x2 implements InterfaceC6831M0 {
    TRACE(1),
    DEBUG(5),
    INFO(9),
    WARN(13),
    ERROR(17),
    FATAL(21);

    private final int severityNumber;

    EnumC7421x2(int i) {
        this.severityNumber = i;
    }

    public int getSeverityNumber() {
        return this.severityNumber;
    }

    @Override // io.sentry.InterfaceC6831M0
    public void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) throws IOException {
        interfaceC7263p1.mo30640n(name().toLowerCase(Locale.ROOT));
    }
}
