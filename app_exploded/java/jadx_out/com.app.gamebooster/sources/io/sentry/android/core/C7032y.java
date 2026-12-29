package io.sentry.android.core;

import android.content.Context;
import android.os.Build;
import com.adjust.sdk.Constants;
import io.sentry.AbstractC6855S1;
import io.sentry.C6864U2;
import io.sentry.C7161d3;
import io.sentry.C7420x1;
import io.sentry.C7424y1;
import io.sentry.CallableC6830M;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7317r0;
import io.sentry.InterfaceC7354s0;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import io.sentry.util.InterfaceC7389e;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.XU0;

/* renamed from: io.sentry.android.core.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7032y implements InterfaceC7354s0 {

    /* renamed from: a */
    public final Context f48270a;

    /* renamed from: b */
    public final ILogger f48271b;

    /* renamed from: c */
    public final String f48272c;

    /* renamed from: d */
    public final boolean f48273d;

    /* renamed from: e */
    public final int f48274e;

    /* renamed from: f */
    public final InterfaceC7389e f48275f;

    /* renamed from: g */
    public final C6926T f48276g;

    /* renamed from: j */
    public final C6992p f48279j;

    /* renamed from: k */
    public volatile C7424y1 f48280k;

    /* renamed from: m */
    public long f48282m;

    /* renamed from: n */
    public long f48283n;

    /* renamed from: o */
    public Date f48284o;

    /* renamed from: h */
    public boolean f48277h = false;

    /* renamed from: i */
    public final AtomicBoolean f48278i = new AtomicBoolean(false);

    /* renamed from: l */
    public volatile C7028w f48281l = null;

    /* renamed from: p */
    public final C7385a f48285p = new C7385a();

    public C7032y(Context context, C6926T c6926t, C6992p c6992p, ILogger iLogger, String str, boolean z, int i, InterfaceC7389e interfaceC7389e) {
        Context applicationContext = context.getApplicationContext();
        this.f48270a = applicationContext != null ? applicationContext : context;
        AbstractC7386b.m31279t(iLogger, "ILogger is required");
        this.f48271b = iLogger;
        this.f48279j = c6992p;
        AbstractC7386b.m31279t(c6926t, "The BuildInfoProvider is required.");
        this.f48276g = c6926t;
        this.f48272c = str;
        this.f48273d = z;
        this.f48274e = i;
        this.f48275f = interfaceC7389e;
        this.f48284o = new Date();
    }

    @Override // io.sentry.InterfaceC7354s0
    /* renamed from: a */
    public final void mo30594a(InterfaceC7317r0 interfaceC7317r0) {
        if (this.f48278i.get() && this.f48280k == null) {
            C7385a c7385a = this.f48285p;
            c7385a.m31259c();
            try {
                if (this.f48278i.get() && this.f48280k == null) {
                    this.f48280k = new C7424y1(interfaceC7317r0, Long.valueOf(this.f48282m), Long.valueOf(this.f48283n));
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
        }
    }

    @Override // io.sentry.InterfaceC7354s0
    /* renamed from: b */
    public final C7420x1 mo30595b(C7161d3 c7161d3, List list, C6864U2 c6864u2) {
        return m30892c(c7161d3.f48670e, c7161d3.f48666a.m31222a(), c7161d3.f48667b.f48743c.f48759a.m31222a(), false, list, c6864u2);
    }

    /* renamed from: c */
    public final C7420x1 m30892c(String str, String str2, String str3, boolean z, List list, C6864U2 c6864u2) {
        this.f48276g.getClass();
        int i = Build.VERSION.SDK_INT;
        if (this.f48281l != null) {
            C7385a c7385a = this.f48285p;
            c7385a.m31259c();
            try {
                C7424y1 c7424y1 = this.f48280k;
                if (c7424y1 == null || !c7424y1.f49521a.equals(str2)) {
                    this.f48271b.mo30505i(EnumC7361t2.INFO, "Transaction %s (%s) finished, but was not currently being profiled. Skipping", str, str3);
                    c7385a.close();
                    return null;
                }
                this.f48280k = null;
                c7385a.close();
                this.f48271b.mo30505i(EnumC7361t2.DEBUG, "Transaction %s (%s) finished.", str, str3);
                C7026v m30885a = this.f48281l.m30885a(list, false);
                this.f48278i.set(false);
                if (m30885a != null) {
                    long j = m30885a.f48241a - this.f48282m;
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(c7424y1);
                    long j2 = m30885a.f48241a;
                    long j3 = this.f48282m;
                    long j4 = m30885a.f48242b;
                    long j5 = this.f48283n;
                    if (c7424y1.f49525e == null) {
                        c7424y1.f49525e = Long.valueOf(j2 - j3);
                        c7424y1.f49524d = Long.valueOf(c7424y1.f49524d.longValue() - j3);
                        c7424y1.f49527g = Long.valueOf(j4 - j5);
                        c7424y1.f49526f = Long.valueOf(c7424y1.f49526f.longValue() - j5);
                    }
                    Long l = c6864u2 instanceof SentryAndroidOptions ? C6931Y.m30791c(this.f48270a, (SentryAndroidOptions) c6864u2).f47853h : null;
                    String l2 = l != null ? Long.toString(l.longValue()) : "0";
                    String[] strArr = Build.SUPPORTED_ABIS;
                    File file = m30885a.f48243c;
                    Date date = this.f48284o;
                    String l3 = Long.toString(j);
                    this.f48276g.getClass();
                    String str4 = (strArr == null || strArr.length <= 0) ? "" : strArr[0];
                    CallableC6830M callableC6830M = new CallableC6830M(2);
                    this.f48276g.getClass();
                    String str5 = Build.MANUFACTURER;
                    this.f48276g.getClass();
                    String str6 = Build.MODEL;
                    this.f48276g.getClass();
                    return new C7420x1(file, date, arrayList, str, str2, str3, l3, i, str4, callableC6830M, str5, str6, Build.VERSION.RELEASE, this.f48276g.m30778b(), l2, c6864u2.getProguardUuid(), c6864u2.getRelease(), c6864u2.getEnvironment(), (m30885a.f48245e || z) ? "timeout" : Constants.NORMAL, m30885a.f48244d);
                }
            } finally {
            }
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7354s0
    public final void close() {
        C7032y c7032y;
        C7424y1 c7424y1 = this.f48280k;
        if (c7424y1 != null) {
            c7032y = this;
            c7032y.m30892c(c7424y1.f49523c, c7424y1.f49521a, c7424y1.f49522b, true, null, AbstractC6855S1.m30601d().mo30560j());
        } else {
            c7032y = this;
        }
        c7032y.f48278i.set(false);
        if (c7032y.f48281l == null) {
            return;
        }
        C7028w c7028w = c7032y.f48281l;
        C7385a c7385a = c7028w.f48262o;
        c7385a.m31259c();
        try {
            Future future = c7028w.f48251d;
            if (future != null) {
                future.cancel(true);
                c7028w.f48251d = null;
            }
            if (c7028w.f48261n) {
                c7028w.m30885a(null, true);
            }
            c7385a.close();
        } finally {
        }
    }

    @Override // io.sentry.InterfaceC7354s0
    public final boolean isRunning() {
        return this.f48278i.get();
    }

    @Override // io.sentry.InterfaceC7354s0
    public final void start() {
        XU0 m30887c;
        this.f48276g.getClass();
        if (this.f48278i.getAndSet(true)) {
            return;
        }
        if (!this.f48277h) {
            this.f48277h = true;
            if (this.f48273d) {
                String str = this.f48272c;
                if (str == null) {
                    this.f48271b.mo30505i(EnumC7361t2.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
                } else {
                    int i = this.f48274e;
                    if (i <= 0) {
                        this.f48271b.mo30505i(EnumC7361t2.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i));
                    } else {
                        this.f48281l = new C7028w(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / this.f48274e, this.f48279j, this.f48275f, this.f48271b);
                    }
                }
            } else {
                this.f48271b.mo30505i(EnumC7361t2.INFO, "Profiling is disabled in options.", new Object[0]);
            }
        }
        if (this.f48281l != null && (m30887c = this.f48281l.m30887c()) != null) {
            this.f48282m = m30887c.f17696a;
            this.f48283n = m30887c.f17697b;
            this.f48284o = (Date) m30887c.f17698c;
            this.f48271b.mo30505i(EnumC7361t2.DEBUG, "Profiler started.", new Object[0]);
            return;
        }
        if (this.f48281l != null && this.f48281l.f48261n) {
            this.f48271b.mo30505i(EnumC7361t2.WARNING, "A profile is already running. This profile will be ignored.", new Object[0]);
            return;
        }
        C7385a c7385a = this.f48285p;
        c7385a.m31259c();
        try {
            this.f48280k = null;
            c7385a.close();
            this.f48278i.set(false);
        } finally {
        }
    }
}
