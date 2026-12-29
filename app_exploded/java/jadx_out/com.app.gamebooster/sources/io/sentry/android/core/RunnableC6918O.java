package io.sentry.android.core;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import io.sentry.C6826L;
import io.sentry.C6832M1;
import io.sentry.C7230k2;
import io.sentry.EnumC7361t2;
import io.sentry.cache.C7132c;
import io.sentry.cache.InterfaceC7133d;
import io.sentry.hints.AbstractC7188c;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7365d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p000.AbstractC1204S2;

/* renamed from: io.sentry.android.core.O */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC6918O implements Runnable {

    /* renamed from: f */
    public static final long f47764f = TimeUnit.DAYS.toMillis(91);

    /* renamed from: a */
    public final Context f47765a;

    /* renamed from: b */
    public final C6832M1 f47766b;

    /* renamed from: c */
    public final SentryAndroidOptions f47767c;

    /* renamed from: d */
    public final InterfaceC6914M f47768d;

    /* renamed from: e */
    public final long f47769e;

    public RunnableC6918O(Context context, SentryAndroidOptions sentryAndroidOptions, C7365d c7365d, InterfaceC6914M interfaceC6914M) {
        Context applicationContext = context.getApplicationContext();
        this.f47765a = applicationContext != null ? applicationContext : context;
        this.f47766b = C6832M1.f47488a;
        this.f47767c = sentryAndroidOptions;
        this.f47768d = interfaceC6914M;
        c7365d.getClass();
        this.f47769e = System.currentTimeMillis() - f47764f;
    }

    /* renamed from: a */
    public final void m30730a(ApplicationExitInfo applicationExitInfo, boolean z) {
        long timestamp;
        InterfaceC6914M interfaceC6914M = this.f47768d;
        C6916N mo30686c = interfaceC6914M.mo30686c(applicationExitInfo, z);
        if (mo30686c == null) {
            return;
        }
        C6826L c6826l = (C6826L) mo30686c.f47749b;
        C7230k2 c7230k2 = (C7230k2) mo30686c.f47748a;
        boolean equals = this.f47766b.mo30572w(c7230k2, c6826l).equals(C7307w.f49159b);
        SentryAndroidOptions sentryAndroidOptions = this.f47767c;
        if (!equals) {
            if (((AbstractC7188c) mo30686c.f47750c).mo30797d()) {
                return;
            }
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Timed out waiting to flush %s event to disk. Event: %s", interfaceC6914M.getLabel(), c7230k2.f47583a);
        } else {
            if (Boolean.TRUE.equals(c6826l.m30525c(Boolean.class, "sentry:captureFailed"))) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Capturing the %s event failed, leaving the exit for the next app start.", interfaceC6914M.getLabel());
                return;
            }
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "%s event was dropped, marking the exit as reported.", interfaceC6914M.getLabel());
            timestamp = applicationExitInfo.getTimestamp();
            interfaceC6914M.mo30688e(timestamp);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        List historicalProcessExitReasons;
        ApplicationExitInfo applicationExitInfo;
        long timestamp;
        int reason;
        long timestamp2;
        long timestamp3;
        long timestamp4;
        int reason2;
        ActivityManager activityManager = (ActivityManager) this.f47765a.getSystemService("activity");
        SentryAndroidOptions sentryAndroidOptions = this.f47767c;
        if (activityManager == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to retrieve ActivityManager.", new Object[0]);
            return;
        }
        historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.isEmpty()) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "No records in historical exit reasons.", new Object[0]);
            return;
        }
        InterfaceC7133d envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof C7132c) && sentryAndroidOptions.isEnableAutoSessionTracking()) {
            C7132c c7132c = (C7132c) envelopeDiskCache;
            if (!c7132c.m30975l()) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Timed out waiting to flush previous session to its own file.", new Object[0]);
                c7132c.f48605e.countDown();
            }
        }
        ArrayList arrayList = new ArrayList(historicalProcessExitReasons);
        InterfaceC6914M interfaceC6914M = this.f47768d;
        Long mo30684a = interfaceC6914M.mo30684a();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                applicationExitInfo = null;
                break;
            }
            applicationExitInfo = AbstractC1204S2.m6585i(it.next());
            reason2 = applicationExitInfo.getReason();
            if (reason2 == interfaceC6914M.mo30687d()) {
                it.remove();
                break;
            }
        }
        if (applicationExitInfo == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "No %ss have been found in the historical exit reasons list.", interfaceC6914M.getLabel());
            return;
        }
        timestamp = applicationExitInfo.getTimestamp();
        long j = this.f47769e;
        if (timestamp < j) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Latest %s happened too long ago, returning early.", interfaceC6914M.getLabel());
            return;
        }
        if (mo30684a != null) {
            timestamp4 = applicationExitInfo.getTimestamp();
            if (timestamp4 <= mo30684a.longValue()) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Latest %s has already been reported, returning early.", interfaceC6914M.getLabel());
                return;
            }
        }
        if (interfaceC6914M.mo30685b()) {
            Collections.reverse(arrayList);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ApplicationExitInfo m6585i = AbstractC1204S2.m6585i(it2.next());
                reason = m6585i.getReason();
                if (reason == interfaceC6914M.mo30687d()) {
                    timestamp2 = m6585i.getTimestamp();
                    if (timestamp2 < j) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "%s happened too long ago %s.", interfaceC6914M.getLabel(), m6585i);
                    } else {
                        if (mo30684a != null) {
                            timestamp3 = m6585i.getTimestamp();
                            if (timestamp3 <= mo30684a.longValue()) {
                                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "%s has already been reported %s.", interfaceC6914M.getLabel(), m6585i);
                            }
                        }
                        m30730a(m6585i, false);
                    }
                }
            }
        }
        m30730a(applicationExitInfo, true);
    }
}
