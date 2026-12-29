package com.vungle.ads.internal.task;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.task.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6294r implements InterfaceC6283g {

    /* renamed from: g */
    public static final Handler f42602g = new Handler(Looper.getMainLooper());

    /* renamed from: h */
    public static final String f42603h = AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ;

    /* renamed from: a */
    public final InterfaceC6280d f42604a;

    /* renamed from: b */
    public final Executor f42605b;

    /* renamed from: c */
    public final InterfaceC6289m f42606c;

    /* renamed from: d */
    public final CopyOnWriteArrayList f42607d;

    /* renamed from: e */
    public final RunnableC6293q f42608e;

    /* renamed from: f */
    public long f42609f;

    public C6294r(InterfaceC6280d interfaceC6280d, C5940j c5940j, C6284h c6284h) {
        AbstractC10379bz0.m10865q(interfaceC6280d, "creator");
        AbstractC10379bz0.m10865q(c5940j, "executor");
        this.f42604a = interfaceC6280d;
        this.f42605b = c5940j;
        this.f42606c = c6284h;
        this.f42609f = Long.MAX_VALUE;
        this.f42607d = new CopyOnWriteArrayList();
        this.f42608e = new RunnableC6293q(new WeakReference(this));
    }

    /* renamed from: a */
    public final synchronized void m28388a(C6281e c6281e) {
        try {
            AbstractC10379bz0.m10865q(c6281e, "jobInfo");
            C6281e m28373a = c6281e.m28373a();
            if (m28373a != null) {
                String m28378d = m28373a.m28378d();
                long m28376b = m28373a.m28376b();
                m28373a.m28381g();
                if (m28373a.m28380f()) {
                    Iterator it = this.f42607d.iterator();
                    while (it.hasNext()) {
                        C6292p c6292p = (C6292p) it.next();
                        C6281e m28386a = c6292p.m28386a();
                        if (AbstractC10379bz0.m10859k(m28386a != null ? m28386a.m28378d() : null, m28378d)) {
                            boolean z = AbstractC6364w.f42790a;
                            String str = f42603h;
                            AbstractC10379bz0.m10864p(str, "TAG");
                            AbstractC6363v.m28583a(str, "replacing pending job with new " + m28378d);
                            this.f42607d.remove(c6292p);
                        }
                    }
                }
                this.f42607d.add(new C6292p(SystemClock.uptimeMillis() + m28376b, m28373a));
                m28387a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public final synchronized void m28387a() {
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            Iterator it = this.f42607d.iterator();
            long j = Long.MAX_VALUE;
            while (it.hasNext()) {
                C6292p c6292p = (C6292p) it.next();
                long j2 = c6292p.f42599a;
                if (uptimeMillis >= j2) {
                    this.f42607d.remove(c6292p);
                    C6281e c6281e = c6292p.f42600b;
                    if (c6281e != null) {
                        this.f42605b.execute(new C6282f(c6281e, this.f42604a, this, this.f42606c));
                    }
                } else {
                    j = Math.min(j, j2);
                }
            }
            if (j != Long.MAX_VALUE && j != this.f42609f) {
                Handler handler = f42602g;
                handler.removeCallbacks(this.f42608e);
                handler.postAtTime(this.f42608e, f42603h, j);
            }
            this.f42609f = j;
        } catch (Throwable th) {
            throw th;
        }
    }
}
