package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.extensions.StringExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0086\u0002¨\u0006\u0007"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/GetAssetFileName;", "", "<init>", "()V", "invoke", "", "url", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GetAssetFileName {
    public final String invoke(String url) {
        AbstractC10379bz0.m10865q(url, "url");
        String m35620f1 = AbstractC13814x12.m35620f1(url, '?');
        String m35618d1 = AbstractC13814x12.m35618d1(FilenameUtils.EXTENSION_SEPARATOR, AbstractC13814x12.m35618d1(IOUtils.DIR_SEPARATOR_UNIX, m35620f1, m35620f1), "");
        if (AbstractC13814x12.m35599K0(m35618d1)) {
            return StringExtensionsKt.getSHA256Hash(url);
        }
        return StringExtensionsKt.getSHA256Hash(url) + FilenameUtils.EXTENSION_SEPARATOR + m35618d1;
    }
}
