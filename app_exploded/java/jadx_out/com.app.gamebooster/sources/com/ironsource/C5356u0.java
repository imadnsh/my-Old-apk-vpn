package com.ironsource;

import android.content.Context;
import com.ironsource.C3503M0;
import com.ironsource.C3751Zf;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.C5172m;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC6490eM;
import p000.C10987fk0;

/* renamed from: com.ironsource.u0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5356u0 extends C3478Kb {

    /* renamed from: a */
    private final C3562P5 f37952a;

    /* renamed from: b */
    private final C3751Zf.b f37953b;

    /* renamed from: c */
    private final InterfaceC3726Y8 f37954c;

    public C5356u0() {
        IronSource.EnumC5137a enumC5137a = IronSource.EnumC5137a.BANNER;
        this.f37952a = new C3562P5(enumC5137a, C3503M0.b.MEDIATION, null, null, 12, null);
        C3751Zf.b m20371b = C3751Zf.m20371b(enumC5137a);
        AbstractC10379bz0.m10864p(m20371b, "createLogFactory(...)");
        this.f37953b = m20371b;
        this.f37954c = C4957dc.f34873x.m21537d().mo20257f();
    }

    /* renamed from: a */
    private final ISBannerSize m24329a(LevelPlayAdSize levelPlayAdSize) {
        LevelPlayAdSize levelPlayAdSize2 = levelPlayAdSize.f41400e;
        if (levelPlayAdSize2 == null) {
            levelPlayAdSize2 = LevelPlayAdSize.BANNER;
        }
        ISBannerSize m24335b = m24335b(levelPlayAdSize2);
        m24335b.setAdaptive(true);
        C5172m.f36459a.m22834a(m24335b, new C5089k8(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight()));
        return m24335b;
    }

    /* renamed from: d */
    private final Float m24332d() {
        C5133mb mo18648a = this.f37954c.mo18648a();
        Float valueOf = mo18648a != null ? Float.valueOf(mo18648a.m22435k()) : null;
        if (valueOf != null) {
            return valueOf;
        }
        this.f37952a.m19313h().m18476f("MaxScreenSizePercentageForBannerHeight is null: Error getting sdk configurations");
        return null;
    }

    /* renamed from: b */
    public final ISBannerSize m24335b(LevelPlayAdSize levelPlayAdSize) {
        AbstractC10379bz0.m10865q(levelPlayAdSize, "size");
        boolean z = levelPlayAdSize.f41399d;
        if (z) {
            return m24329a(levelPlayAdSize);
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return m24331c(levelPlayAdSize);
    }

    /* renamed from: c */
    public final List<LevelPlayAdSize> m24337c() {
        C5133mb mo18648a = this.f37954c.mo18648a();
        if (mo18648a != null) {
            return mo18648a.m22434j();
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    /* renamed from: c */
    private final ISBannerSize m24331c(LevelPlayAdSize levelPlayAdSize) {
        if (AbstractC10379bz0.m10859k(levelPlayAdSize, LevelPlayAdSize.LARGE)) {
            return new ISBannerSize(C5166j.f36413b, levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        }
        if (AbstractC10379bz0.m10859k(levelPlayAdSize, LevelPlayAdSize.MEDIUM_RECTANGLE)) {
            return new ISBannerSize(C5166j.f36414c, levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        }
        if (AbstractC10379bz0.m10859k(levelPlayAdSize, LevelPlayAdSize.LEADERBOARD)) {
            return new ISBannerSize(C5166j.f36416e, 0, 0);
        }
        if (levelPlayAdSize.equals(AbstractC6490eM.m29094w(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight()))) {
            return new ISBannerSize(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        }
        return new ISBannerSize("BANNER", levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
    }

    /* renamed from: b */
    public final Integer m24336b(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        Float m24332d = m24332d();
        if (m24332d != null) {
            return Integer.valueOf(C10987fk0.m29576l0(m24332d.floatValue() * C5231p5.f36989a.m23395a(context)));
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ String m24330a(C5356u0 c5356u0, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return c5356u0.m24334a(str, str2);
    }

    /* renamed from: a */
    public final String m24334a(String str, String str2) {
        String m20377a = this.f37953b.m20377a(str, str2);
        AbstractC10379bz0.m10864p(m20377a, "createLogMessage(...)");
        return m20377a;
    }

    /* renamed from: a */
    public final int m24333a(int i) {
        return C5166j.m22777a(i);
    }
}
