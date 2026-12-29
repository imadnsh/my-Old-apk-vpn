package com.app.gamebooster.turbomodule.dnsoptimizer;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DnsOptimizerOperationException extends Exception {

    /* renamed from: a */
    public final String f26643a;

    /* renamed from: b */
    public final String f26644b;

    public DnsOptimizerOperationException(String str, String str2) {
        super(str2);
        this.f26643a = str;
        this.f26644b = str2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f26644b;
    }
}
