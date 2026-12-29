package expo.modules.kotlin.types.folly;

import android.util.ArrayMap;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.C14221zb0;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m32050d2 = {"Lexpo/modules/kotlin/types/folly/FollyDynamicExtensionConverter;", "", "<init>", "()V", "zb0", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FollyDynamicExtensionConverter {

    /* renamed from: a */
    public static final C14221zb0 f44530a = new C14221zb0();

    /* renamed from: b */
    public static final ArrayMap f44531b = new ArrayMap();

    /* renamed from: c */
    public static int f44532c;

    public static final synchronized Object get(String str) {
        Object obj;
        synchronized (FollyDynamicExtensionConverter.class) {
            obj = f44530a.get(str);
        }
        return obj;
    }

    public static final synchronized String put(Object obj) {
        String put;
        synchronized (FollyDynamicExtensionConverter.class) {
            put = f44530a.put(obj);
        }
        return put;
    }
}
