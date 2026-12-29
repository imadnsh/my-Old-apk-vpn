package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.cache.C7136g;
import io.sentry.cache.tape.AbstractC7142f;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.EnumC7278H;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7399o;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import p000.O02;

/* renamed from: io.sentry.Q1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC6848Q1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f47519a;

    /* renamed from: b */
    public final /* synthetic */ SentryAndroidOptions f47520b;

    public /* synthetic */ RunnableC6848Q1(SentryAndroidOptions sentryAndroidOptions, int i) {
        this.f47519a = i;
        this.f47520b = sentryAndroidOptions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47519a) {
            case 0:
                this.f47520b.loadLazyFields();
                return;
            case 1:
                SentryAndroidOptions sentryAndroidOptions = this.f47520b;
                String cacheDirPathWithoutDsn = sentryAndroidOptions.getCacheDirPathWithoutDsn();
                if (cacheDirPathWithoutDsn != null) {
                    File file = new File(cacheDirPathWithoutDsn);
                    File file2 = new File(file, "app_start_profiling_config");
                    try {
                        AbstractC7386b.m31266g(file2);
                        if (sentryAndroidOptions.isEnableAppStartProfiling() || sentryAndroidOptions.isStartProfilerOnAppStart()) {
                            if (!sentryAndroidOptions.isStartProfilerOnAppStart() && !sentryAndroidOptions.isTracingEnabled()) {
                                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                                return;
                            }
                            if (!AbstractC7386b.m31264e(file)) {
                                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to create cache dir %s", cacheDirPathWithoutDsn);
                                return;
                            }
                            if (file2.createNewFile()) {
                                C6859T1 c6859t1 = new C6859T1(sentryAndroidOptions, sentryAndroidOptions.isEnableAppStartProfiling() ? sentryAndroidOptions.getInternalTracesSampler().m31207a(new C7213c(new C7265p3("app.launch", EnumC7278H.CUSTOM, "profile", null), Double.valueOf(AbstractC7399o.m31303a().m31300c()))) : new O02(Boolean.FALSE, null));
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                try {
                                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, AbstractC6855S1.f47536e));
                                    try {
                                        sentryAndroidOptions.getSerializer().mo30580c(c6859t1, bufferedWriter);
                                        bufferedWriter.close();
                                        fileOutputStream.close();
                                        return;
                                    } finally {
                                    }
                                } finally {
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Unable to create app start profiling config file. ", th);
                        return;
                    }
                }
                return;
            case 2:
                SentryAndroidOptions sentryAndroidOptions2 = this.f47520b;
                for (InterfaceC6886a0 interfaceC6886a0 : sentryAndroidOptions2.getOptionsObservers()) {
                    interfaceC6886a0.mo30680g(sentryAndroidOptions2.getRelease());
                    interfaceC6886a0.mo30678e(sentryAndroidOptions2.getProguardUuid());
                    interfaceC6886a0.mo30679f(sentryAndroidOptions2.getSdkVersion());
                    interfaceC6886a0.mo30675b(sentryAndroidOptions2.getDist());
                    interfaceC6886a0.mo30677d(sentryAndroidOptions2.getEnvironment());
                    interfaceC6886a0.mo30674a(sentryAndroidOptions2.getTags());
                    interfaceC6886a0.mo30676c(sentryAndroidOptions2.getSessionReplay().f47601g);
                }
                C7136g findPersistingScopeObserver = sentryAndroidOptions2.findPersistingScopeObserver();
                if (findPersistingScopeObserver != null) {
                    try {
                        AbstractC7142f abstractC7142f = (AbstractC7142f) findPersistingScopeObserver.f48616b.m31291a();
                        abstractC7142f.clear();
                        abstractC7142f.mo30985k0();
                    } catch (IOException e) {
                        findPersistingScopeObserver.f48615a.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to clear breadcrumbs from file queue", e);
                    }
                    findPersistingScopeObserver.m30979n("user.json");
                    findPersistingScopeObserver.m30979n("level.json");
                    findPersistingScopeObserver.m30979n("request.json");
                    findPersistingScopeObserver.m30979n("fingerprint.json");
                    findPersistingScopeObserver.m30979n("contexts.json");
                    findPersistingScopeObserver.m30979n("extras.json");
                    findPersistingScopeObserver.m30979n("tags.json");
                    findPersistingScopeObserver.m30979n("trace.json");
                    findPersistingScopeObserver.m30979n("transaction.json");
                    return;
                }
                return;
            default:
                AbstractC6855S1.m30601d().mo30551a(this.f47520b.getFlushTimeoutMillis());
                return;
        }
    }
}
