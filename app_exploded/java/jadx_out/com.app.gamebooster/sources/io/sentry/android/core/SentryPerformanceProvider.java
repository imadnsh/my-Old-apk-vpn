package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.sentry.C6827L0;
import io.sentry.C6859T1;
import io.sentry.C6864U2;
import io.sentry.C7167f;
import io.sentry.C7245m2;
import io.sentry.C7260o3;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.android.core.performance.C7013g;
import io.sentry.util.C7385a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import p000.C10502cl2;
import p000.O02;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class SentryPerformanceProvider extends AbstractC6932Z {

    /* renamed from: e */
    public static final long f47808e = SystemClock.uptimeMillis();

    /* renamed from: f */
    public static final /* synthetic */ int f47809f = 0;

    /* renamed from: b */
    public Application f47810b;

    /* renamed from: c */
    public final C6926T f47811c;

    /* renamed from: d */
    public final C6926T f47812d;

    public SentryPerformanceProvider() {
        C6926T c6926t = new C6926T(1);
        this.f47811c = c6926t;
        this.f47812d = new C6926T((ILogger) c6926t);
    }

    /* renamed from: a */
    public final void m30772a(Context context, C6859T1 c6859t1, C7013g c7013g) {
        boolean z = c6859t1.f47550i;
        C6926T c6926t = this.f47811c;
        if (!z) {
            c6926t.mo30505i(EnumC7361t2.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        C6958i c6958i = new C6958i(this.f47812d, new C6992p(context.getApplicationContext(), c6926t, this.f47812d), c6926t, c6859t1.f47546e, c6859t1.f47549h, new C10502cl2(new C7245m2(), 21));
        c7013g.f48178i = null;
        c7013g.f48179j = c6958i;
        c6926t.mo30505i(EnumC7361t2.DEBUG, "App start continuous profiling started.", new Object[0]);
        C6864U2 empty = C6864U2.empty();
        empty.setProfileSessionSampleRate(Double.valueOf(c6859t1.f47550i ? 1.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        c6958i.mo30623c(c6859t1.f47554m, new C7260o3(empty));
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryPerformanceProvider.class.getName().equals(providerInfo.authority)) {
            throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
        }
        super.attachInfo(context, providerInfo);
    }

    /* renamed from: b */
    public final void m30773b(Context context, C6859T1 c6859t1, C7013g c7013g) {
        boolean z = c6859t1.f47544c;
        O02 o02 = new O02(Boolean.valueOf(z), c6859t1.f47545d, (Double) null, Boolean.valueOf(c6859t1.f47542a), c6859t1.f47543b);
        c7013g.f48180k = o02;
        boolean booleanValue = ((Boolean) o02.f10596d).booleanValue();
        C6926T c6926t = this.f47811c;
        if (!booleanValue || !z) {
            c6926t.mo30505i(EnumC7361t2.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        C7245m2 c7245m2 = new C7245m2();
        C7032y c7032y = new C7032y(context, this.f47812d, new C6992p(context, c6926t, this.f47812d), c6926t, c6859t1.f47546e, c6859t1.f47547f, c6859t1.f47549h, new C10502cl2(c7245m2, 21));
        c7013g.f48179j = null;
        c7013g.f48178i = c7032y;
        c6926t.mo30505i(EnumC7361t2.DEBUG, "App start profiling started.", new Object[0]);
        c7032y.start();
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.BufferedReader, java.io.Reader] */
    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        C6859T1 c6859t1;
        C6827L0 c6827l0;
        C7013g.m30852e(this);
        C7013g m30851c = C7013g.m30851c();
        Context context = getContext();
        m30851c.f48174e.m30865f(f47808e);
        this.f47812d.getClass();
        m30851c.f48173d.m30865f(Process.getStartUptimeMillis());
        if (context instanceof Application) {
            this.f47810b = (Application) context;
        }
        Application application = this.f47810b;
        if (application != null) {
            m30851c.m30858h(application);
        }
        Context context2 = getContext();
        C6926T c6926t = this.f47811c;
        if (context2 == null) {
            c6926t.mo30505i(EnumC7361t2.FATAL, "App. Context from ContentProvider is null", new Object[0]);
        } else {
            File file = new File(new File(context2.getCacheDir(), "sentry"), "app_start_profiling_config");
            if (file.exists() && (r4 = file.canRead()) != 0) {
                try {
                    try {
                        ?? canRead = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                        try {
                            c6827l0 = new C6827L0(canRead);
                        } catch (Exception e) {
                            c6926t.mo30504f(EnumC7361t2.ERROR, "Error when deserializing", e);
                            c6859t1 = null;
                        }
                        try {
                            c6859t1 = C7167f.m31100c(c6827l0, c6926t);
                            c6827l0.close();
                            if (c6859t1 == null) {
                                c6926t.mo30505i(EnumC7361t2.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", new Object[0]);
                            } else if (Build.VERSION.SDK_INT >= 35) {
                                c6926t.mo30505i(EnumC7361t2.DEBUG, "Device is API 35+. Skipping legacy app-start profiling — Perfetto ProfilingManager will be initialized after Sentry.init().", new Object[0]);
                            } else if (!c6859t1.f47553l) {
                                c6926t.mo30505i(EnumC7361t2.WARNING, "enableLegacyProfiling is disabled and device is below API 35. App start profiling will not start.", new Object[0]);
                            } else if (c6859t1.f47548g && c6859t1.f47552k) {
                                m30772a(context2, c6859t1, m30851c);
                            } else if (!c6859t1.f47547f) {
                                c6926t.mo30505i(EnumC7361t2.INFO, "Profiling is not enabled. App start profiling will not start.", new Object[0]);
                            } else if (c6859t1.f47551j) {
                                m30773b(context2, c6859t1, m30851c);
                            }
                            canRead.close();
                        } catch (Throwable th) {
                            try {
                                c6827l0.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } finally {
                    }
                } catch (FileNotFoundException e2) {
                    c6926t.mo30504f(EnumC7361t2.ERROR, "App start profiling config file not found. ", e2);
                } catch (Throwable th3) {
                    c6926t.mo30504f(EnumC7361t2.ERROR, "Error reading app start profiling config file. ", th3);
                }
            }
        }
        C7013g.m30853f(this);
        return true;
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        C7385a c7385a = C7013g.f48167A;
        c7385a.m31259c();
        try {
            C7032y c7032y = C7013g.m30851c().f48178i;
            if (c7032y != null) {
                c7032y.close();
            }
            C6958i c6958i = C7013g.m30851c().f48179j;
            if (c6958i != null) {
                c6958i.mo30622b(true);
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
