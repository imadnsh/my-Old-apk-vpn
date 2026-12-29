package expo.modules.securestore;

import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Lexpo/modules/securestore/AuthenticationException;", "Lexpo/modules/kotlin/exception/CodedException;", "expo-secure-store_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AuthenticationException extends CodedException {
    public AuthenticationException(String str) {
        super("Could not Authenticate the user: ".concat(str == null ? "unknown" : str), null);
    }
}
