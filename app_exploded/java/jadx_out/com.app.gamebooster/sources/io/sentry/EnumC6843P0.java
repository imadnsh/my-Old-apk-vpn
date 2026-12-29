package io.sentry;

import java.util.Locale;

/* renamed from: io.sentry.P0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum EnumC6843P0 implements InterfaceC6847Q0 {
    NANOSECOND,
    MICROSECOND,
    MILLISECOND,
    SECOND,
    MINUTE,
    HOUR,
    DAY,
    WEEK;

    @Override // io.sentry.InterfaceC6847Q0
    public String apiName() {
        return name().toLowerCase(Locale.ROOT);
    }
}
