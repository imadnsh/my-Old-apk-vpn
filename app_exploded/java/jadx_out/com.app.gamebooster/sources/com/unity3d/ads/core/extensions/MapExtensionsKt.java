package com.unity3d.ads.core.extensions;

import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC6595fw;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, m32050d2 = {"sizeInKb", "", "", "", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MapExtensionsKt {
    public static final int sizeInKb(Map<String, String> map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        Iterator<T> it = map.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Charset charset = AbstractC6595fw.f45310a;
            byte[] bytes = str.getBytes(charset);
            AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
            int length = bytes.length;
            byte[] bytes2 = str2.getBytes(charset);
            AbstractC10379bz0.m10864p(bytes2, "getBytes(...)");
            i += length + bytes2.length;
        }
        return i / 1024;
    }
}
