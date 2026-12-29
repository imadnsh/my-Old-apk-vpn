package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.C6362u;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.presenter.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6210d {
    /* renamed from: a */
    public static Intent m28240a(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "url");
        Uri parse = Uri.parse(str);
        AbstractC10379bz0.m10864p(parse, "parse(this)");
        Intent intent = new Intent("android.intent.action.VIEW", parse);
        intent.setPackage("com.android.vending");
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    /* renamed from: a */
    public static boolean m28243a(Context context, Intent intent) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(intent, "intent");
        return intent.resolveActivity(context.getPackageManager()) != null;
    }

    /* renamed from: a */
    public static void m28241a(long j, C6362u c6362u, String str) {
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
        c6003m2.f41936c = Long.valueOf(j);
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        analyticsClient.m27570a(c6003m2, c6362u, str);
        if (j == 2) {
            analyticsClient.m27574c(Sdk.SDKError.Reason.INLINE_INSTALL_ERROR, String.valueOf(str), c6362u);
        }
    }
}
