package com.vungle.ads.internal.executor;

import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.executor.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ThreadFactoryC5933c implements ThreadFactory {

    /* renamed from: a */
    public final String f41788a;

    /* renamed from: b */
    public final ThreadFactory f41789b;

    /* renamed from: c */
    public final AtomicInteger f41790c;

    public ThreadFactoryC5933c(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f41788a = str;
        this.f41789b = Executors.defaultThreadFactory();
        this.f41790c = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
        Thread newThread = this.f41789b.newThread(runnable);
        newThread.setName(this.f41788a + "-th-" + this.f41790c.incrementAndGet());
        return newThread;
    }
}
