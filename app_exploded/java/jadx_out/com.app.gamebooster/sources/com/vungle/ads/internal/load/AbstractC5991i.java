package com.vungle.ads.internal.load;

import android.content.Context;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.AssetWriteError;
import com.vungle.ads.OmSdkJsError;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6143n2;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.EnumC6255s0;
import com.vungle.ads.internal.downloader.C5878i;
import com.vungle.ads.internal.downloader.C5881l;
import com.vungle.ads.internal.downloader.C5890u;
import com.vungle.ads.internal.downloader.EnumC5880k;
import com.vungle.ads.internal.downloader.InterfaceC5883n;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.model.C6010b;
import com.vungle.ads.internal.model.C6050i;
import com.vungle.ads.internal.model.C6059j3;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.network.C6171p;
import com.vungle.ads.internal.network.C6173r;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.C6188c;
import com.vungle.ads.internal.presenter.AbstractC6225k0;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.AbstractC6286j;
import com.vungle.ads.internal.task.C6294r;
import com.vungle.ads.internal.task.InterfaceC6283g;
import com.vungle.ads.internal.util.AbstractC6357p;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import com.vungle.ads.internal.util.InterfaceC6356o;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC8432xM;
import p000.OM0;
import p000.Zn2;

/* renamed from: com.vungle.ads.internal.load.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC5991i {

    /* renamed from: A */
    public long f41900A;

    /* renamed from: a */
    public final Context f41901a;

    /* renamed from: b */
    public final VungleApiClient f41902b;

    /* renamed from: c */
    public final InterfaceC5931a f41903c;

    /* renamed from: d */
    public final C6188c f41904d;

    /* renamed from: e */
    public final InterfaceC5883n f41905e;

    /* renamed from: f */
    public final PathProvider f41906f;

    /* renamed from: g */
    public final C5984b f41907g;

    /* renamed from: h */
    public final Lazy f41908h;

    /* renamed from: i */
    public final AtomicLong f41909i;

    /* renamed from: j */
    public final AtomicLong f41910j;

    /* renamed from: k */
    public InterfaceC5983a f41911k;

    /* renamed from: l */
    public final AtomicBoolean f41912l;

    /* renamed from: m */
    public AtomicBoolean f41913m;

    /* renamed from: n */
    public AtomicBoolean f41914n;

    /* renamed from: o */
    public final ArrayList f41915o;

    /* renamed from: p */
    public C6071m0 f41916p;

    /* renamed from: q */
    public AtomicBoolean f41917q;

    /* renamed from: r */
    public AtomicBoolean f41918r;

    /* renamed from: s */
    public final C6143n2 f41919s;

    /* renamed from: t */
    public C6003m2 f41920t;

    /* renamed from: u */
    public C6003m2 f41921u;

    /* renamed from: v */
    public C6143n2 f41922v;

    /* renamed from: w */
    public C6143n2 f41923w;

    /* renamed from: x */
    public C6143n2 f41924x;

    /* renamed from: y */
    public C6143n2 f41925y;

    /* renamed from: z */
    public C6362u f41926z;

    public AbstractC5991i(Context context, VungleApiClient vungleApiClient, C5934d c5934d, C6188c c6188c, InterfaceC5883n interfaceC5883n, PathProvider pathProvider, C5984b c5984b) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(vungleApiClient, "vungleApiClient");
        AbstractC10379bz0.m10865q(c5934d, "sdkExecutors");
        AbstractC10379bz0.m10865q(c6188c, "omInjector");
        AbstractC10379bz0.m10865q(interfaceC5883n, "downloader");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        AbstractC10379bz0.m10865q(c5984b, "adRequest");
        this.f41901a = context;
        this.f41902b = vungleApiClient;
        this.f41903c = c5934d;
        this.f41904d = c6188c;
        this.f41905e = interfaceC5883n;
        this.f41906f = pathProvider;
        this.f41907g = c5984b;
        this.f41908h = AbstractC13019s81.m34079V(OM0.f10861a, new C5990h(context));
        this.f41909i = new AtomicLong(0L);
        this.f41910j = new AtomicLong(0L);
        this.f41912l = new AtomicBoolean(false);
        this.f41913m = new AtomicBoolean(false);
        this.f41914n = new AtomicBoolean(false);
        this.f41915o = new ArrayList();
        this.f41917q = new AtomicBoolean(true);
        this.f41918r = new AtomicBoolean(true);
        this.f41919s = new C6143n2(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_RESPONSE_DURATION_MS);
        this.f41920t = new C6003m2(Sdk.SDKMetric.SDKMetricType.ASSET_FILE_SIZE);
        this.f41921u = new C6003m2(Sdk.SDKMetric.SDKMetricType.TEMPLATE_HTML_SIZE);
        this.f41922v = new C6143n2(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_DURATION_MS);
        this.f41923w = new C6143n2(Sdk.SDKMetric.SDKMetricType.AD_REQUIRED_DOWNLOAD_DURATION_MS);
        this.f41924x = new C6143n2(Sdk.SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS);
        this.f41925y = new C6143n2(Sdk.SDKMetric.SDKMetricType.AD_PRELOAD_TO_READY_DURATION_MS);
    }

    /* renamed from: i */
    public static final void m27843i(AbstractC5991i abstractC5991i) {
        AbstractC10379bz0.m10865q(abstractC5991i, "this$0");
        abstractC5991i.f41919s.mo28077e();
        abstractC5991i.mo27859k();
    }

    /* renamed from: h */
    public final VungleApiClient m27856h() {
        return this.f41902b;
    }

    /* renamed from: i */
    public abstract void mo27857i();

    /* renamed from: j */
    public final void m27858j() {
        C6071m0 c6071m0 = this.f41916p;
        if (c6071m0 == null || this.f41914n.get() || !this.f41913m.compareAndSet(false, true)) {
            return;
        }
        if (c6071m0.m27939E()) {
            this.f41925y.mo28077e();
            String valueOf = String.valueOf(c6071m0.m27963p());
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("BaseAdLoader", "start preloading");
            long currentTimeMillis = System.currentTimeMillis() - this.f41900A;
            ReentrantLock reentrantLock = AbstractC6225k0.f42425a;
            AbstractC6225k0.m28251a(this.f41901a, c6071m0, this.f41907g.m27828d(), valueOf, c6071m0.m27968u(), new C5988f(this, c6071m0), Long.valueOf(currentTimeMillis));
        } else {
            mo27857i();
            InterfaceC5983a interfaceC5983a = this.f41911k;
            if (interfaceC5983a != null) {
                interfaceC5983a.onSuccess(c6071m0);
            }
        }
        ((C6294r) ((InterfaceC6283g) AbstractC13019s81.m34079V(OM0.f10861a, new C5989g(this.f41901a)).getValue())).m28388a(AbstractC6286j.m28384a());
    }

    /* renamed from: k */
    public abstract void mo27859k();

    /* renamed from: a */
    public static final void m27834a(AbstractC5991i abstractC5991i, C5984b c5984b) {
        abstractC5991i.getClass();
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("BaseAdLoader", "All download completed " + c5984b);
        C6071m0 c6071m0 = abstractC5991i.f41916p;
        if (c6071m0 != null) {
            c6071m0.f42088f = true;
        }
        abstractC5991i.m27858j();
        abstractC5991i.f41922v.mo28076d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.m27564a(analyticsClient, abstractC5991i.f41922v, abstractC5991i.f41926z, 4);
        abstractC5991i.f41924x.mo28076d();
        AnalyticsClient.m27564a(analyticsClient, abstractC5991i.f41924x, abstractC5991i.f41926z, 4);
    }

    /* renamed from: h */
    public static final void m27842h(AbstractC5991i abstractC5991i) {
        abstractC5991i.f41923w.mo28076d();
        AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, abstractC5991i.f41923w, abstractC5991i.f41926z, 4);
        abstractC5991i.m27858j();
    }

    /* renamed from: b */
    public final C5984b m27850b() {
        return this.f41907g;
    }

    /* renamed from: c */
    public final C6071m0 m27851c() {
        return this.f41916p;
    }

    /* renamed from: d */
    public final Context m27852d() {
        return this.f41901a;
    }

    /* renamed from: e */
    public final C6362u m27853e() {
        return this.f41926z;
    }

    /* renamed from: f */
    public final PathProvider m27854f() {
        return this.f41906f;
    }

    /* renamed from: g */
    public final InterfaceC5931a m27855g() {
        return this.f41903c;
    }

    /* renamed from: a */
    public static final boolean m27835a(AbstractC5991i abstractC5991i, C6010b c6010b, C6071m0 c6071m0) {
        abstractC5991i.getClass();
        if (c6071m0 != null && c6010b.m27879e() && c6010b.f41948c.length() != 0) {
            File file = new File(c6010b.f41948c);
            if (file.exists() && file.length() == c6010b.f41951f) {
                File m28493b = abstractC5991i.f41906f.m28493b(c6071m0.m27955h());
                if (m28493b != null && m28493b.isDirectory()) {
                    InterfaceC6356o interfaceC6356o = AbstractC6357p.f42772a;
                    return true;
                }
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28588b("BaseAdLoader", "Unable to access Destination Directory");
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m27849a(C6362u c6362u) {
        this.f41926z = c6362u;
    }

    /* renamed from: a */
    public final void m27847a(InterfaceC5983a interfaceC5983a) {
        AbstractC10379bz0.m10865q(interfaceC5983a, "adLoaderCallback");
        this.f41911k = interfaceC5983a;
        this.f41900A = System.currentTimeMillis();
        ((C5934d) this.f41903c).m27772b().execute(new Zn2(this, 26));
    }

    /* renamed from: a */
    public final void m27845a() {
        this.f41912l.set(true);
        ((C5878i) this.f41905e).m27657a();
    }

    /* renamed from: a */
    public final void m27846a(VungleError vungleError) {
        boolean z;
        AbstractC10379bz0.m10865q(vungleError, "error");
        if (this.f41913m.get()) {
            return;
        }
        boolean z2 = true;
        if (this.f41914n.compareAndSet(false, true)) {
            C6071m0 c6071m0 = this.f41916p;
            if (c6071m0 != null && c6071m0.m27972y()) {
                ArrayList arrayList = this.f41915o;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((C6010b) next).m27881g()) {
                        arrayList2.add(next);
                    } else {
                        arrayList3.add(next);
                    }
                }
                ArrayList arrayList4 = arrayList2;
                ArrayList arrayList5 = arrayList3;
                if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        if (((C6010b) it2.next()).m27879e()) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                    Iterator it3 = arrayList5.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        } else if (!((C6010b) it3.next()).m27879e()) {
                            z2 = false;
                            break;
                        }
                    }
                }
                if (z && z2) {
                    this.f41914n.set(false);
                    m27858j();
                    return;
                }
            }
            InterfaceC5983a interfaceC5983a = this.f41911k;
            if (interfaceC5983a != null) {
                interfaceC5983a.onFailure(vungleError);
            }
        }
    }

    /* renamed from: a */
    public final void m27848a(C6071m0 c6071m0, C6003m2 c6003m2) {
        EnumC5880k enumC5880k;
        C6050i m27950c;
        Integer m27908g;
        C6050i m27950c2;
        String m27915n;
        List m27907f;
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        this.f41916p = c6071m0;
        c6071m0.m27936B();
        c6071m0.m27944a(this.f41926z);
        C6362u c6362u = this.f41926z;
        if (c6362u != null) {
            c6362u.m28569d(c6071m0.m27955h());
        }
        C6362u c6362u2 = this.f41926z;
        if (c6362u2 != null) {
            c6362u2.m28567c(c6071m0.m27961n());
        }
        C6362u c6362u3 = this.f41926z;
        if (c6362u3 != null) {
            c6362u3.m28565b(c6071m0.m27959l());
        }
        C6362u c6362u4 = this.f41926z;
        if (c6362u4 != null) {
            c6362u4.m28573f(c6071m0.m27966s());
        }
        C6362u c6362u5 = this.f41926z;
        if (c6362u5 != null) {
            c6362u5.m28577h(c6071m0.m27967t());
        }
        C6362u c6362u6 = this.f41926z;
        if (c6362u6 != null) {
            c6362u6.m28564b(Boolean.valueOf(c6071m0.m27949b()));
        }
        C6362u c6362u7 = this.f41926z;
        if (c6362u7 != null) {
            c6362u7.m28561a(Boolean.valueOf(c6071m0.m27970w()));
        }
        C6362u c6362u8 = this.f41926z;
        if (c6362u8 != null) {
            c6362u8.m28571e(c6071m0.m27962o());
        }
        this.f41919s.mo28076d();
        AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, this.f41919s, this.f41926z, 4);
        C6059j3 m27953f = c6071m0.m27953f();
        if (m27953f != null) {
            ConfigManager.INSTANCE.m27612a(this.f41901a, m27953f, EnumC6255s0.AD_RESPONSE, c6003m2);
        }
        VungleError mo27844a = mo27844a(c6071m0);
        if (mo27844a != null) {
            m27846a(mo27844a.setLogEntry$vungle_ads_release(this.f41926z).logError$vungle_ads_release());
            return;
        }
        File m28493b = this.f41906f.m28493b(c6071m0.m27955h());
        if (m28493b != null && m28493b.isDirectory() && m28493b.exists()) {
            C6071m0 c6071m02 = this.f41916p;
            if (c6071m02 != null && c6071m02.m27973z()) {
                try {
                    this.f41904d.m28179b();
                    this.f41904d.m28178a(this.f41906f.getVmDir());
                } catch (Exception e) {
                    boolean z = AbstractC6364w.f42790a;
                    StringBuilder m17298a = AbstractC3251l.m17298a("Failed to inject OMSDK: ");
                    m17298a.append(e.getMessage());
                    AbstractC6363v.m28588b("BaseAdLoader", m17298a.toString());
                    Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED;
                    StringBuilder m17298a2 = AbstractC3251l.m17298a("Failed to inject OMSDK: ");
                    m17298a2.append(e.getMessage());
                    new OmSdkJsError(reason, m17298a2.toString()).setLogEntry$vungle_ads_release(this.f41926z).logErrorNoReturnValue$vungle_ads_release();
                }
            }
            Lazy m34079V = AbstractC13019s81.m34079V(OM0.f10861a, new C5987e(this.f41901a));
            C6050i m27950c3 = c6071m0.m27950c();
            if (m27950c3 != null && (m27907f = m27950c3.m27907f()) != null) {
                Iterator it = m27907f.iterator();
                while (it.hasNext()) {
                    ((C6173r) m34079V.getValue()).m28159a(new C6171p((String) it.next()).m28143b("load_ad").m28138a(this.f41926z).m28142a(), false);
                }
            }
            if (!this.f41915o.isEmpty()) {
                this.f41915o.clear();
            }
            if (!c6071m0.m27972y() && (m27950c2 = c6071m0.m27950c()) != null && (m27915n = m27950c2.m27915n()) != null) {
                ((C5890u) this.f41908h.getValue()).getClass();
                String m27671a = C5890u.m27671a(m27915n);
                if (m27671a != null) {
                    ((C5890u) this.f41908h.getValue()).m27679a(AbstractC13019s81.m34095f0(m27671a));
                }
            }
            this.f41915o.addAll(c6071m0.m27942a(m28493b));
            if (c6071m0.m27963p() != null) {
                ArrayList arrayList = this.f41915o;
                if (arrayList == null || !arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (((C6010b) it2.next()).m27880f()) {
                            break;
                        }
                    }
                }
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_CACHE_HIT;
                C6362u c6362u9 = this.f41926z;
                C6050i m27950c4 = c6071m0.m27950c();
                analyticsClient.m27575c(sDKMetricType, 1L, c6362u9, m27950c4 != null ? m27950c4.m27915n() : null);
            }
            if (this.f41915o.isEmpty()) {
                c6071m0.m27937C();
                this.f41922v.mo28077e();
                this.f41922v.mo28076d();
                AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, this.f41922v, this.f41926z, 4);
                m27858j();
                return;
            }
            this.f41922v.mo28077e();
            this.f41923w.mo28077e();
            this.f41924x.mo28077e();
            this.f41909i.set(this.f41915o.size());
            AtomicLong atomicLong = this.f41910j;
            ArrayList arrayList2 = this.f41915o;
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (((C6010b) next).m27884j()) {
                    arrayList3.add(next);
                }
            }
            atomicLong.set(arrayList3.size());
            C6071m0 c6071m03 = this.f41916p;
            int intValue = (c6071m03 == null || (m27950c = c6071m03.m27950c()) == null || (m27908g = m27950c.m27908g()) == null) ? 0 : m27908g.intValue();
            if (intValue > 5) {
                intValue = 5;
            }
            Iterator it4 = this.f41915o.iterator();
            while (it4.hasNext()) {
                C6010b c6010b = (C6010b) it4.next();
                if (c6010b.f41949d) {
                    enumC5880k = EnumC5880k.CRITICAL;
                } else {
                    enumC5880k = EnumC5880k.HIGHEST;
                }
                C5881l c5881l = new C5881l(enumC5880k, c6010b, this.f41926z, intValue);
                if (c6010b.m27880f()) {
                    c5881l.m27668f();
                    C5985c c5985c = new C5985c(this);
                    String m27877c = c6010b.m27877c();
                    C5890u.m27673a((C5890u) this.f41908h.getValue(), m27877c, c6010b.m27876b(), this.f41926z, new C5986d(this, m27877c, c5985c, c5881l));
                } else {
                    ((C5878i) this.f41905e).m27658a(c5881l, new C5985c(this));
                }
            }
            ArrayList arrayList4 = this.f41915o;
            if (arrayList4 == null || !arrayList4.isEmpty()) {
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    if (((C6010b) it5.next()).m27884j()) {
                        return;
                    }
                }
            }
            m27858j();
            return;
        }
        m27846a(new AssetWriteError(AbstractC8432xM.m35718d(m28493b, "Invalid directory. ")).setLogEntry$vungle_ads_release(this.f41926z).logError$vungle_ads_release());
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x016b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.vungle.ads.VungleError mo27844a(com.vungle.ads.internal.model.C6071m0 r6) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.load.AbstractC5991i.mo27844a(com.vungle.ads.internal.model.m0):com.vungle.ads.VungleError");
    }
}
