package com.ironsource;

import com.ironsource.C3503M0;
import com.ironsource.C3751Zf;
import com.ironsource.C5111lb;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3473K6;
import com.ironsource.lifecycle.C5120b;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.x0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5413x0 extends C3478Kb {

    /* renamed from: a */
    private final IronSource.EnumC5137a f38188a;

    /* renamed from: b */
    private final C3751Zf.b f38189b;

    /* renamed from: c */
    private final C3562P5 f38190c;

    /* renamed from: d */
    private final InterfaceC3726Y8 f38191d;

    /* renamed from: e */
    private final long f38192e;

    /* renamed from: com.ironsource.x0$a */
    public static final class a {

        /* renamed from: a */
        public static final a f38193a = new a();

        private a() {
        }

        /* renamed from: a */
        public static final C5413x0 m24640a(IronSource.EnumC5137a enumC5137a, C3503M0.b bVar) {
            AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
            AbstractC10379bz0.m10865q(bVar, "level");
            return new C5413x0(enumC5137a, bVar);
        }
    }

    public C5413x0(IronSource.EnumC5137a enumC5137a, C3503M0.b bVar) {
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(bVar, "level");
        this.f38191d = C4957dc.f34873x.m21537d().mo20257f();
        this.f38192e = TimeUnit.HOURS.toMillis(1L);
        this.f38188a = enumC5137a;
        this.f38190c = new C3562P5(enumC5137a, bVar, null, null, 12, null);
        C3751Zf.b m20371b = C3751Zf.m20371b(enumC5137a);
        AbstractC10379bz0.m10864p(m20371b, "createLogFactory(...)");
        this.f38189b = m20371b;
    }

    /* renamed from: a */
    public static /* synthetic */ String m24624a(C5413x0 c5413x0, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return c5413x0.m24628a(str, str2);
    }

    /* renamed from: b */
    public final String m24632b(String str) {
        return m24624a(this, str, (String) null, 2, (Object) null);
    }

    /* renamed from: c */
    public final C5120b m24634c() {
        C5120b m22366d = C5120b.m22366d();
        AbstractC10379bz0.m10864p(m22366d, "getInstance(...)");
        return m22366d;
    }

    /* renamed from: d */
    public final String m24636d() {
        return m24624a(this, (String) null, (String) null, 3, (Object) null);
    }

    /* renamed from: e */
    public final IronSource.EnumC5137a m24637e() {
        return this.f38188a;
    }

    /* renamed from: f */
    public final C3562P5 m24638f() {
        return this.f38190c;
    }

    /* renamed from: g */
    public final int m24639g() {
        return C4957dc.f34873x.m21537d().mo20265s().mo21297a(this.f38188a);
    }

    /* renamed from: a */
    public final String m24628a(String str, String str2) {
        String m20377a = this.f38189b.m20377a(str, str2);
        AbstractC10379bz0.m10864p(m20377a, "createLogMessage(...)");
        return m20377a;
    }

    @InterfaceC3460Jb
    /* renamed from: b */
    public final InterfaceC3473K6.a m24631b(EnumC12072mN0 enumC12072mN0, String str) {
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(str, "adUnitId");
        C5133mb mo18648a = this.f38191d.mo18648a();
        if (mo18648a != null) {
            return mo18648a.m22426b(enumC12072mN0, str);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    /* renamed from: c */
    public final C3336Cd m24633c(String str) {
        AbstractC10379bz0.m10865q(str, "placementName");
        C5133mb mo18648a = this.f38191d.mo18648a();
        if (mo18648a == null) {
            throw new IllegalStateException("Error getting sdk configurations");
        }
        C3336Cd m22427c = mo18648a.m22427c(EnumC12072mN0.f52443e, str);
        if (m22427c != null) {
            return m22427c;
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    /* renamed from: d */
    public final C5111lb.a m24635d(String str) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        C5133mb mo18648a = this.f38191d.mo18648a();
        if (mo18648a != null) {
            return mo18648a.m22421a(str);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    /* renamed from: a */
    public final C3336Cd m24625a(String str) {
        AbstractC10379bz0.m10865q(str, "placementName");
        C5133mb mo18648a = this.f38191d.mo18648a();
        if (mo18648a != null) {
            C3336Cd m22427c = mo18648a.m22427c(EnumC12072mN0.f52440b, str);
            if (m22427c != null) {
                return m22427c;
            }
            throw new IllegalStateException("Error getting placement");
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    /* renamed from: b */
    public final long m24630b(EnumC12072mN0 enumC12072mN0) {
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        C5133mb mo18648a = this.f38191d.mo18648a();
        return mo18648a != null ? mo18648a.m22424b(enumC12072mN0) : this.f38192e;
    }

    public C5413x0(C5413x0 c5413x0, C3503M0.b bVar) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(bVar, "level");
        this.f38191d = C4957dc.f34873x.m21537d().mo20257f();
        this.f38192e = TimeUnit.HOURS.toMillis(1L);
        IronSource.EnumC5137a enumC5137a = c5413x0.f38188a;
        this.f38188a = enumC5137a;
        this.f38189b = c5413x0.f38189b;
        this.f38190c = new C3562P5(enumC5137a, bVar, c5413x0.f38190c.m19308c(), null, 8, null);
    }

    /* renamed from: a */
    public final C3336Cd m24626a(EnumC12072mN0 enumC12072mN0, String str) {
        C5133mb mo18648a;
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        if (str == null || (mo18648a = this.f38191d.mo18648a()) == null) {
            return null;
        }
        return mo18648a.m22427c(enumC12072mN0, str);
    }

    /* renamed from: a */
    public final void m24629a(Map<String, Object> map, ISBannerSize iSBannerSize) {
        AbstractC10379bz0.m10865q(map, "data");
        AbstractC10379bz0.m10865q(iSBannerSize, "size");
        C5166j.m22794a(map, iSBannerSize);
    }

    /* renamed from: a */
    public final ISBannerSize m24627a(LevelPlayAdSize levelPlayAdSize) {
        AbstractC10379bz0.m10865q(levelPlayAdSize, C5126m4.i.f35945R);
        return new C5356u0().m24335b(levelPlayAdSize);
    }
}
