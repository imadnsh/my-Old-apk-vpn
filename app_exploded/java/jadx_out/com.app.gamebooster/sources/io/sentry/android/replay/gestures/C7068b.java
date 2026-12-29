package io.sentry.android.replay.gestures;

import android.view.View;
import android.view.Window;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.C7044D;
import io.sentry.android.replay.InterfaceC7065f;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.C7385a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p000.AbstractC10379bz0;
import p000.AbstractC8539yz;
import p000.IK1;

/* renamed from: io.sentry.android.replay.gestures.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7068b implements InterfaceC7065f {

    /* renamed from: a */
    public final SentryAndroidOptions f48417a;

    /* renamed from: b */
    public final ReplayIntegration f48418b;

    /* renamed from: c */
    public final ArrayList f48419c = new ArrayList();

    /* renamed from: d */
    public final C7385a f48420d = new C7385a();

    /* renamed from: e */
    public final WeakHashMap f48421e = new WeakHashMap();

    /* renamed from: f */
    public final C7385a f48422f = new C7385a();

    public C7068b(SentryAndroidOptions sentryAndroidOptions, ReplayIntegration replayIntegration) {
        this.f48417a = sentryAndroidOptions;
        this.f48418b = replayIntegration;
    }

    /* renamed from: a */
    public final void m30932a(View view) {
        WeakHashMap weakHashMap = this.f48421e;
        Window m31015A = AbstractC7152a.m31015A(view);
        SentryAndroidOptions sentryAndroidOptions = this.f48417a;
        if (m31015A == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Window is invalid, not tracking gestures", new Object[0]);
            return;
        }
        C7385a c7385a = this.f48422f;
        c7385a.m31259c();
        try {
            WeakReference weakReference = (WeakReference) weakHashMap.get(m31015A);
            if ((weakReference != null ? (WindowCallbackC7067a) weakReference.get() : null) != null) {
                IK1.m3472U(c7385a, null);
                return;
            }
            IK1.m3472U(c7385a, null);
            WindowCallbackC7067a windowCallbackC7067a = new WindowCallbackC7067a(sentryAndroidOptions, this.f48418b, m31015A.getCallback());
            m31015A.setCallback(windowCallbackC7067a);
            c7385a.m31259c();
            try {
                weakHashMap.put(m31015A, new WeakReference(windowCallbackC7067a));
                IK1.m3472U(c7385a, null);
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: b */
    public final void m30933b(View view) {
        C7385a c7385a;
        Window m31015A = AbstractC7152a.m31015A(view);
        if (m31015A == null) {
            this.f48417a.getLogger().mo30505i(EnumC7361t2.DEBUG, "Window was null in stopGestureTracking", new Object[0]);
            return;
        }
        Window.Callback callback = m31015A.getCallback();
        if (callback instanceof WindowCallbackC7067a) {
            m31015A.setCallback(((WindowCallbackC7067a) callback).f48414a);
            c7385a = this.f48422f;
            c7385a.m31259c();
            try {
                IK1.m3472U(c7385a, null);
                return;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        c7385a = this.f48422f;
        c7385a.m31259c();
        try {
            WeakReference weakReference = (WeakReference) this.f48421e.get(m31015A);
            WindowCallbackC7067a windowCallbackC7067a = weakReference != null ? (WindowCallbackC7067a) weakReference.get() : null;
            IK1.m3472U(c7385a, null);
            if (windowCallbackC7067a != null) {
                windowCallbackC7067a.f48416c = null;
            }
        } catch (Throwable th) {
        }
    }

    @Override // io.sentry.android.replay.InterfaceC7065f
    /* renamed from: c */
    public final void mo30899c(View view, boolean z) {
        AbstractC10379bz0.m10865q(view, "root");
        C7385a c7385a = this.f48420d;
        c7385a.m31259c();
        ArrayList arrayList = this.f48419c;
        try {
            if (z) {
                arrayList.add(new WeakReference(view));
                m30932a(view);
            } else {
                m30933b(view);
                AbstractC8539yz.m36248A0(arrayList, new C7044D(view, 1));
            }
            IK1.m3472U(c7385a, null);
        } finally {
        }
    }
}
