package expo.modules.kotlin.exception;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"expo/modules/kotlin/exception/Exceptions$ModuleNotFound", "Lexpo/modules/kotlin/exception/CodedException;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Exceptions$ModuleNotFound extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Exceptions$ModuleNotFound(XD0 xd0) {
        super(xd0 + " module not found, make sure that everything is linked correctly", null);
        AbstractC10379bz0.m10865q(xd0, "clazz");
    }
}
