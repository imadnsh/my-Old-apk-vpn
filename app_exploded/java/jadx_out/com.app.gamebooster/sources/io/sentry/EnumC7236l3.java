package io.sentry;

import com.ironsource.InterfaceC5284s1;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.IOException;
import java.util.Locale;

/* renamed from: io.sentry.l3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public enum EnumC7236l3 implements InterfaceC6831M0 {
    OK(0, 399),
    CANCELLED(499),
    INTERNAL_ERROR(500),
    UNKNOWN(500),
    UNKNOWN_ERROR(500),
    INVALID_ARGUMENT(400),
    DEADLINE_EXCEEDED(504),
    NOT_FOUND(InterfaceC5284s1.a.b.f37199d),
    ALREADY_EXISTS(InterfaceC5284s1.a.b.f37204i),
    PERMISSION_DENIED(InterfaceC5284s1.a.b.f37198c),
    RESOURCE_EXHAUSTED(CommonGatewayClient.CODE_TOO_MANY_REQUESTS),
    FAILED_PRECONDITION(400),
    ABORTED(InterfaceC5284s1.a.b.f37204i),
    OUT_OF_RANGE(400),
    UNIMPLEMENTED(501),
    UNAVAILABLE(503),
    DATA_LOSS(500),
    UNAUTHENTICATED(InterfaceC5284s1.a.b.f37197b);

    private final int maxHttpStatusCode;
    private final int minHttpStatusCode;

    EnumC7236l3(int i) {
        this.minHttpStatusCode = i;
        this.maxHttpStatusCode = i;
    }

    public static EnumC7236l3 fromApiNameSafely(String str) {
        if (str == null) {
            return null;
        }
        try {
            return valueOf(str.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static EnumC7236l3 fromHttpStatusCode(int i) {
        for (EnumC7236l3 enumC7236l3 : values()) {
            if (enumC7236l3.matches(i)) {
                return enumC7236l3;
            }
        }
        return null;
    }

    private boolean matches(int i) {
        return i >= this.minHttpStatusCode && i <= this.maxHttpStatusCode;
    }

    public String apiName() {
        return name().toLowerCase(Locale.ROOT);
    }

    @Override // io.sentry.InterfaceC6831M0
    public void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) throws IOException {
        interfaceC7263p1.mo30640n(apiName());
    }

    public static EnumC7236l3 fromHttpStatusCode(Integer num, EnumC7236l3 enumC7236l3) {
        EnumC7236l3 fromHttpStatusCode = num != null ? fromHttpStatusCode(num.intValue()) : enumC7236l3;
        return fromHttpStatusCode != null ? fromHttpStatusCode : enumC7236l3;
    }

    EnumC7236l3(int i, int i2) {
        this.minHttpStatusCode = i;
        this.maxHttpStatusCode = i2;
    }
}
