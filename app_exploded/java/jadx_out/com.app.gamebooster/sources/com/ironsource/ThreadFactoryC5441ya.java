package com.ironsource;

import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p000.AbstractC10379bz0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.ironsource.ya */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ThreadFactoryC5441ya implements ThreadFactory {

    /* renamed from: a */
    private final AtomicInteger f38287a = new AtomicInteger();

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
        return new Thread(runnable, String.format(Locale.ENGLISH, "%s-%d", Arrays.copyOf(new Object[]{"IronSourceThread", Integer.valueOf(this.f38287a.incrementAndGet())}, 2)));
    }
}
