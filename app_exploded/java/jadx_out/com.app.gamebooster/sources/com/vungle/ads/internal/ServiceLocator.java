package com.vungle.ads.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.bidding.C5861g;
import com.vungle.ads.internal.downloader.C5890u;
import com.vungle.ads.internal.downloader.InterfaceC5883n;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.locale.C5999a;
import com.vungle.ads.internal.network.C6173r;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.C6188c;
import com.vungle.ads.internal.omsdk.C6189d;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.task.InterfaceC6280d;
import com.vungle.ads.internal.task.InterfaceC6283g;
import com.vungle.ads.internal.util.C6353l;
import com.vungle.ads.internal.util.PathProvider;
import java.util.HashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0007\bJ!\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/vungle/ads/internal/ServiceLocator;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "serviceClass", "getService", "(Ljava/lang/Class;)Ljava/lang/Object;", "com/vungle/ads/internal/u1", "com/vungle/ads/internal/v1", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ServiceLocator {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile ServiceLocator INSTANCE;

    /* renamed from: d */
    public static final C6297u1 f41613d = new C6297u1();

    /* renamed from: a */
    public final Context f41614a;

    /* renamed from: b */
    public final HashMap f41615b;

    /* renamed from: c */
    public final HashMap f41616c;

    public /* synthetic */ ServiceLocator(Context context, int i) {
        this(context);
    }

    /* renamed from: b */
    public final void m27617b() {
        this.f41615b.put(InterfaceC6280d.class, new C5869d2(this));
        this.f41615b.put(InterfaceC6283g.class, new C5894e2(this));
        this.f41615b.put(VungleApiClient.class, new C5944f2(this));
        this.f41615b.put(InterfaceC6202f.class, new C5948g2(this));
        this.f41615b.put(InterfaceC5931a.class, new C5952h2());
        this.f41615b.put(C6188c.class, new C5956i2(this));
        this.f41615b.put(C6189d.class, new C5974j2());
        this.f41615b.put(FilePreferences.class, new C5978k2(this));
        this.f41615b.put(C5999a.class, new C5982l2());
        this.f41615b.put(C5861g.class, new C6374w1(this));
        this.f41615b.put(PathProvider.class, new C6378x1(this));
        this.f41615b.put(InterfaceC5883n.class, new C6382y1(this));
        this.f41615b.put(C5890u.class, new C6386z1(this));
        this.f41615b.put(C6353l.class, new C5849a2());
        this.f41615b.put(C6269j.class, new C5854b2(this));
        this.f41615b.put(C6173r.class, new C5865c2(this));
    }

    /* renamed from: c */
    public final synchronized boolean m27618c() {
        HashMap hashMap;
        hashMap = this.f41616c;
        for (Class cls : this.f41615b.keySet()) {
            if (cls.isAssignableFrom(C5890u.class)) {
            }
        }
        throw new IllegalArgumentException("Unknown dependency for " + C5890u.class);
        return hashMap.containsKey(cls);
    }

    public final synchronized <T> T getService(Class<T> serviceClass) {
        AbstractC10379bz0.m10865q(serviceClass, "serviceClass");
        return (T) m27616a(serviceClass);
    }

    public ServiceLocator(Context context) {
        Context applicationContext = context.getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "context.applicationContext");
        this.f41614a = applicationContext;
        this.f41615b = new HashMap();
        this.f41616c = new HashMap();
        m27617b();
    }

    /* renamed from: a */
    public final Object m27616a(Class cls) {
        for (Class cls2 : this.f41615b.keySet()) {
            if (cls2.isAssignableFrom(cls)) {
                Object obj = this.f41616c.get(cls2);
                if (obj != null) {
                    return obj;
                }
                AbstractC6370v1 abstractC6370v1 = (AbstractC6370v1) this.f41615b.get(cls2);
                if (abstractC6370v1 != null) {
                    Object mo27626a = abstractC6370v1.mo27626a();
                    if (abstractC6370v1.f42795a) {
                        this.f41616c.put(cls2, mo27626a);
                    }
                    return mo27626a;
                }
                throw new IllegalArgumentException("Unknown class");
            }
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4809p(cls, "Unknown dependency for "));
    }
}
