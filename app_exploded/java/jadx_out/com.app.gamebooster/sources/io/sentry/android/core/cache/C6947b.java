package io.sentry.android.core.cache;

import android.os.SystemClock;
import io.sentry.C6787B0;
import io.sentry.C6826L;
import io.sentry.C6864U2;
import io.sentry.C7320r3;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.C6894C;
import io.sentry.android.core.C6924R0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.C6979c;
import io.sentry.android.core.performance.C7013g;
import io.sentry.android.core.performance.C7014h;
import io.sentry.cache.C7132c;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.util.AbstractC7386b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.List;
import p000.AbstractC8323vk;

/* renamed from: io.sentry.android.core.cache.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6947b extends C7132c {

    /* renamed from: k */
    public static final List f47920k = Arrays.asList(new C6946a(C6894C.class, "ANR", "last_anr_report", new C6787B0(15)), new C6946a(C6924R0.class, "Tombstone", "last_tombstone_report", new C6787B0(16)));

    /* renamed from: j */
    public final C6979c f47921j;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C6947b(io.sentry.android.core.SentryAndroidOptions r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.getCacheDirPath()
            java.lang.String r1 = "cacheDirPath must not be null"
            io.sentry.util.AbstractC7386b.m31279t(r0, r1)
            int r1 = r3.getMaxCacheItems()
            r2.<init>(r3, r0, r1)
            io.sentry.android.core.internal.util.c r3 = io.sentry.android.core.internal.util.C6979c.f48072a
            r2.f47921j = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.cache.C6947b.<init>(io.sentry.android.core.SentryAndroidOptions):void");
    }

    /* renamed from: n */
    public static Long m30804n(C6864U2 c6864u2, String str, String str2) {
        String cacheDirPath = c6864u2.getCacheDirPath();
        AbstractC7386b.m31279t(cacheDirPath, "Cache dir path should be set for getting " + str2 + "s reported");
        File file = new File(cacheDirPath, str);
        try {
            String m31278s = AbstractC7386b.m31278s(file);
            if (m31278s != null && !m31278s.equals("null")) {
                return Long.valueOf(Long.parseLong(m31278s.trim()));
            }
            return null;
        } catch (Throwable th) {
            if (th instanceof FileNotFoundException) {
                c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, AbstractC8323vk.m35203n("Last ", str2, " marker does not exist. %s."), file.getAbsolutePath());
                return null;
            }
            c6864u2.getLogger().mo30504f(EnumC7361t2.ERROR, AbstractC8323vk.m35203n("Error reading last ", str2, " marker"), th);
            return null;
        }
    }

    /* renamed from: o */
    public static void m30805o(C6864U2 c6864u2, Long l, String str, String str2) {
        String cacheDirPath = c6864u2.getCacheDirPath();
        if (cacheDirPath == null) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, AbstractC8323vk.m35203n("Cache dir path is null, the ", str2, " marker will not be written"), new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(cacheDirPath, str));
            try {
                fileOutputStream.write(String.valueOf(l).getBytes(C7132c.f48600i));
                fileOutputStream.flush();
                fileOutputStream.close();
            } finally {
            }
        } catch (Throwable th) {
            c6864u2.getLogger().mo30504f(EnumC7361t2.ERROR, AbstractC8323vk.m35203n("Error writing the ", str2, " marker to the disk"), th);
        }
    }

    @Override // io.sentry.cache.C7132c, io.sentry.cache.InterfaceC7133d
    /* renamed from: p */
    public final boolean mo30806p(C7213c c7213c, C6826L c6826l) {
        Long valueOf;
        boolean mo30806p = super.mo30806p(c7213c, c6826l);
        C7014h c7014h = C7013g.m30851c().f48174e;
        boolean isInstance = C7320r3.class.isInstance(c6826l.m30524b("sentry:typeCheckHint"));
        SentryAndroidOptions sentryAndroidOptions = this.f48601a;
        if (isInstance && c7014h.m30863d()) {
            this.f47921j.getClass();
            long uptimeMillis = SystemClock.uptimeMillis() - c7014h.f48196c;
            if (uptimeMillis <= sentryAndroidOptions.getStartupCrashDurationThresholdMillis()) {
                ILogger logger = sentryAndroidOptions.getLogger();
                EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
                logger.mo30505i(enumC7361t2, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", Long.valueOf(uptimeMillis));
                String outboxPath = sentryAndroidOptions.getOutboxPath();
                if (outboxPath == null) {
                    sentryAndroidOptions.getLogger().mo30505i(enumC7361t2, "Outbox path is null, the startup crash marker file will not be written", new Object[0]);
                } else {
                    File file = new File(outboxPath);
                    if (AbstractC7386b.m31264e(file)) {
                        try {
                            new File(file, "startup_crash").createNewFile();
                        } catch (Throwable th) {
                            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Error writing the startup crash marker file to the disk", th);
                        }
                    } else {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to create outbox dir %s", outboxPath);
                    }
                }
            }
        }
        for (C6946a c6946a : f47920k) {
            Class cls = c6946a.f47916a;
            Object m30524b = c6826l.m30524b("sentry:typeCheckHint");
            if (cls.isInstance(c6826l.m30524b("sentry:typeCheckHint")) && m30524b != null) {
                switch (c6946a.f47919d.f47347a) {
                    case 15:
                        valueOf = Long.valueOf(((C6894C) m30524b).f47681d);
                        break;
                    default:
                        valueOf = Long.valueOf(((C6924R0) m30524b).f47786d);
                        break;
                }
                ILogger logger2 = sentryAndroidOptions.getLogger();
                EnumC7361t2 enumC7361t22 = EnumC7361t2.DEBUG;
                String str = c6946a.f47917b;
                logger2.mo30505i(enumC7361t22, "Writing last reported %s marker with timestamp %d", str, valueOf);
                m30805o(sentryAndroidOptions, valueOf, c6946a.f47918c, str);
            }
        }
        return mo30806p;
    }
}
