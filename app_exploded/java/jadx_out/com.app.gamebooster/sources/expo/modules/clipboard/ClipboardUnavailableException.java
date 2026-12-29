package expo.modules.clipboard;

import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lexpo/modules/clipboard/ClipboardUnavailableException;", "Lexpo/modules/kotlin/exception/CodedException;", "<init>", "()V", "expo-clipboard_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ClipboardUnavailableException extends CodedException {
    public ClipboardUnavailableException() {
        super("'CLIPBOARD_SERVICE' is unavailable on this device", null);
    }
}
