package com.vungle.ads.internal.ilrd;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import p000.C8754Bx0;
import p000.EI0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.ilrd.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5957a extends EI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f41834a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5957a(ArrayList arrayList) {
        super(1);
        this.f41834a = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        Integer num = (Integer) obj;
        if (num == null) {
            str = "upload_failed";
        } else if (new C8754Bx0(200, 299, 1).m941h(num.intValue())) {
            str = "success";
        } else {
            str = "upload_failed:http_" + num;
        }
        AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.ILRD_DELIVERY_RESULT, this.f41834a.size(), null, str, 4);
        return Ti2.f14964a;
    }
}
