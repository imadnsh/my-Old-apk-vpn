package io.sentry.android.core;

import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6851R1;
import io.sentry.InterfaceC7182h0;
import io.sentry.InterfaceC7419x0;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.util.C7385a;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C10502cl2;

/* renamed from: io.sentry.android.core.z0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC7035z0 {

    /* renamed from: a */
    public static final long f48290a = SystemClock.uptimeMillis();

    /* renamed from: b */
    public static final C7385a f48291b = new C7385a();

    /* renamed from: a */
    public static void m30893a(SentryAndroidOptions sentryAndroidOptions, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (InterfaceC7419x0 interfaceC7419x0 : sentryAndroidOptions.getIntegrations()) {
            if (z && (interfaceC7419x0 instanceof FragmentLifecycleIntegration)) {
                arrayList2.add(interfaceC7419x0);
            }
            if (z2 && (interfaceC7419x0 instanceof SentryTimberIntegration)) {
                arrayList.add(interfaceC7419x0);
            }
            if (interfaceC7419x0 instanceof SystemEventsBreadcrumbsIntegration) {
                arrayList3.add(interfaceC7419x0);
            }
        }
        if (arrayList2.size() > 1) {
            for (int i = 0; i < arrayList2.size() - 1; i++) {
                sentryAndroidOptions.getIntegrations().remove((InterfaceC7419x0) arrayList2.get(i));
            }
        }
        if (arrayList.size() > 1) {
            for (int i2 = 0; i2 < arrayList.size() - 1; i2++) {
                sentryAndroidOptions.getIntegrations().remove((InterfaceC7419x0) arrayList.get(i2));
            }
        }
        if (arrayList3.size() > 1) {
            for (int i3 = 0; i3 < arrayList3.size() - 1; i3++) {
                sentryAndroidOptions.getIntegrations().remove((InterfaceC7419x0) arrayList3.get(i3));
            }
        }
    }

    /* renamed from: b */
    public static void m30894b(Context context, InterfaceC6851R1 interfaceC6851R1, C6926T c6926t) {
        Trace.beginSection("SentryAndroid.init");
        try {
            try {
                try {
                    C7385a c7385a = f48291b;
                    c7385a.m31259c();
                    try {
                        AbstractC6855S1.m30603f(new C7030x(), new C7033y0(context, interfaceC6851R1, c6926t));
                        InterfaceC7182h0 m30601d = AbstractC6855S1.m30601d();
                        if (AbstractC6925S.m30760q()) {
                            if (m30601d.mo30560j().isEnableAutoSessionTracking()) {
                                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                m30601d.mo30566q(null, new C10502cl2(atomicBoolean, 19));
                                if (!atomicBoolean.get()) {
                                    m30601d.mo30568s();
                                }
                            }
                            m30601d.mo30560j().getReplayController().mo30433c(true);
                        }
                        c7385a.close();
                    } catch (Throwable th) {
                        try {
                            c7385a.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IllegalAccessException e) {
                    c6926t.mo30504f(EnumC7361t2.FATAL, "Fatal error during SentryAndroid.init(...)", e);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e);
                } catch (InvocationTargetException e2) {
                    c6926t.mo30504f(EnumC7361t2.FATAL, "Fatal error during SentryAndroid.init(...)", e2);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e2);
                }
            } catch (InstantiationException e3) {
                c6926t.mo30504f(EnumC7361t2.FATAL, "Fatal error during SentryAndroid.init(...)", e3);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e3);
            } catch (NoSuchMethodException e4) {
                c6926t.mo30504f(EnumC7361t2.FATAL, "Fatal error during SentryAndroid.init(...)", e4);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e4);
            }
        } finally {
            Trace.endSection();
        }
    }
}
