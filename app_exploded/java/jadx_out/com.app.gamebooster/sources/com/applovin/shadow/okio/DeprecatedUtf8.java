package com.applovin.shadow.okio;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC7607lR;

@InterfaceC7607lR
@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007¨\u0006\n"}, m32050d2 = {"Lcom/applovin/shadow/okio/-DeprecatedUtf8;", "", "()V", "size", "", "string", "", "beginIndex", "", "endIndex", "com.applovin.shadow.okio"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.applovin.shadow.okio.-DeprecatedUtf8, reason: invalid class name */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DeprecatedUtf8 {
    public static final DeprecatedUtf8 INSTANCE = new DeprecatedUtf8();

    private DeprecatedUtf8() {
    }

    @InterfaceC7607lR
    public final long size(String string) {
        AbstractC10379bz0.m10865q(string, "string");
        return Utf8.size$default(string, 0, 0, 3, null);
    }

    @InterfaceC7607lR
    public final long size(String string, int beginIndex, int endIndex) {
        AbstractC10379bz0.m10865q(string, "string");
        return Utf8.size(string, beginIndex, endIndex);
    }
}
