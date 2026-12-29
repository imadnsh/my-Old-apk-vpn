package io.sentry;

import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.util.concurrent.ThreadFactory;
import p000.AbstractC10379bz0;
import p000.C13915xh0;

/* renamed from: io.sentry.N */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ThreadFactoryC6834N implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ int f47491a;

    /* renamed from: b */
    public int f47492b;

    public /* synthetic */ ThreadFactoryC6834N(int i) {
        this.f47491a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f47491a) {
            case 0:
                StringBuilder sb = new StringBuilder("SentryHostnameCache-");
                int i = this.f47492b;
                this.f47492b = i + 1;
                sb.append(i);
                Thread thread = new Thread(runnable, sb.toString());
                thread.setDaemon(true);
                return thread;
            case 1:
                StringBuilder sb2 = new StringBuilder("SentryExecutorServiceThreadFactory-");
                int i2 = this.f47492b;
                this.f47492b = i2 + 1;
                sb2.append(i2);
                C13915xh0 c13915xh0 = new C13915xh0(runnable, sb2.toString());
                c13915xh0.setDaemon(true);
                return c13915xh0;
            case 2:
                AbstractC10379bz0.m10865q(runnable, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                StringBuilder sb3 = new StringBuilder("SentryReplayIntegration-");
                int i3 = this.f47492b;
                this.f47492b = i3 + 1;
                sb3.append(i3);
                Thread thread2 = new Thread(runnable, sb3.toString());
                thread2.setDaemon(true);
                return thread2;
            case 3:
                AbstractC10379bz0.m10865q(runnable, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                StringBuilder sb4 = new StringBuilder("SentryReplayPersister-");
                int i4 = this.f47492b;
                this.f47492b = i4 + 1;
                sb4.append(i4);
                Thread thread3 = new Thread(runnable, sb4.toString());
                thread3.setDaemon(true);
                return thread3;
            default:
                StringBuilder sb5 = new StringBuilder("SentryAsyncConnection-");
                int i5 = this.f47492b;
                this.f47492b = i5 + 1;
                sb5.append(i5);
                Thread thread4 = new Thread(runnable, sb5.toString());
                thread4.setDaemon(true);
                return thread4;
        }
    }
}
