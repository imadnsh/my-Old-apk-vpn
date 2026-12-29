package p000;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;
import expo.modules.kotlin.types.folly.InvalidDynamicExtensionFormatException;

/* renamed from: zb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14221zb0 {
    public final synchronized Object get(String str) {
        String substring;
        AbstractC10379bz0.m10865q(str, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        if (!E12.m1735v0(str, "__expo_dynamic_extension__#", false)) {
            throw new InvalidDynamicExtensionFormatException();
        }
        substring = str.substring(27);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return FollyDynamicExtensionConverter.f44531b.remove(Integer.valueOf(Integer.parseInt(substring)));
    }

    public final synchronized String put(Object obj) {
        int i;
        AbstractC10379bz0.m10865q(obj, "any");
        i = FollyDynamicExtensionConverter.f44532c;
        FollyDynamicExtensionConverter.f44532c = i + 1;
        FollyDynamicExtensionConverter.f44531b.put(Integer.valueOf(i), obj);
        return "__expo_dynamic_extension__#" + i;
    }
}
