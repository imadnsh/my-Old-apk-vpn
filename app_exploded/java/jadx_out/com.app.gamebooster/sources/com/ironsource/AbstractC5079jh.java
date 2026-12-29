package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.jh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC5079jh {

    /* renamed from: c */
    public static final a f35345c = new a(null);

    /* renamed from: a */
    private final C5413x0 f35346a;

    /* renamed from: b */
    private final InterfaceC5277rd f35347b;

    /* renamed from: com.ironsource.jh$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC5079jh m22131a(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, InterfaceC5277rd interfaceC5277rd, C4962dh c4962dh, AbstractC3394G abstractC3394G) {
            AbstractC10379bz0.m10865q(c4908b1, "adTools");
            AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
            AbstractC10379bz0.m10865q(interfaceC5277rd, "outcomeReporter");
            AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
            AbstractC10379bz0.m10865q(abstractC3394G, "adInstanceLoadStrategy");
            return abstractC3377F0.m18269r() ? new C3572Pf(c4908b1, interfaceC5277rd, c4962dh, abstractC3394G) : new C3722Y4(c4908b1, interfaceC5277rd, c4962dh);
        }

        private a() {
        }
    }

    public AbstractC5079jh(C5413x0 c5413x0, InterfaceC5277rd interfaceC5277rd) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(interfaceC5277rd, "outcomeReporter");
        this.f35346a = c5413x0;
        this.f35347b = interfaceC5277rd;
    }

    /* renamed from: b */
    private final void m22128b(AbstractC3286A abstractC3286A, List<? extends AbstractC3286A> list) {
        for (AbstractC3286A abstractC3286A2 : list) {
            if (abstractC3286A2 == abstractC3286A) {
                abstractC3286A.m17539a(true);
                return;
            } else {
                abstractC3286A2.m17539a(false);
                IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f35346a, AbstractC0804Lz.m4593j(abstractC3286A2.m17556q(), " - not ready to show"), (String) null, 2, (Object) null));
            }
        }
    }

    /* renamed from: a */
    public abstract void mo19362a();

    /* renamed from: a */
    public abstract void mo19363a(AbstractC3286A abstractC3286A);

    /* renamed from: a */
    public final void m22130a(AbstractC3286A abstractC3286A, List<? extends AbstractC3286A> list) {
        AbstractC10379bz0.m10865q(abstractC3286A, "instanceToShow");
        AbstractC10379bz0.m10865q(list, "orderedInstances");
        m22128b(abstractC3286A, list);
        mo19365c(abstractC3286A);
    }

    /* renamed from: b */
    public abstract void mo19364b(AbstractC3286A abstractC3286A);

    /* renamed from: c */
    public abstract void mo19365c(AbstractC3286A abstractC3286A);

    /* renamed from: a */
    public final void m22129a(AbstractC3286A abstractC3286A, String str, C3387Fa c3387Fa) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        AbstractC10379bz0.m10865q(c3387Fa, "publisherDataHolder");
        this.f35347b.mo23584a(abstractC3286A, str, c3387Fa);
    }
}
