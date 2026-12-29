package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.Yd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3731Yd {

    /* renamed from: a */
    private final C4908b1 f30270a;

    /* renamed from: b */
    private final List<C3640Tc> f30271b;

    /* renamed from: c */
    private final AbstractC3377F0 f30272c;

    /* renamed from: d */
    private final IronSource.EnumC5137a f30273d;

    /* renamed from: com.ironsource.Yd$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f30274a;

        static {
            int[] iArr = new int[EnumC12072mN0.values().length];
            try {
                EnumC12072mN0 enumC12072mN0 = EnumC12072mN0.f52440b;
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC12072mN0 enumC12072mN02 = EnumC12072mN0.f52440b;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EnumC12072mN0 enumC12072mN03 = EnumC12072mN0.f52440b;
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                EnumC12072mN0 enumC12072mN04 = EnumC12072mN0.f52440b;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f30274a = iArr;
        }
    }

    /* renamed from: com.ironsource.Yd$b */
    public static final class b extends AbstractRunnableC4983a {

        /* renamed from: c */
        final /* synthetic */ NetworkSettings f30276c;

        /* renamed from: d */
        final /* synthetic */ AdapterBaseInterface f30277d;

        /* renamed from: e */
        final /* synthetic */ AdData f30278e;

        public b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
            this.f30276c = networkSettings;
            this.f30277d = adapterBaseInterface;
            this.f30278e = adData;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            C3731Yd c3731Yd = C3731Yd.this;
            NetworkSettings networkSettings = this.f30276c;
            AdapterBaseInterface adapterBaseInterface = this.f30277d;
            AbstractC10379bz0.m10862n(adapterBaseInterface);
            c3731Yd.m20283a(networkSettings, adapterBaseInterface, this.f30278e);
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20288a(Throwable th) {
            AbstractC10379bz0.m10865q(th, "t");
            C3731Yd.this.f30270a.m24638f().m19313h().m18477g("initProvider - exception while calling networkAdapter.init with " + this.f30276c.getProviderName() + " - " + th);
        }
    }

    public C3731Yd(C4908b1 c4908b1, EnumC12072mN0 enumC12072mN0, List<C3640Tc> list, AbstractC3377F0 abstractC3377F0) {
        AbstractC10379bz0.m10865q(c4908b1, "adUnitTools");
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(list, "providers");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        this.f30270a = c4908b1;
        this.f30271b = list;
        this.f30272c = abstractC3377F0;
        this.f30273d = m20281a(enumC12072mN0);
    }

    /* renamed from: a */
    public final void m20286a() {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f30270a, (String) null, (String) null, 3, (Object) null));
        UUID randomUUID = UUID.randomUUID();
        Iterator<C3640Tc> it = this.f30271b.iterator();
        while (it.hasNext()) {
            NetworkSettings m19800f = it.next().m19800f();
            AdapterBaseInterface m22553b = C5141c.m22536c().m22553b(m19800f, this.f30273d, randomUUID);
            if (m20285a(m19800f, m22553b)) {
                C4904ag.f34521a.m21156b(new b(m19800f, m22553b, this.f30272c.mo18250a(m19800f)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m20283a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
        m20284a("Start initializing provider %s on thread %s", networkSettings);
        adapterBaseInterface.init(adData, ContextProvider.getInstance().getApplicationContext(), null);
        m20284a("Done initializing provider %s on thread %s", networkSettings);
    }

    /* renamed from: a */
    private final void m20284a(String str, NetworkSettings networkSettings) {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f30270a, String.format(str, Arrays.copyOf(new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()}, 2)), (String) null, 2, (Object) null));
    }

    /* renamed from: a */
    private final boolean m20285a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (adapterBaseInterface == null) {
            return false;
        }
        C4908b1 c4908b1 = this.f30270a;
        IronSource.EnumC5137a enumC5137a = this.f30273d;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        AbstractC10379bz0.m10864p(providerInstanceName, "getProviderInstanceName(...)");
        if (c4908b1.m18879a(adapterBaseInterface, enumC5137a, providerInstanceName)) {
            return false;
        }
        return networkSettings.shouldEarlyInit(networkSettings.isBidder(this.f30273d));
    }

    /* renamed from: a */
    private final IronSource.EnumC5137a m20281a(EnumC12072mN0 enumC12072mN0) {
        int i = a.f30274a[enumC12072mN0.ordinal()];
        if (i == 1) {
            return IronSource.EnumC5137a.REWARDED_VIDEO;
        }
        if (i == 2) {
            return IronSource.EnumC5137a.INTERSTITIAL;
        }
        if (i == 3) {
            return IronSource.EnumC5137a.BANNER;
        }
        if (i == 4) {
            return IronSource.EnumC5137a.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
