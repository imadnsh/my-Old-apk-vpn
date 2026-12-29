package io.sentry.android.core;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import io.sentry.C6840O1;
import io.sentry.C6864U2;
import io.sentry.C7360t1;
import io.sentry.C7383u1;
import io.sentry.EnumC6853S;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6861U;
import io.sentry.InterfaceC7182h0;
import io.sentry.transport.C7377p;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.util.ArrayList;
import java.util.Iterator;
import p000.C0983Ok;

/* renamed from: io.sentry.android.core.w0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7029w0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48263a;

    /* renamed from: b */
    public final /* synthetic */ Object f48264b;

    /* renamed from: c */
    public final /* synthetic */ Object f48265c;

    /* renamed from: d */
    public final /* synthetic */ Object f48266d;

    public /* synthetic */ RunnableC7029w0(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, InterfaceC7182h0 interfaceC7182h0, SentryAndroidOptions sentryAndroidOptions) {
        this.f48263a = 4;
        this.f48264b = systemEventsBreadcrumbsIntegration;
        this.f48266d = interfaceC7182h0;
        this.f48265c = sentryAndroidOptions;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48263a) {
            case 0:
                SendCachedEnvelopeIntegration sendCachedEnvelopeIntegration = (SendCachedEnvelopeIntegration) this.f48264b;
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f48265c;
                InterfaceC7182h0 interfaceC7182h0 = (InterfaceC7182h0) this.f48266d;
                try {
                    if (sendCachedEnvelopeIntegration.f47806i.get()) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new Object[0]);
                        return;
                    }
                    if (!sendCachedEnvelopeIntegration.f47805h.getAndSet(true)) {
                        InterfaceC6861U connectionStatusProvider = sentryAndroidOptions.getConnectionStatusProvider();
                        sendCachedEnvelopeIntegration.f47801d = connectionStatusProvider;
                        connectionStatusProvider.mo30616X(sendCachedEnvelopeIntegration);
                        sendCachedEnvelopeIntegration.f47804g = sendCachedEnvelopeIntegration.f47798a.m30592a(interfaceC7182h0, sentryAndroidOptions);
                    }
                    InterfaceC6861U interfaceC6861U = sendCachedEnvelopeIntegration.f47801d;
                    if (interfaceC6861U != null && interfaceC6861U.mo30618z() == EnumC6853S.DISCONNECTED) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "SendCachedEnvelopeIntegration, no connection.", new Object[0]);
                        return;
                    }
                    C7377p mo30556f = interfaceC7182h0.mo30556f();
                    if (mo30556f != null && mo30556f.m31256e(EnumC7261p.All)) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new Object[0]);
                        return;
                    }
                    C6840O1 c6840o1 = sendCachedEnvelopeIntegration.f47804g;
                    if (c6840o1 == null) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "SendCachedEnvelopeIntegration factory is null.", new Object[0]);
                        return;
                    } else {
                        c6840o1.m30590a();
                        return;
                    }
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed trying to send cached events.", th);
                    return;
                }
            case 1:
                C0983Ok c0983Ok = (C0983Ok) this.f48264b;
                Runnable runnable = (Runnable) this.f48265c;
                String str = (String) this.f48266d;
                c0983Ok.getClass();
                try {
                    runnable.run();
                    return;
                } catch (Throwable unused) {
                    if (str != null) {
                        ((SentryAndroidOptions) c0983Ok.f11081b).getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to execute ".concat(str), new Object[0]);
                        return;
                    }
                    return;
                }
            case 2:
                C6958i c6958i = (C6958i) this.f48264b;
                C6864U2 c6864u2 = (C6864U2) this.f48265c;
                InterfaceC7182h0 interfaceC7182h02 = (InterfaceC7182h0) this.f48266d;
                ArrayList arrayList = c6958i.f47963m;
                if (c6958i.f47966p.get()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                C7385a c7385a = c6958i.f47973w;
                c7385a.m31259c();
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C7360t1 c7360t1 = (C7360t1) it.next();
                        C7383u1 c7383u1 = new C7383u1(c7360t1.f49343a, c7360t1.f49344b, c7360t1.f49346d, c7360t1.f49345c, Double.valueOf(c7360t1.f49347e), c7360t1.f49348f, c6864u2);
                        c7383u1.f49401k = c7360t1.f49349g;
                        arrayList2.add(c7383u1);
                    }
                    arrayList.clear();
                    c7385a.close();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        interfaceC7182h02.mo30561k((C7383u1) it2.next());
                    }
                    return;
                } catch (Throwable th2) {
                    try {
                        c7385a.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            case 3:
                EnvelopeFileObserverIntegration envelopeFileObserverIntegration = (EnvelopeFileObserverIntegration) this.f48264b;
                SentryAndroidOptions sentryAndroidOptions2 = (SentryAndroidOptions) this.f48265c;
                String str2 = (String) this.f48266d;
                C7385a c7385a2 = envelopeFileObserverIntegration.f47688d;
                c7385a2.m31259c();
                try {
                    if (!envelopeFileObserverIntegration.f47687c) {
                        envelopeFileObserverIntegration.m30706c(sentryAndroidOptions2, str2);
                    }
                    c7385a2.close();
                    return;
                } finally {
                }
            default:
                SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = (SystemEventsBreadcrumbsIntegration) this.f48264b;
                InterfaceC7182h0 interfaceC7182h03 = (InterfaceC7182h0) this.f48266d;
                SentryAndroidOptions sentryAndroidOptions3 = (SentryAndroidOptions) this.f48265c;
                C7385a c7385a3 = systemEventsBreadcrumbsIntegration.f47823k;
                c7385a3.m31259c();
                try {
                    if (!systemEventsBreadcrumbsIntegration.f47818f && !systemEventsBreadcrumbsIntegration.f47819g && systemEventsBreadcrumbsIntegration.f47814b == null) {
                        systemEventsBreadcrumbsIntegration.f47814b = new C6923Q0(systemEventsBreadcrumbsIntegration, interfaceC7182h03, sentryAndroidOptions3);
                        if (systemEventsBreadcrumbsIntegration.f47820h == null) {
                            systemEventsBreadcrumbsIntegration.f47820h = new IntentFilter();
                            for (String str3 : systemEventsBreadcrumbsIntegration.f47817e) {
                                systemEventsBreadcrumbsIntegration.f47820h.addAction(str3);
                            }
                        }
                        if (systemEventsBreadcrumbsIntegration.f47821i == null) {
                            systemEventsBreadcrumbsIntegration.f47821i = new HandlerThread("SystemEventsReceiver", 10);
                            systemEventsBreadcrumbsIntegration.f47821i.start();
                        }
                        try {
                            Handler handler = new Handler(systemEventsBreadcrumbsIntegration.f47821i.getLooper());
                            Context context = systemEventsBreadcrumbsIntegration.f47813a;
                            C6923Q0 c6923q0 = systemEventsBreadcrumbsIntegration.f47814b;
                            IntentFilter intentFilter = systemEventsBreadcrumbsIntegration.f47820h;
                            AbstractC7386b.m31279t(sentryAndroidOptions3.getLogger(), "The ILogger object is required.");
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(c6923q0, intentFilter, null, handler, 4);
                            } else {
                                context.registerReceiver(c6923q0, intentFilter, null, handler);
                            }
                            if (!systemEventsBreadcrumbsIntegration.f47822j.getAndSet(true)) {
                                sentryAndroidOptions3.getLogger().mo30505i(EnumC7361t2.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", new Object[0]);
                                AbstractC7386b.m31260a("SystemEventsBreadcrumbs");
                            }
                        } catch (Throwable th4) {
                            sentryAndroidOptions3.setEnableSystemEventBreadcrumbs(false);
                            sentryAndroidOptions3.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", th4);
                        }
                    }
                    c7385a3.close();
                    return;
                } catch (Throwable th5) {
                    try {
                        c7385a3.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
        }
    }

    public /* synthetic */ RunnableC7029w0(Object obj, Object obj2, Object obj3, int i) {
        this.f48263a = i;
        this.f48264b = obj;
        this.f48265c = obj2;
        this.f48266d = obj3;
    }
}
