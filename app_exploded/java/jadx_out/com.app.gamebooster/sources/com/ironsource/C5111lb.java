package com.ironsource;

import com.ironsource.InterfaceC3363E4;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.lb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5111lb {

    /* renamed from: a */
    public static final C5111lb f35501a = new C5111lb();

    /* renamed from: com.ironsource.lb$a */
    public static final class a {

        /* renamed from: a */
        private final boolean f35502a;

        /* renamed from: b */
        private final long f35503b;

        /* renamed from: c */
        private final long f35504c;

        public a(boolean z, long j, long j2) {
            this.f35502a = z;
            this.f35503b = j;
            this.f35504c = j2;
        }

        /* renamed from: a */
        public final boolean m22266a() {
            return this.f35502a;
        }

        /* renamed from: b */
        public final long m22267b() {
            return this.f35503b;
        }

        /* renamed from: c */
        public final long m22268c() {
            return this.f35504c;
        }

        /* renamed from: d */
        public final long m22269d() {
            return this.f35503b;
        }

        /* renamed from: e */
        public final long m22270e() {
            return this.f35504c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f35502a == aVar.f35502a && this.f35503b == aVar.f35503b && this.f35504c == aVar.f35504c;
        }

        /* renamed from: f */
        public final boolean m22271f() {
            return this.f35502a;
        }

        public int hashCode() {
            return Long.hashCode(this.f35504c) + AbstractC9327Mm1.m4799f(Boolean.hashCode(this.f35502a) * 31, 31, this.f35503b);
        }

        public String toString() {
            return "BannerStrategyConfig(isAutoRefreshEnabled=" + this.f35502a + ", refreshInterval=" + this.f35503b + ", visibilityCheckerInterval=" + this.f35504c + ")";
        }

        /* renamed from: a */
        public final a m22265a(boolean z, long j, long j2) {
            return new a(z, j, j2);
        }

        /* renamed from: a */
        public static /* synthetic */ a m22264a(a aVar, boolean z, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = aVar.f35502a;
            }
            if ((i & 2) != 0) {
                j = aVar.f35503b;
            }
            if ((i & 4) != 0) {
                j2 = aVar.f35504c;
            }
            return aVar.m22265a(z, j, j2);
        }
    }

    private C5111lb() {
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC3602Ra m22262a(C5111lb c5111lb, C5413x0 c5413x0, C5191n3 c5191n3, a aVar, InterfaceC3620Sa interfaceC3620Sa, InterfaceC4967e3 interfaceC4967e3, InterfaceC3363E4 interfaceC3363E4, int i, Object obj) {
        if ((i & 32) != 0) {
            interfaceC3363E4 = new InterfaceC3363E4.a();
        }
        return c5111lb.m22263a(c5413x0, c5191n3, aVar, interfaceC3620Sa, interfaceC4967e3, interfaceC3363E4);
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public final InterfaceC3602Ra m22263a(C5413x0 c5413x0, C5191n3 c5191n3, a aVar, InterfaceC3620Sa interfaceC3620Sa, InterfaceC4967e3 interfaceC4967e3, InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5191n3, "bannerContainer");
        AbstractC10379bz0.m10865q(aVar, "config");
        AbstractC10379bz0.m10865q(interfaceC3620Sa, "strategyListener");
        AbstractC10379bz0.m10865q(interfaceC4967e3, "bannerAdUnitFactory");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "timeProvider");
        IronLog.INTERNAL.verbose("Creating banner strategy, isAutoRefreshEnabled: " + aVar.m22271f() + ", refreshInterval: " + aVar.m22269d());
        if (aVar.m22271f()) {
            return new C3674Va(c5413x0, c5191n3, aVar.m22269d(), aVar.m22270e(), interfaceC3620Sa, interfaceC4967e3, null, interfaceC3363E4, C4957dc.f34873x.m21537d().mo20259h().mo18066H(), 64, null);
        }
        C4997fb c4997fb = new C4997fb(c5413x0, c5191n3, interfaceC4967e3);
        c4997fb.mo19488a(interfaceC3620Sa);
        return c4997fb;
    }
}
