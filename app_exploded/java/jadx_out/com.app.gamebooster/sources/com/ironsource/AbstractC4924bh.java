package com.ironsource;

import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;

@InterfaceC3460Jb
/* renamed from: com.ironsource.bh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC4924bh {

    /* renamed from: d */
    public static final a f34563d = new a(null);

    /* renamed from: a */
    private final C4908b1 f34564a;

    /* renamed from: b */
    private final AbstractC3377F0 f34565b;

    /* renamed from: c */
    private final InterfaceC5277rd f34566c;

    /* renamed from: com.ironsource.bh$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC4924bh m21256a(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0) {
            AbstractC10379bz0.m10865q(c4908b1, "adTools");
            AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
            return abstractC3377F0.m18272u() ? new C3487L2(c4908b1, abstractC3377F0) : new C3767ad(c4908b1, abstractC3377F0);
        }

        private a() {
        }
    }

    /* renamed from: com.ironsource.bh$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f34567a;

        static {
            int[] iArr = new int[IronSource.EnumC5137a.values().length];
            try {
                iArr[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34567a = iArr;
        }
    }

    /* renamed from: com.ironsource.bh$c */
    public static final class c implements InterfaceC5277rd {
    }

    public AbstractC4924bh(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0) {
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        this.f34564a = c4908b1;
        this.f34565b = abstractC3377F0;
        this.f34566c = new c();
    }

    /* renamed from: b */
    private final InterfaceC3641Td m21253b() {
        int i = b.f34567a[this.f34565b.mo17624b().m21756a().ordinal()];
        if (i == 1) {
            return C4957dc.f34873x.m21537d().mo20249E();
        }
        if (i == 2) {
            return C4957dc.f34873x.m21537d().mo20252J();
        }
        IronLog.INTERNAL.warning(C5413x0.m24624a(this.f34564a, "Unable to reset preloaded instance", (String) null, 2, (Object) null));
        return null;
    }

    /* renamed from: a */
    public InterfaceC5277rd mo18926a() {
        return this.f34566c;
    }

    /* renamed from: a */
    public abstract void mo18927a(InterfaceC3340D interfaceC3340D, InterfaceC4943ch interfaceC4943ch);

    /* renamed from: c */
    public final void m21255c() {
        InterfaceC3641Td m21253b = m21253b();
        if (m21253b == null) {
            return;
        }
        m21253b.mo19630a(this.f34565b.mo17624b().m21759c(), false);
    }

    /* renamed from: a */
    public static /* synthetic */ C4962dh m21251a(AbstractC4924bh abstractC4924bh, List list, Map map, C3361E2 c3361e2, InterfaceC3340D interfaceC3340D, AbstractC3286A abstractC3286A, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAdInstanceWaterfall");
        }
        if ((i & 16) != 0) {
            abstractC3286A = null;
        }
        return abstractC4924bh.m21254a(list, map, c3361e2, interfaceC3340D, abstractC3286A);
    }

    /* renamed from: a */
    public final C4962dh m21254a(List<? extends C3415H2> list, Map<String, C3412H> map, C3361E2 c3361e2, InterfaceC3340D interfaceC3340D, AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(list, "waterfallItems");
        AbstractC10379bz0.m10865q(map, "adInstancePayloads");
        AbstractC10379bz0.m10865q(c3361e2, "auctionData");
        AbstractC10379bz0.m10865q(interfaceC3340D, "adInstanceFactory");
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f34564a, AbstractC9327Mm1.m4805l(list.size(), "waterfall.size() = "), (String) null, 2, (Object) null));
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C3415H2 c3415h2 = list.get(i);
            if (!z && abstractC3286A != null && AbstractC10379bz0.m10859k(abstractC3286A.m17555p(), c3415h2.m18508c())) {
                abstractC3286A.m17535a(c3415h2);
                arrayList.add(abstractC3286A);
                z = true;
            } else {
                AbstractC3286A m21250a = m21250a(c3415h2, c3361e2, interfaceC3340D, map.get(c3415h2.m18508c()));
                if (m21250a != null && m21250a.m17547g() != null) {
                    arrayList.add(m21250a);
                }
            }
        }
        if (abstractC3286A != null && !z) {
            m21255c();
        }
        C4962dh c4962dh = new C4962dh(arrayList);
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f34564a, AbstractC8323vk.m35202m("updateWaterfall() - next waterfall is ", c4962dh.m21553d()), (String) null, 2, (Object) null));
        return c4962dh;
    }

    /* renamed from: a */
    private final AbstractC3286A m21250a(C3415H2 c3415h2, C3361E2 c3361e2, InterfaceC3340D interfaceC3340D, C3412H c3412h) {
        AbstractC3377F0 abstractC3377F0 = this.f34565b;
        String m18508c = c3415h2.m18508c();
        AbstractC10379bz0.m10864p(m18508c, "getInstanceName(...)");
        NetworkSettings m18251a = abstractC3377F0.m18251a(m18508c);
        if (m18251a == null) {
            String m18508c2 = c3415h2.m18508c();
            AbstractC10379bz0.m10864p(m18508c2, "getInstanceName(...)");
            m21252a("Could not find matching provider settings for auction response item", m18508c2);
            return null;
        }
        if (c3412h == null) {
            String m18508c3 = c3415h2.m18508c();
            AbstractC10379bz0.m10864p(m18508c3, "getInstanceName(...)");
            m21252a("Could not find matching adInstancePayload for auction response item", m18508c3);
            return null;
        }
        C5141c.m22536c().m22553b(m18251a, this.f34565b.mo17624b().m21756a(), this.f34565b.mo17624b().m21758b());
        int m24639g = this.f34564a.m24639g();
        AbstractC3377F0 abstractC3377F02 = this.f34565b;
        return interfaceC3340D.mo11146a(new C3304B(abstractC3377F02, m18251a, c3361e2, new C5082k1(m18251a, abstractC3377F02.mo17625b(m18251a), this.f34565b.mo17624b().m21756a()), c3415h2, m24639g, false, 64, null), c3412h);
    }

    /* renamed from: a */
    private final void m21252a(String str, String str2) {
        String m35212w = AbstractC8323vk.m35212w(str, " - item = ", str2);
        IronLog.INTERNAL.error(C5413x0.m24624a(this.f34564a, m35212w, (String) null, 2, (Object) null));
        this.f34564a.m24638f().m19313h().m18479i(m35212w);
    }
}
