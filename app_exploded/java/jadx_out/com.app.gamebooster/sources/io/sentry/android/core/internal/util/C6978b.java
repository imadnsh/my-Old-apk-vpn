package io.sentry.android.core.internal.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.SystemClock;
import com.ironsource.C5047i4;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.EnumC6853S;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6857T;
import io.sentry.InterfaceC6861U;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.android.core.C6906I;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.InterfaceC6900F;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.C7385a;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C1465W4;

/* renamed from: io.sentry.android.core.internal.util.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6978b implements InterfaceC6861U, InterfaceC6900F {

    /* renamed from: m */
    public static volatile ConnectivityManager f48056m;

    /* renamed from: a */
    public final Context f48061a;

    /* renamed from: b */
    public final SentryAndroidOptions f48062b;

    /* renamed from: c */
    public final C6926T f48063c;

    /* renamed from: d */
    public final C6979c f48064d;

    /* renamed from: e */
    public final ArrayList f48065e;

    /* renamed from: f */
    public final C7385a f48066f;

    /* renamed from: g */
    public volatile C1465W4 f48067g;

    /* renamed from: h */
    public volatile NetworkCapabilities f48068h;

    /* renamed from: i */
    public volatile Network f48069i;

    /* renamed from: j */
    public volatile long f48070j;

    /* renamed from: k */
    public final AtomicBoolean f48071k;

    /* renamed from: l */
    public static final C7385a f48055l = new C7385a();

    /* renamed from: n */
    public static final C7385a f48057n = new C7385a();

    /* renamed from: o */
    public static final ArrayList f48058o = new ArrayList();

    /* renamed from: p */
    public static final int[] f48059p = {1, 0, 3, 2};

    /* renamed from: q */
    public static final int[] f48060q = new int[2];

    public C6978b(Context context, C6926T c6926t, SentryAndroidOptions sentryAndroidOptions) {
        C6979c c6979c = C6979c.f48072a;
        this.f48066f = new C7385a();
        this.f48070j = 0L;
        this.f48071k = new AtomicBoolean(false);
        Context applicationContext = context.getApplicationContext();
        this.f48061a = applicationContext != null ? applicationContext : context;
        this.f48062b = sentryAndroidOptions;
        this.f48063c = c6926t;
        this.f48064d = c6979c;
        this.f48065e = new ArrayList();
        int[] iArr = f48060q;
        iArr[0] = 12;
        iArr[1] = 16;
        m30832D(new RunnableC6977a(this, 1));
        C6906I.f47714e.m30716c(this);
    }

    /* renamed from: C */
    public static ConnectivityManager m30828C(Context context, ILogger iLogger) {
        if (f48056m != null) {
            return f48056m;
        }
        C7385a c7385a = f48055l;
        c7385a.m31259c();
        try {
            if (f48056m != null) {
                ConnectivityManager connectivityManager = f48056m;
                c7385a.close();
                return connectivityManager;
            }
            f48056m = (ConnectivityManager) context.getSystemService("connectivity");
            if (f48056m == null) {
                iLogger.mo30505i(EnumC7361t2.INFO, "ConnectivityManager is null and cannot check network status", new Object[0]);
            }
            ConnectivityManager connectivityManager2 = f48056m;
            c7385a.close();
            return connectivityManager2;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static boolean m30829c(Context context, ILogger iLogger, C6926T c6926t, ConnectivityManager.NetworkCallback networkCallback) {
        c6926t.getClass();
        if (!AbstractC7152a.m31019F(context)) {
            iLogger.mo30505i(EnumC7361t2.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        C7385a c7385a = f48057n;
        c7385a.m31259c();
        try {
            f48058o.add(networkCallback);
            c7385a.close();
            return true;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: p */
    public static String m30830p(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities.hasTransport(3)) {
            return C5047i4.f35228e;
        }
        if (networkCapabilities.hasTransport(1)) {
            return C5047i4.f35225b;
        }
        if (networkCapabilities.hasTransport(0)) {
            return C5047i4.f35230g;
        }
        return null;
    }

    /* renamed from: A */
    public final String m30831A() {
        NetworkCapabilities networkCapabilities = this.f48068h;
        if (networkCapabilities != null) {
            return m30830p(networkCapabilities);
        }
        Context context = this.f48061a;
        ILogger logger = this.f48062b.getLogger();
        C6926T c6926t = this.f48063c;
        ConnectivityManager m30828C = m30828C(context, logger);
        if (m30828C != null) {
            if (!AbstractC7152a.m31019F(context)) {
                logger.mo30505i(EnumC7361t2.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                return null;
            }
            try {
                c6926t.getClass();
                Network activeNetwork = m30828C.getActiveNetwork();
                if (activeNetwork == null) {
                    logger.mo30505i(EnumC7361t2.INFO, "Network is null and cannot check network status", new Object[0]);
                    return null;
                }
                NetworkCapabilities networkCapabilities2 = m30828C.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities2 == null) {
                    logger.mo30505i(EnumC7361t2.INFO, "NetworkCapabilities is null and cannot check network type", new Object[0]);
                    return null;
                }
                boolean hasTransport = networkCapabilities2.hasTransport(3);
                boolean hasTransport2 = networkCapabilities2.hasTransport(1);
                boolean hasTransport3 = networkCapabilities2.hasTransport(0);
                if (hasTransport) {
                    return C5047i4.f35228e;
                }
                if (hasTransport2) {
                    return C5047i4.f35225b;
                }
                if (hasTransport3) {
                    return C5047i4.f35230g;
                }
            } catch (Throwable th) {
                logger.mo30504f(EnumC7361t2.ERROR, "Failed to retrieve network info", th);
                return null;
            }
        }
        return null;
    }

    /* renamed from: D */
    public final void m30832D(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f48062b;
        try {
            sentryAndroidOptions.getExecutorService().submit(runnable);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "AndroidConnectionStatusProvider submit failed", th);
        }
    }

    /* renamed from: G */
    public final void m30833G(boolean z) {
        C7385a c7385a = this.f48066f;
        c7385a.m31259c();
        if (z) {
            try {
                this.f48065e.clear();
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        C1465W4 c1465w4 = this.f48067g;
        this.f48067g = null;
        if (c1465w4 != null) {
            Context context = this.f48061a;
            ILogger logger = this.f48062b.getLogger();
            ConnectivityManager m30828C = m30828C(context, logger);
            if (m30828C != null) {
                try {
                    m30828C.unregisterNetworkCallback(c1465w4);
                } catch (Throwable th3) {
                    logger.mo30504f(EnumC7361t2.WARNING, "unregisterNetworkCallback failed", th3);
                }
            }
        }
        this.f48068h = null;
        this.f48069i = null;
        this.f48070j = 0L;
        c7385a.close();
        this.f48062b.getLogger().mo30505i(EnumC7361t2.DEBUG, "Network callback unregistered", new Object[0]);
    }

    /* renamed from: H */
    public final void m30834H(NetworkCapabilities networkCapabilities) {
        C7385a c7385a = this.f48066f;
        c7385a.m31259c();
        try {
            if (networkCapabilities != null) {
                this.f48068h = networkCapabilities;
            } else {
                if (!AbstractC7152a.m31019F(this.f48061a)) {
                    this.f48062b.getLogger().mo30505i(EnumC7361t2.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                    this.f48068h = null;
                    this.f48064d.getClass();
                    this.f48070j = SystemClock.uptimeMillis();
                    c7385a.close();
                    return;
                }
                this.f48063c.getClass();
                ConnectivityManager m30828C = m30828C(this.f48061a, this.f48062b.getLogger());
                if (m30828C != null) {
                    Network activeNetwork = m30828C.getActiveNetwork();
                    this.f48068h = activeNetwork != null ? m30828C.getNetworkCapabilities(activeNetwork) : null;
                } else {
                    this.f48068h = null;
                }
            }
            this.f48064d.getClass();
            this.f48070j = SystemClock.uptimeMillis();
            this.f48062b.getLogger().mo30505i(EnumC7361t2.DEBUG, "Cache updated - Status: " + m30836i() + ", Type: " + m30831A(), new Object[0]);
        } catch (Throwable th) {
            try {
                this.f48062b.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to update connection status cache", th);
                this.f48068h = null;
                this.f48064d.getClass();
                this.f48070j = SystemClock.uptimeMillis();
            } catch (Throwable th2) {
                try {
                    c7385a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        c7385a.close();
    }

    @Override // io.sentry.InterfaceC6861U
    /* renamed from: X */
    public final boolean mo30616X(InterfaceC6857T interfaceC6857T) {
        C7385a c7385a = this.f48066f;
        c7385a.m31259c();
        try {
            this.f48065e.add(interfaceC6857T);
            c7385a.close();
            m30835h();
            return this.f48067g != null;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m30832D(new RunnableC6977a(this, 0));
    }

    @Override // io.sentry.InterfaceC6861U
    /* renamed from: d0 */
    public final void mo30617d0(InterfaceC6857T interfaceC6857T) {
        C7385a c7385a = this.f48066f;
        c7385a.m31259c();
        try {
            this.f48065e.remove(interfaceC6857T);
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

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: e */
    public final void mo30707e() {
        if (this.f48067g != null) {
            return;
        }
        m30832D(new RunnableC6977a(this, 3));
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: g */
    public final void mo30708g() {
        if (this.f48067g == null) {
            return;
        }
        m30832D(new RunnableC6977a(this, 2));
    }

    @Override // io.sentry.InterfaceC6861U
    public final String getConnectionType() {
        this.f48064d.getClass();
        if (SystemClock.uptimeMillis() - this.f48070j >= UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
            m30834H(null);
        }
        return m30831A();
    }

    /* renamed from: h */
    public final void m30835h() {
        if (AbstractC6925S.m30760q() && this.f48067g == null) {
            C7385a c7385a = this.f48066f;
            c7385a.m31259c();
            try {
                if (this.f48067g != null) {
                    c7385a.close();
                    return;
                }
                C1465W4 c1465w4 = new C1465W4(this, 5);
                Context context = this.f48061a;
                ILogger logger = this.f48062b.getLogger();
                this.f48063c.getClass();
                ConnectivityManager m30828C = m30828C(context, logger);
                if (m30828C != null) {
                    if (AbstractC7152a.m31019F(context)) {
                        try {
                            m30828C.registerDefaultNetworkCallback(c1465w4);
                            this.f48067g = c1465w4;
                            this.f48062b.getLogger().mo30505i(EnumC7361t2.DEBUG, "Network callback registered successfully", new Object[0]);
                        } catch (Throwable th) {
                            logger.mo30504f(EnumC7361t2.WARNING, "registerDefaultNetworkCallback failed", th);
                        }
                        c7385a.close();
                    }
                    logger.mo30505i(EnumC7361t2.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                }
                this.f48062b.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to register network callback", new Object[0]);
                c7385a.close();
            } catch (Throwable th2) {
                try {
                    c7385a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public final EnumC6853S m30836i() {
        if (this.f48068h != null) {
            NetworkCapabilities networkCapabilities = this.f48068h;
            if (networkCapabilities != null) {
                boolean hasCapability = networkCapabilities.hasCapability(12);
                this.f48063c.getClass();
                if (hasCapability && networkCapabilities.hasCapability(16)) {
                    for (int i : f48059p) {
                        if (networkCapabilities.hasTransport(i)) {
                            return EnumC6853S.CONNECTED;
                        }
                    }
                }
            }
            return EnumC6853S.DISCONNECTED;
        }
        ConnectivityManager m30828C = m30828C(this.f48061a, this.f48062b.getLogger());
        if (m30828C == null) {
            return EnumC6853S.UNKNOWN;
        }
        Context context = this.f48061a;
        ILogger logger = this.f48062b.getLogger();
        if (!AbstractC7152a.m31019F(context)) {
            logger.mo30505i(EnumC7361t2.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return EnumC6853S.NO_PERMISSION;
        }
        try {
            NetworkInfo activeNetworkInfo = m30828C.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected() ? EnumC6853S.CONNECTED : EnumC6853S.DISCONNECTED;
            }
            logger.mo30505i(EnumC7361t2.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
            return EnumC6853S.DISCONNECTED;
        } catch (Throwable th) {
            logger.mo30504f(EnumC7361t2.WARNING, "Could not retrieve Connection Status", th);
            return EnumC6853S.UNKNOWN;
        }
    }

    @Override // io.sentry.InterfaceC6861U
    /* renamed from: z */
    public final EnumC6853S mo30618z() {
        this.f48064d.getClass();
        if (SystemClock.uptimeMillis() - this.f48070j >= UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
            m30834H(null);
        }
        return m30836i();
    }
}
