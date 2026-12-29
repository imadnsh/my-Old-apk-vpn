package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.ironsource.C5126m4;
import io.sentry.AbstractC6879Y1;
import io.sentry.C6787B0;
import io.sentry.C6826L;
import io.sentry.C6872W2;
import io.sentry.C7409v2;
import io.sentry.EnumC6867V1;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6802F;
import io.sentry.android.core.performance.C7013g;
import io.sentry.android.core.performance.C7014h;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7282a;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7289h;
import io.sentry.protocol.C7295n;
import io.sentry.protocol.C7301q;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7390f;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import p000.C13535vJ1;
import p000.CallableC6414d9;

/* renamed from: io.sentry.android.core.V */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6928V implements InterfaceC6802F {

    /* renamed from: a */
    public final Context f47836a;

    /* renamed from: b */
    public final C6926T f47837b;

    /* renamed from: c */
    public final SentryAndroidOptions f47838c;

    /* renamed from: d */
    public final Future f47839d;

    /* renamed from: e */
    public final C7390f f47840e = new C7390f(new C6787B0(13));

    public C6928V(Context context, C6926T c6926t, SentryAndroidOptions sentryAndroidOptions) {
        Future future;
        Context applicationContext = context.getApplicationContext();
        this.f47836a = applicationContext != null ? applicationContext : context;
        this.f47837b = c6926t;
        this.f47838c = sentryAndroidOptions;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC6927U());
        try {
            future = newSingleThreadExecutor.submit(new CallableC6414d9(19, this, sentryAndroidOptions));
        } catch (RejectedExecutionException e) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.WARNING, "Device info caching task rejected.", e);
            future = null;
        }
        this.f47839d = future;
        newSingleThreadExecutor.shutdown();
    }

    /* renamed from: a */
    public final void m30782a(AbstractC6879Y1 abstractC6879Y1, C6826L c6826l) {
        Boolean bool;
        C7282a mo31160e = abstractC6879Y1.f47584b.mo31160e();
        if (mo31160e == null) {
            mo31160e = new C7282a();
        }
        mo31160e.f48995e = (String) AbstractC6925S.f47790c.m35260g(this.f47836a);
        C7014h m30855b = C7013g.m30851c().m30855b(this.f47838c);
        C6931Y c6931y = null;
        if (m30855b.m30863d()) {
            mo31160e.f48992b = m30855b.m30861b() == null ? null : new Date((long) (r1.f49529a / 1000000.0d));
        }
        if (!AbstractC7386b.m31272m(c6826l) && mo31160e.f49001k == null && (bool = C6906I.f47714e.f47718d) != null) {
            mo31160e.f49001k = Boolean.valueOf(!bool.booleanValue());
        }
        Context context = this.f47836a;
        SentryAndroidOptions sentryAndroidOptions = this.f47838c;
        ILogger logger = sentryAndroidOptions.getLogger();
        C6926T c6926t = this.f47837b;
        PackageInfo m30757n = AbstractC6925S.m30757n(context, logger, c6926t);
        if (m30757n != null) {
            String m30759p = AbstractC6925S.m30759p(m30757n, c6926t);
            if (abstractC6879Y1.f47594l == null) {
                abstractC6879Y1.f47594l = m30759p;
            }
            Future future = this.f47839d;
            if (future != null) {
                try {
                    c6931y = (C6931Y) future.get();
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to retrieve device info", th);
                }
            } else {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            AbstractC6925S.m30768y(m30757n, c6926t, c6931y, mo31160e);
        }
        abstractC6879Y1.f47584b.mo31170o(mo31160e);
    }

    /* renamed from: b */
    public final void m30783b(AbstractC6879Y1 abstractC6879Y1, boolean z, boolean z2) {
        C7279I c7279i = abstractC6879Y1.f47591i;
        if (c7279i == null) {
            c7279i = new C7279I();
            abstractC6879Y1.f47591i = c7279i;
        }
        if (c7279i.f48969b == null) {
            c7279i.f48969b = AbstractC6951e0.m30807a(this.f47836a);
        }
        String str = c7279i.f48971d;
        SentryAndroidOptions sentryAndroidOptions = this.f47838c;
        if (str == null && sentryAndroidOptions.isSendDefaultPii()) {
            c7279i.f48971d = "{{auto}}";
        }
        C7286e c7286e = abstractC6879Y1.f47584b;
        C7289h mo31161f = c7286e.mo31161f();
        Future future = this.f47839d;
        if (mo31161f == null) {
            if (future != null) {
                try {
                    c7286e.mo31172q(((C6931Y) future.get()).m30793a(z, z2));
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to retrieve device info", th);
                }
            } else {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            C7301q mo31163h = c7286e.mo31163h();
            if (future != null) {
                try {
                    c7286e.mo31175t(((C6931Y) future.get()).f47852g);
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to retrieve os system", th2);
                }
            } else {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            if (mo31163h != null) {
                String str2 = mo31163h.f49117a;
                c7286e.mo31167l(mo31163h, (str2 == null || str2.isEmpty()) ? "os_1" : "os_" + str2.trim().toLowerCase(Locale.ROOT));
            }
        }
        if (future == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to retrieve device info", new Object[0]);
            return;
        }
        try {
            C13535vJ1 c13535vJ1 = ((C6931Y) future.get()).f47850e;
            if (c13535vJ1 != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("isSideLoaded", String.valueOf(c13535vJ1.f58968a));
                String str3 = c13535vJ1.f58969b;
                if (str3 != null) {
                    hashMap.put("installerStore", str3);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    abstractC6879Y1.m30654b((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Error getting side loaded info.", th3);
        }
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: c */
    public final C6872W2 mo30448c(C6872W2 c6872w2, C6826L c6826l) {
        boolean m30784d = m30784d(c6872w2, c6826l);
        if (m30784d) {
            m30782a(c6872w2, c6826l);
        }
        m30783b(c6872w2, false, m30784d);
        return c6872w2;
    }

    /* renamed from: d */
    public final boolean m30784d(AbstractC6879Y1 abstractC6879Y1, C6826L c6826l) {
        if (AbstractC7386b.m31281v(c6826l)) {
            return true;
        }
        this.f47838c.getLogger().mo30505i(EnumC7361t2.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", abstractC6879Y1.f47583a);
        return false;
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: e */
    public final C7409v2 mo30449e(C7409v2 c7409v2) {
        SentryAndroidOptions sentryAndroidOptions = this.f47838c;
        try {
            EnumC6867V1 enumC6867V1 = EnumC6867V1.STRING;
            c7409v2.m31311a("device.brand", new C7295n(enumC6867V1, Build.BRAND));
            c7409v2.m31311a("device.model", new C7295n(enumC6867V1.apiName(), Build.MODEL));
            c7409v2.m31311a("device.family", new C7295n(enumC6867V1.apiName(), this.f47840e.m31291a()));
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to retrieve device info", th);
        }
        try {
            EnumC6867V1 enumC6867V12 = EnumC6867V1.STRING;
            c7409v2.m31311a("os.name", new C7295n(enumC6867V12, C5126m4.f35738d));
            c7409v2.m31311a("os.version", new C7295n(enumC6867V12.apiName(), Build.VERSION.RELEASE));
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to retrieve os system", th2);
        }
        return c7409v2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    @Override // io.sentry.InterfaceC6802F
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.C7230k2 mo30450g(io.sentry.C7230k2 r10, io.sentry.C6826L r11) {
        /*
            r9 = this;
            boolean r0 = r9.m30784d(r10, r11)
            r1 = 1
            if (r0 == 0) goto L6a
            r9.m30782a(r10, r11)
            java.util.ArrayList r2 = r10.m31152e()
            if (r2 == 0) goto L6a
            boolean r11 = io.sentry.util.AbstractC7386b.m31272m(r11)
            java.util.ArrayList r2 = r10.m31152e()
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L6a
            java.lang.Object r3 = r2.next()
            io.sentry.protocol.E r3 = (io.sentry.protocol.C7275E) r3
            io.sentry.android.core.internal.util.e r4 = io.sentry.android.core.internal.util.C6981e.f48074a
            r4.getClass()
            java.lang.Long r4 = r3.f48948a
            if (r4 == 0) goto L52
            long r4 = r4.longValue()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            java.lang.Thread r6 = r6.getThread()
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 36
            if (r7 < r8) goto L48
            long r6 = p000.JY0.m3822b(r6)
            goto L4c
        L48:
            long r6 = r6.getId()
        L4c:
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 != 0) goto L52
            r4 = r1
            goto L53
        L52:
            r4 = 0
        L53:
            java.lang.Boolean r5 = r3.f48953f
            if (r5 != 0) goto L5d
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)
            r3.f48953f = r5
        L5d:
            if (r11 != 0) goto L1c
            java.lang.Boolean r5 = r3.f48955h
            if (r5 != 0) goto L1c
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.f48955h = r4
            goto L1c
        L6a:
            r9.m30783b(r10, r1, r0)
            java.util.ArrayList r11 = r10.m31151d()
            if (r11 == 0) goto Lae
            int r0 = r11.size()
            if (r0 <= r1) goto Lae
            java.lang.Object r0 = p000.AbstractC8323vk.m35196g(r1, r11)
            io.sentry.protocol.v r0 = (io.sentry.protocol.C7306v) r0
            java.lang.String r1 = "java.lang"
            java.lang.String r2 = r0.f49154c
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lae
            io.sentry.protocol.C r0 = r0.f49156e
            if (r0 == 0) goto Lae
            java.util.List r0 = r0.f48942a
            if (r0 == 0) goto Lae
            java.util.Iterator r0 = r0.iterator()
        L95:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lae
            java.lang.Object r1 = r0.next()
            io.sentry.protocol.A r1 = (io.sentry.protocol.C7271A) r1
            java.lang.String r2 = "com.android.internal.os.RuntimeInit$MethodAndArgsCaller"
            java.lang.String r1 = r1.f48925f
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L95
            java.util.Collections.reverse(r11)
        Lae:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C6928V.mo30450g(io.sentry.k2, io.sentry.L):io.sentry.k2");
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: h */
    public final C7276F mo30451h(C7276F c7276f, C6826L c6826l) {
        boolean m30784d = m30784d(c7276f, c6826l);
        if (m30784d) {
            m30782a(c7276f, c6826l);
        }
        m30783b(c7276f, false, m30784d);
        return c7276f;
    }
}
