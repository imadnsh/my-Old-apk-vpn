package io.sentry.android.core;

import android.net.TrafficStats;
import android.util.Log;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7257o0;
import io.sentry.logger.InterfaceC7238b;
import io.sentry.logger.InterfaceC7239c;
import io.sentry.metrics.InterfaceC7247a;
import io.sentry.metrics.InterfaceC7248b;
import p000.C11569jG0;

/* renamed from: io.sentry.android.core.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7030x implements InterfaceC7257o0, InterfaceC6949d0, ILogger, InterfaceC7239c, InterfaceC7248b {

    /* renamed from: a */
    public static final C7030x f48267a = new C7030x();

    /* renamed from: b */
    public static final C7030x f48268b = new C7030x();

    @Override // io.sentry.InterfaceC7257o0
    /* renamed from: a */
    public void mo30888a() {
        TrafficStats.clearThreadStatsTag();
    }

    @Override // io.sentry.InterfaceC7257o0
    /* renamed from: b */
    public void mo30889b() {
        TrafficStats.setThreadStatsTag(61441);
    }

    @Override // io.sentry.logger.InterfaceC7239c
    /* renamed from: c */
    public InterfaceC7238b mo30890c(SentryAndroidOptions sentryAndroidOptions, C11569jG0 c11569jG0) {
        C7001n c7001n = new C7001n(sentryAndroidOptions, c11569jG0);
        C6906I.f47714e.m30716c(c7001n);
        return c7001n;
    }

    @Override // io.sentry.ILogger
    /* renamed from: d */
    public void mo30503d(EnumC7361t2 enumC7361t2, Throwable th, String str, Object... objArr) {
        if (objArr.length == 0) {
            mo30504f(enumC7361t2, str, th);
        } else {
            mo30504f(enumC7361t2, String.format(str, objArr), th);
        }
    }

    @Override // io.sentry.ILogger
    /* renamed from: f */
    public void mo30504f(EnumC7361t2 enumC7361t2, String str, Throwable th) {
        Log.wtf("Sentry", str, th);
    }

    @Override // io.sentry.ILogger
    /* renamed from: i */
    public void mo30505i(EnumC7361t2 enumC7361t2, String str, Object... objArr) {
        if (objArr.length == 0) {
            Log.println(7, "Sentry", str);
        } else {
            Log.println(7, "Sentry", String.format(str, objArr));
        }
    }

    @Override // io.sentry.ILogger
    /* renamed from: k */
    public boolean mo30506k(EnumC7361t2 enumC7361t2) {
        return true;
    }

    @Override // io.sentry.metrics.InterfaceC7248b
    /* renamed from: c */
    public InterfaceC7247a mo30891c(SentryAndroidOptions sentryAndroidOptions, C11569jG0 c11569jG0) {
        C7005p c7005p = new C7005p(sentryAndroidOptions, c11569jG0);
        C6906I.f47714e.m30716c(c7005p);
        return c7005p;
    }
}
