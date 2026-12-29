package expo.modules.securestore;

import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Lexpo/modules/securestore/EncryptException;", "Lexpo/modules/kotlin/exception/CodedException;", "expo-secure-store_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EncryptException extends CodedException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EncryptException(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.security.GeneralSecurityException r7) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            java.lang.String r0 = "keychain"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            if (r4 != 0) goto Le
            java.lang.String r4 = "unknown"
        Le:
            java.lang.String r0 = "' under keychain '"
            java.lang.String r1 = "'. Caused by: "
            java.lang.String r2 = "Could not encrypt the value for key '"
            java.lang.StringBuilder r5 = p000.AbstractC13186t92.m34593k(r2, r5, r0, r6, r1)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.securestore.EncryptException.<init>(java.lang.String, java.lang.String, java.lang.String, java.security.GeneralSecurityException):void");
    }
}
