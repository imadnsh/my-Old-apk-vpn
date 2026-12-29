package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0804Lz;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.EI0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.downloader.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5888s extends EI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ String f41676a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5888s(String str) {
        super(1);
        this.f41676a = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = ((C11574jI1) obj).f49919a;
        String str = this.f41676a;
        if (!(obj2 instanceof C11411iI1)) {
            AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_PRE_DOWNLOAD_STATUS, 1L, null, str, 4);
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("TemplateDownloadManager", "Pre-download succeeded: " + str);
        }
        String str2 = this.f41676a;
        Throwable m31478a = C11574jI1.m31478a(obj2);
        if (m31478a != null) {
            AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_PRE_DOWNLOAD_STATUS, 2L, null, str2, 4);
            boolean z2 = AbstractC6364w.f42790a;
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Pre-download failed: ", str2, ", error: ");
            m4597n.append(m31478a.getMessage());
            AbstractC6363v.m28588b("TemplateDownloadManager", m4597n.toString());
        }
        return Ti2.f14964a;
    }
}
