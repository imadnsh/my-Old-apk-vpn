package com.onesignal.core.internal.application.impl;

import android.app.Application;
import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C12994s00;
import p000.C8663Ae1;
import p000.InterfaceC12327nw0;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/onesignal/core/internal/application/impl/ActivityLifecycleInitializer;", "Lnw0;", "LWl0;", "<init>", "()V", "com.onesignal.core"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ActivityLifecycleInitializer implements InterfaceC12327nw0 {
    @Override // p000.InterfaceC12327nw0
    public final Object create(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        C8663Ae1.f381a.getClass();
        C8663Ae1.m260d();
        ViewTreeObserverOnGlobalLayoutListenerC5477a.a aVar = ViewTreeObserverOnGlobalLayoutListenerC5477a.f38462m;
        aVar.getClass();
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = ViewTreeObserverOnGlobalLayoutListenerC5477a.f38463n;
        if (viewTreeObserverOnGlobalLayoutListenerC5477a == null) {
            synchronized (aVar) {
                viewTreeObserverOnGlobalLayoutListenerC5477a = ViewTreeObserverOnGlobalLayoutListenerC5477a.f38463n;
                if (viewTreeObserverOnGlobalLayoutListenerC5477a == null) {
                    viewTreeObserverOnGlobalLayoutListenerC5477a = new ViewTreeObserverOnGlobalLayoutListenerC5477a();
                    ViewTreeObserverOnGlobalLayoutListenerC5477a.f38463n = viewTreeObserverOnGlobalLayoutListenerC5477a;
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null && !viewTreeObserverOnGlobalLayoutListenerC5477a.f38474k) {
            viewTreeObserverOnGlobalLayoutListenerC5477a.f38474k = true;
            if (viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e == null) {
                viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e = application;
            }
            application.registerActivityLifecycleCallbacks(viewTreeObserverOnGlobalLayoutListenerC5477a);
            application.registerComponentCallbacks(viewTreeObserverOnGlobalLayoutListenerC5477a.f38475l);
        }
        return viewTreeObserverOnGlobalLayoutListenerC5477a;
    }

    @Override // p000.InterfaceC12327nw0
    public final List dependencies() {
        return C12994s00.f56619a;
    }
}
