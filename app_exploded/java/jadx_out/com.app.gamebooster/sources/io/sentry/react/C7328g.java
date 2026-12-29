package io.sentry.react;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.core.app.FrameMetricsAggregator;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.ReactApplicationContext;
import io.sentry.C7245m2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.C6891A0;
import io.sentry.android.core.C6903G0;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.internal.debugmeta.C7213c;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.sentry.react.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7328g {

    /* renamed from: q */
    public static final C7322b f49220q;

    /* renamed from: r */
    public static final C7322b f49221r;

    /* renamed from: s */
    public static final C6926T f49222s;

    /* renamed from: t */
    public static final Charset f49223t;

    /* renamed from: u */
    public static long f49224u;

    /* renamed from: a */
    public final ReactApplicationContext f49225a;

    /* renamed from: b */
    public final PackageInfo f49226b;

    /* renamed from: f */
    public boolean f49230f;

    /* renamed from: m */
    public final RunnableC7022t f49237m;

    /* renamed from: n */
    public C6903G0 f49238n;

    /* renamed from: p */
    public final C6891A0 f49240p;

    /* renamed from: c */
    public FrameMetricsAggregator f49227c = null;

    /* renamed from: d */
    public C6992p f49228d = null;

    /* renamed from: e */
    public String f49229e = null;

    /* renamed from: g */
    public final AtomicReference f49231g = new AtomicReference();

    /* renamed from: h */
    public final AtomicBoolean f49232h = new AtomicBoolean(false);

    /* renamed from: i */
    public boolean f49233i = false;

    /* renamed from: j */
    public String f49234j = null;

    /* renamed from: k */
    public String f49235k = null;

    /* renamed from: l */
    public C7245m2 f49236l = null;

    /* renamed from: o */
    public final long f49239o = 5242880;

    static {
        C7322b c7322b = new C7322b();
        f49220q = c7322b;
        f49221r = c7322b;
        f49222s = new C6926T((ILogger) c7322b);
        f49223t = Charset.forName(Constants.ENCODING);
        f49224u = -1L;
    }

    public C7328g(ReactApplicationContext reactApplicationContext) {
        PackageInfo packageInfo = null;
        try {
            packageInfo = reactApplicationContext.getPackageManager().getPackageInfo(reactApplicationContext.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            f49221r.mo30505i(EnumC7361t2.WARNING, "Error getting package info.", new Object[0]);
        }
        this.f49226b = packageInfo;
        this.f49225a = reactApplicationContext;
        this.f49237m = new RunnableC7022t(this, 16);
        this.f49240p = new C6891A0();
    }

    /* renamed from: a */
    public final String m31238a() {
        if (this.f49233i) {
            return this.f49234j;
        }
        this.f49233i = true;
        ReactApplicationContext reactApplicationContext = this.f49225a;
        C7322b c7322b = f49221r;
        List mo31137h = new C7213c(reactApplicationContext, c7322b).mo31137h();
        if (mo31137h == null) {
            return null;
        }
        Iterator it = mo31137h.iterator();
        while (it.hasNext()) {
            String property = ((Properties) it.next()).getProperty("io.sentry.ProguardUuids");
            this.f49234j = property;
            if (property != null) {
                c7322b.mo30505i(EnumC7361t2.INFO, "Proguard uuid found: " + this.f49234j, new Object[0]);
                return this.f49234j;
            }
        }
        c7322b.mo30505i(EnumC7361t2.WARNING, "No proguard uuid found in debug meta properties file!", new Object[0]);
        return null;
    }
}
