package com.unity3d.ads.core.extensions;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import okio.ByteString;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC6595fw;
import p000.AbstractC8207tz;
import p000.C10428cG1;
import p000.E12;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"", "getSHA256Hash", "(Ljava/lang/String;)Ljava/lang/String;", "guessMimeType", C5266r2.f37146d, "", "compareVersion", "(Ljava/lang/String;Ljava/lang/String;)I", "LcG1;", "VERSION_REGEX", "LcG1;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class StringExtensionsKt {
    private static final C10428cG1 VERSION_REGEX = new C10428cG1("[0-9.]+");

    public static final int compareVersion(String str, String str2) {
        Integer m1736w0;
        Integer m1736w02;
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str2, C5266r2.f37146d);
        if (str.length() == 0 || str2.length() == 0) {
            return -1;
        }
        String m35606R0 = AbstractC13814x12.m35606R0(AbstractC13814x12.m35606R0(str, "v"), "V");
        String m35606R02 = AbstractC13814x12.m35606R0(AbstractC13814x12.m35606R0(str2, "v"), "V");
        C10428cG1 c10428cG1 = VERSION_REGEX;
        if (!c10428cG1.m11017c(m35606R0) || !c10428cG1.m11017c(m35606R02) || AbstractC13814x12.m35631y0(m35606R0, "..", false) || AbstractC13814x12.m35631y0(m35606R02, "..", false)) {
            return -1;
        }
        List m35612X0 = AbstractC13814x12.m35612X0(m35606R0, new String[]{"."}, 6);
        List m35612X02 = AbstractC13814x12.m35612X0(m35606R02, new String[]{"."}, 6);
        int max = Math.max(m35612X0.size(), m35612X02.size());
        for (int i = 0; i < max; i++) {
            String str3 = (String) AbstractC8207tz.m34798T0(i, m35612X0);
            int intValue = (str3 == null || (m1736w02 = E12.m1736w0(str3)) == null) ? 0 : m1736w02.intValue();
            String str4 = (String) AbstractC8207tz.m34798T0(i, m35612X02);
            int intValue2 = (str4 == null || (m1736w0 = E12.m1736w0(str4)) == null) ? 0 : m1736w0.intValue();
            if (intValue != intValue2) {
                return AbstractC10379bz0.m10869u(intValue, intValue2);
            }
        }
        return 0;
    }

    public static final String getSHA256Hash(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        byte[] bytes = str.getBytes(AbstractC6595fw.f45310a);
        AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
        String hex = ByteString.m33072of(Arrays.copyOf(bytes, bytes.length)).sha256().hex();
        AbstractC10379bz0.m10864p(hex, "hex(...)");
        return hex;
    }

    public static final String guessMimeType(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        return URLConnection.guessContentTypeFromName(str);
    }
}
