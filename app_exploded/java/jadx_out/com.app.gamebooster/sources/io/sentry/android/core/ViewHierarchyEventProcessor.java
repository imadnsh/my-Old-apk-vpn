package io.sentry.android.core;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import io.sentry.C6826L;
import io.sentry.C6885a;
import io.sentry.C7230k2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6802F;
import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7280J;
import io.sentry.protocol.C7281K;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.thread.InterfaceC7403a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p000.C0362FW;
import p000.GD0;
import p000.RunnableC8319vg;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ViewHierarchyEventProcessor implements InterfaceC6802F {

    /* renamed from: a */
    public final SentryAndroidOptions f47841a;

    /* renamed from: b */
    public final C0362FW f47842b = new C0362FW(2000, 3);

    public ViewHierarchyEventProcessor(SentryAndroidOptions sentryAndroidOptions) {
        this.f47841a = sentryAndroidOptions;
        if (sentryAndroidOptions.isAttachViewHierarchy()) {
            AbstractC7386b.m31260a("ViewHierarchy");
        }
    }

    /* renamed from: a */
    public static void m30785a(View view, C7281K c7281k, List list) {
        if (view instanceof ViewGroup) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw GD0.m2522d(it);
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            if (childCount == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(childCount);
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    C7281K m30787d = m30787d(childAt);
                    arrayList.add(m30787d);
                    m30785a(childAt, m30787d, list);
                }
            }
            c7281k.f48989k = arrayList;
        }
    }

    /* renamed from: b */
    public static C7280J m30786b(Activity activity, List list, InterfaceC7403a interfaceC7403a, ILogger iLogger) {
        ILogger iLogger2;
        Throwable th;
        if (activity == null) {
            iLogger.mo30505i(EnumC7361t2.INFO, "Missing activity for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            iLogger.mo30505i(EnumC7361t2.INFO, "Missing window for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        View peekDecorView = window.peekDecorView();
        if (peekDecorView == null) {
            iLogger.mo30505i(EnumC7361t2.INFO, "Missing decor view for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        try {
            if (interfaceC7403a.mo30837a()) {
                try {
                    ArrayList arrayList = new ArrayList(1);
                    C7280J c7280j = new C7280J("android_view_system", arrayList);
                    C7281K m30787d = m30787d(peekDecorView);
                    arrayList.add(m30787d);
                    m30785a(peekDecorView, m30787d, list);
                    return c7280j;
                } catch (Throwable th2) {
                    th = th2;
                    iLogger2 = iLogger;
                    iLogger2.mo30504f(EnumC7361t2.ERROR, "Failed to process view hierarchy.", th);
                    return null;
                }
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            AtomicReference atomicReference = new AtomicReference(null);
            iLogger2 = iLogger;
            try {
                activity.runOnUiThread(new RunnableC8319vg(atomicReference, peekDecorView, list, countDownLatch, iLogger2, 8));
                if (countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                    return (C7280J) atomicReference.get();
                }
                return null;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                iLogger2.mo30504f(EnumC7361t2.ERROR, "Failed to process view hierarchy.", th);
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
            iLogger2 = iLogger;
        }
    }

    /* renamed from: d */
    public static C7281K m30787d(View view) {
        C7281K c7281k = new C7281K();
        c7281k.f48980b = AbstractC7152a.m31053w(view);
        try {
            String m31016B = AbstractC7152a.m31016B(view);
            if (m31016B != null) {
                c7281k.f48981c = m31016B;
            }
        } catch (Throwable unused) {
        }
        c7281k.f48985g = Double.valueOf(view.getX());
        c7281k.f48986h = Double.valueOf(view.getY());
        c7281k.f48983e = Double.valueOf(view.getWidth());
        c7281k.f48984f = Double.valueOf(view.getHeight());
        c7281k.f48988j = Double.valueOf(view.getAlpha());
        int visibility = view.getVisibility();
        if (visibility == 0) {
            c7281k.f48987i = "visible";
        } else if (visibility == 4) {
            c7281k.f48987i = "invisible";
        } else if (visibility == 8) {
            c7281k.f48987i = "gone";
        }
        return c7281k;
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: g */
    public final C7230k2 mo30450g(C7230k2 c7230k2, C6826L c6826l) {
        C7280J m30786b;
        if (c7230k2.m31154g()) {
            SentryAndroidOptions sentryAndroidOptions = this.f47841a;
            if (!sentryAndroidOptions.isAttachViewHierarchy()) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "attachViewHierarchy is disabled.", new Object[0]);
                return c7230k2;
            }
            if (!AbstractC7386b.m31272m(c6826l)) {
                boolean m2300a = this.f47842b.m2300a();
                sentryAndroidOptions.getBeforeViewHierarchyCaptureCallback();
                if (!m2300a && (m30786b = m30786b(C6926T.f47825b.m30777a(), sentryAndroidOptions.getViewHierarchyExporters(), sentryAndroidOptions.getThreadChecker(), sentryAndroidOptions.getLogger())) != null) {
                    c6826l.f47467e = new C6885a(m30786b);
                }
            }
        }
        return c7230k2;
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: h */
    public final C7276F mo30451h(C7276F c7276f, C6826L c6826l) {
        return c7276f;
    }
}
