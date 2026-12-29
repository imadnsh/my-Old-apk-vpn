package com.app.gamebooster.widgets;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10488ch0;
import p000.AbstractC9260Lg0;
import p000.C13420uf0;
import p000.Ts2;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/app/gamebooster/widgets/GamesMediumWidgetReceiver;", "Lch0;", "<init>", "()V", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class GamesMediumWidgetReceiver extends AbstractC10488ch0 {

    /* renamed from: b */
    public final C13420uf0 f26661b = new C13420uf0(0);

    @Override // p000.AbstractC10488ch0
    /* renamed from: b */
    public final AbstractC9260Lg0 mo11123b() {
        return this.f26661b;
    }

    @Override // p000.AbstractC10488ch0, android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(iArr, "appWidgetIds");
        super.onDeleted(context, iArr);
        Ts2.m7152b(context, "optimization_medium", iArr);
    }

    @Override // p000.AbstractC10488ch0, android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(appWidgetManager, "appWidgetManager");
        AbstractC10379bz0.m10865q(iArr, "appWidgetIds");
        super.onUpdate(context, appWidgetManager, iArr);
        Ts2.m7153c(context, "optimization_medium", iArr);
    }
}
