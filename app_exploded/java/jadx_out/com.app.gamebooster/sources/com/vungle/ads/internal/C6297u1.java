package com.vungle.ads.internal;

import android.content.Context;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.u1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6297u1 {
    /* renamed from: b */
    public static ServiceLocator m28405b() {
        ServiceLocator serviceLocator;
        serviceLocator = ServiceLocator.INSTANCE;
        return serviceLocator;
    }

    /* renamed from: a */
    public final synchronized void m28407a() {
        ServiceLocator.INSTANCE = null;
    }

    /* renamed from: a */
    public final ServiceLocator m28406a(Context context) {
        ServiceLocator serviceLocator;
        ServiceLocator serviceLocator2;
        AbstractC10379bz0.m10865q(context, "context");
        serviceLocator = ServiceLocator.INSTANCE;
        if (serviceLocator != null) {
            return serviceLocator;
        }
        synchronized (this) {
            serviceLocator2 = ServiceLocator.INSTANCE;
            if (serviceLocator2 == null) {
                serviceLocator2 = new ServiceLocator(context, 0);
                ServiceLocator.INSTANCE = serviceLocator2;
            }
        }
        return serviceLocator2;
    }
}
