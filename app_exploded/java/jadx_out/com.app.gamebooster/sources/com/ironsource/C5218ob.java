package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3503M0;
import com.ironsource.C5400w6;
import com.ironsource.C5413x0;
import com.ironsource.InterfaceC4946d1;
import com.ironsource.InterfaceC5081k0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import io.sentry.android.core.RunnableC6909J0;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.net.nntp.NNTPReply;
import p000.AA2;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.BA2;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.EnumC12072mN0;
import p000.G20;
import p000.RunnableC10508cn2;
import p000.RunnableC11393iA2;
import p000.RunnableC1311Tj;
import p000.Uw2;
import p000.Yz2;

/* renamed from: com.ironsource.ob */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5218ob implements InterfaceC5381v6 {

    /* renamed from: p */
    public static final a f36923p = new a(null);

    /* renamed from: q */
    public static final String f36924q = "Fullscreen Ad Internal";

    /* renamed from: a */
    private final EnumC12072mN0 f36925a;

    /* renamed from: b */
    private final String f36926b;

    /* renamed from: c */
    private final b f36927c;

    /* renamed from: d */
    private final C5413x0 f36928d;

    /* renamed from: e */
    private final C5362u6 f36929e;

    /* renamed from: f */
    private final C4987f1 f36930f;

    /* renamed from: g */
    private final InterfaceC3395G0 f36931g;

    /* renamed from: h */
    private final InterfaceC3725Y7 f36932h;

    /* renamed from: i */
    private final InterfaceC3363E4 f36933i;

    /* renamed from: j */
    private C5343t6 f36934j;

    /* renamed from: k */
    private InterfaceC5237pb f36935k;

    /* renamed from: l */
    private final C5235p9 f36936l;

    /* renamed from: m */
    private final UUID f36937m;

    /* renamed from: n */
    private InterfaceC3365E6 f36938n;

    /* renamed from: o */
    private C5399w5 f36939o;

    /* renamed from: com.ironsource.ob$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m23308a(String str, EnumC12072mN0 enumC12072mN0) {
            AbstractC10379bz0.m10865q(str, "placementName");
            AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
            C5413x0 m24640a = C5413x0.a.m24640a(Uw2.m7538a(enumC12072mN0), C3503M0.b.MEDIATION);
            if (!m24640a.m18878a()) {
                m24640a.m18872a(new RunnableC6909J0(29, m24640a, str));
                return false;
            }
            C3667V3 mo18229a = C4957dc.f34873x.m21537d().mo20262p().mo18229a(str, enumC12072mN0);
            boolean m19915d = mo18229a.m19915d();
            m24640a.m18872a(new G20(m24640a, str, mo18229a, m19915d, 2));
            return m19915d;
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m23304a(C5413x0 c5413x0, String str) {
            c5413x0.m24638f().m19304a().m19069a(str, C4965e1.f34913b, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m23305a(C5413x0 c5413x0, String str, C3667V3 c3667v3, boolean z) {
            c5413x0.m24638f().m19304a().m19069a(str, c3667v3.m19916e(), z);
        }
    }

    /* renamed from: com.ironsource.ob$b */
    public interface b {
        Double getBidFloor();
    }

    /* renamed from: com.ironsource.ob$c */
    public static final class c {

        /* renamed from: a */
        private final C5413x0 f36940a;

        /* renamed from: b */
        private final C5362u6 f36941b;

        /* renamed from: c */
        private final InterfaceC3725Y7 f36942c;

        /* renamed from: d */
        private final InterfaceC3363E4 f36943d;

        /* renamed from: e */
        private final C3492L7 f36944e;

        /* renamed from: f */
        private final b f36945f;

        /* renamed from: g */
        private final C4987f1 f36946g;

        public c(C5413x0 c5413x0, C5362u6 c5362u6, InterfaceC3725Y7 interfaceC3725Y7, InterfaceC3363E4 interfaceC3363E4, C3492L7 c3492l7, b bVar, C4987f1 c4987f1) {
            AbstractC10379bz0.m10865q(c5413x0, "adTools");
            AbstractC10379bz0.m10865q(c5362u6, "adControllerFactory");
            AbstractC10379bz0.m10865q(interfaceC3725Y7, IronSourceConstants.EVENTS_PROVIDER);
            AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
            AbstractC10379bz0.m10865q(c3492l7, "idFactory");
            AbstractC10379bz0.m10865q(bVar, "config");
            AbstractC10379bz0.m10865q(c4987f1, "adUnitValidator");
            this.f36940a = c5413x0;
            this.f36941b = c5362u6;
            this.f36942c = interfaceC3725Y7;
            this.f36943d = interfaceC3363E4;
            this.f36944e = c3492l7;
            this.f36945f = bVar;
            this.f36946g = c4987f1;
        }

        /* renamed from: a */
        public final C5362u6 m23309a() {
            return this.f36941b;
        }

        /* renamed from: b */
        public final C5413x0 m23310b() {
            return this.f36940a;
        }

        /* renamed from: c */
        public final C4987f1 m23311c() {
            return this.f36946g;
        }

        /* renamed from: d */
        public final b m23312d() {
            return this.f36945f;
        }

        /* renamed from: e */
        public final InterfaceC3363E4 m23313e() {
            return this.f36943d;
        }

        /* renamed from: f */
        public final C3492L7 m23314f() {
            return this.f36944e;
        }

        /* renamed from: g */
        public final InterfaceC3725Y7 m23315g() {
            return this.f36942c;
        }
    }

    /* renamed from: com.ironsource.ob$d */
    public static final class d implements InterfaceC3401G6 {

        /* renamed from: b */
        final /* synthetic */ C5005g0 f36948b;

        public d(C5005g0 c5005g0) {
            this.f36948b = c5005g0;
        }

        @Override // com.ironsource.InterfaceC3401G6
        /* renamed from: a */
        public C3383F6 mo18423a(boolean z, InterfaceC3437I6 interfaceC3437I6) {
            AbstractC10379bz0.m10865q(interfaceC3437I6, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            AbstractC3377F0 mo18134a = C5218ob.this.m23295g().mo18134a(z, this.f36948b);
            return new C3383F6(C4957dc.f34873x.m21536c(), new C4908b1(C5218ob.this.m23294f(), mo18134a, C3503M0.b.MEDIATION), mo18134a, interfaceC3437I6, C5218ob.this.f36936l, null, null, null, null, NNTPReply.AUTHENTICATION_REQUIRED, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5218ob(EnumC12072mN0 enumC12072mN0, String str, b bVar, C5413x0 c5413x0, C5362u6 c5362u6, C4987f1 c4987f1, InterfaceC3395G0 interfaceC3395G0, InterfaceC3725Y7 interfaceC3725Y7, InterfaceC3363E4 interfaceC3363E4, C3492L7 c3492l7) {
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(bVar, "config");
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5362u6, "fullscreenAdControllerFactory");
        AbstractC10379bz0.m10865q(c4987f1, "adUnitValidator");
        AbstractC10379bz0.m10865q(interfaceC3395G0, "adUnitDataFactory");
        AbstractC10379bz0.m10865q(interfaceC3725Y7, "mediationServicesProvider");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        AbstractC10379bz0.m10865q(c3492l7, "idFactory");
        this.f36925a = enumC12072mN0;
        this.f36926b = str;
        this.f36927c = bVar;
        this.f36928d = c5413x0;
        this.f36929e = c5362u6;
        this.f36930f = c4987f1;
        this.f36931g = interfaceC3395G0;
        this.f36932h = interfaceC3725Y7;
        this.f36933i = interfaceC3363E4;
        this.f36936l = new C5235p9(c5413x0);
        this.f36937m = c3492l7.m18945a();
        this.f36938n = new C5400w6(this, null, 2, 0 == true ? 1 : 0);
        c5413x0.m18872a(new AA2(this, 0));
    }

    /* renamed from: p */
    private final void m23276p() {
        Double bidFloor = this.f36927c.getBidFloor();
        if (bidFloor != null) {
            this.f36928d.m24638f().m19311f().m23412a(bidFloor.doubleValue());
        }
    }

    /* renamed from: a */
    public final void m23281a(InterfaceC5237pb interfaceC5237pb) {
        this.f36935k = interfaceC5237pb;
    }

    @Override // com.ironsource.InterfaceC5381v6
    public void onAdClicked() {
        this.f36938n.onAdClicked();
    }

    @Override // com.ironsource.InterfaceC5381v6
    public void onAdClosed() {
        this.f36938n.onAdClosed();
    }

    @Override // com.ironsource.InterfaceC5381v6
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f36938n.onAdDisplayed(c12400oN0);
    }

    @Override // com.ironsource.InterfaceC5381v6
    public void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f36938n.onAdInfoChanged(c12400oN0);
    }

    @Override // com.ironsource.InterfaceC5381v6
    public void onAdLoadFailed(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f36938n.onAdLoadFailed(c12235nN0);
    }

    @Override // com.ironsource.InterfaceC5381v6
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f36938n.onAdLoaded(c12400oN0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23247a(C5218ob c5218ob) {
        c5218ob.f36928d.m24638f().m19305a(new C5187n(Uw2.m7538a(c5218ob.f36925a), c5218ob.f36937m, c5218ob.f36926b));
        c5218ob.m23276p();
    }

    @InterfaceC3460Jb
    /* renamed from: c */
    public final C5343t6 m23291c() {
        C5343t6 c5343t6 = this.f36934j;
        if (c5343t6 != null) {
            return c5343t6;
        }
        C5343t6 m23260b = m23260b();
        this.f36934j = m23260b;
        return m23260b;
    }

    /* renamed from: d */
    public final EnumC12072mN0 m23292d() {
        return this.f36925a;
    }

    /* renamed from: e */
    public final UUID m23293e() {
        return this.f36937m;
    }

    /* renamed from: f */
    public final C5413x0 m23294f() {
        return this.f36928d;
    }

    /* renamed from: g */
    public final InterfaceC3395G0 m23295g() {
        return this.f36931g;
    }

    /* renamed from: h */
    public final String m23296h() {
        return this.f36926b;
    }

    /* renamed from: i */
    public final b m23297i() {
        return this.f36927c;
    }

    /* renamed from: j */
    public final InterfaceC3363E4 m23298j() {
        return this.f36933i;
    }

    /* renamed from: k */
    public final InterfaceC5237pb m23299k() {
        return this.f36935k;
    }

    /* renamed from: l */
    public final InterfaceC3725Y7 m23300l() {
        return this.f36932h;
    }

    /* renamed from: m */
    public final boolean m23301m() {
        InterfaceC5081k0 mo17597c = this.f36938n.mo17597c();
        this.f36928d.m18872a(new RunnableC6909J0(27, mo17597c, this));
        return mo17597c.mo22132a();
    }

    /* renamed from: n */
    public final void m23302n() {
        this.f36939o = new C5399w5();
        this.f36928d.m18872a(new AA2(this, 1));
    }

    @InterfaceC3460Jb
    /* renamed from: o */
    public final void m23303o() {
        m23280a(new C3311B6(this, this.f36933i));
        m23291c().m24243b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m23262c(C5218ob c5218ob) {
        c5218ob.f36928d.m24638f().m19311f().m23411a();
        c5218ob.f36938n.loadAd();
    }

    @Override // com.ironsource.InterfaceC5381v6
    /* renamed from: b */
    public void mo23290b(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f36938n.mo17596b(c12235nN0);
    }

    /* renamed from: b */
    public final void m23289b(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f36928d.m24638f().m19313h().m18476f("Fullscreen Ad Internal - ".concat(str));
    }

    @InterfaceC3460Jb
    /* renamed from: b */
    private final C5343t6 m23260b() {
        C3336Cd c3336Cd = null;
        C5005g0 c5005g0 = new C5005g0(Uw2.m7538a(this.f36925a), this.f36937m, this.f36926b, c3336Cd, this.f36932h.mo20248D().mo21909a(), this.f36927c.getBidFloor(), 8, null);
        d dVar = new d(c5005g0);
        C3562P5 m24638f = this.f36928d.m24638f();
        C5413x0 c5413x0 = this.f36928d;
        m24638f.m19305a(new C3467K0(c5413x0, c5005g0, c5413x0.m24631b(this.f36925a, this.f36926b).m18833b().m18837b()));
        return this.f36929e.m24353a(this, this.f36928d, c5005g0, dVar);
    }

    /* renamed from: a */
    public final void m23280a(InterfaceC3365E6 interfaceC3365E6) {
        AbstractC10379bz0.m10865q(interfaceC3365E6, "state");
        this.f36938n = interfaceC3365E6;
    }

    /* renamed from: a */
    public final void m23283a(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f36928d, "setImpressionDataListener listener: " + levelPlayImpressionDataListener, (String) null, 2, (Object) null));
        this.f36928d.m18872a(new RunnableC6909J0(28, this, levelPlayImpressionDataListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23250a(C5218ob c5218ob, LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        c5218ob.f36936l.m23403a(levelPlayImpressionDataListener);
    }

    /* renamed from: a */
    public final void m23279a(Activity activity, String str) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f36928d.m18872a(new RunnableC11393iA2(activity, str, 3, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23245a(Activity activity, C5218ob c5218ob, String str) {
        ContextProvider.getInstance().updateActivity(activity);
        c5218ob.f36928d.m24638f().m19313h().m18471c();
        c5218ob.f36938n.mo17593a(activity, str);
    }

    public /* synthetic */ C5218ob(EnumC12072mN0 enumC12072mN0, String str, b bVar, C5413x0 c5413x0, C5362u6 c5362u6, C4987f1 c4987f1, InterfaceC3395G0 interfaceC3395G0, InterfaceC3725Y7 interfaceC3725Y7, InterfaceC3363E4 interfaceC3363E4, C3492L7 c3492l7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC12072mN0, str, bVar, c5413x0, c5362u6, c4987f1, interfaceC3395G0, (i & 128) != 0 ? C4957dc.f34873x.m21537d() : interfaceC3725Y7, interfaceC3363E4, c3492l7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23246a(InterfaceC5081k0 interfaceC5081k0, C5218ob c5218ob) {
        c5218ob.f36928d.m24638f().m19310e().m19348a(Boolean.valueOf(interfaceC5081k0.mo22132a()), interfaceC5081k0 instanceof InterfaceC5081k0.a ? ((InterfaceC5081k0.a) interfaceC5081k0).m22136c() : null);
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m23282a(C5400w6.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "status");
        this.f36938n = new C5400w6(this, aVar);
    }

    @Override // com.ironsource.InterfaceC5381v6
    /* renamed from: a */
    public void mo23285a(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f36938n.mo17594a(c12235nN0);
    }

    @Override // com.ironsource.InterfaceC5381v6
    /* renamed from: a */
    public void mo23278a() {
        this.f36938n.mo17592a();
    }

    @Override // com.ironsource.InterfaceC5381v6
    /* renamed from: a */
    public void mo23284a(LevelPlayReward levelPlayReward) {
        AbstractC10379bz0.m10865q(levelPlayReward, C5336t.f37825j);
        C12400oN0 mo17595b = this.f36938n.mo17595b();
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f36928d, "onAdRewarded adInfo: " + mo17595b + " reward: " + levelPlayReward, (String) null, 2, (Object) null));
        this.f36928d.m18883b(new RunnableC11393iA2(this, levelPlayReward, mo17595b, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23251a(C5218ob c5218ob, LevelPlayReward levelPlayReward, C12400oN0 c12400oN0) {
        InterfaceC5237pb interfaceC5237pb = c5218ob.f36935k;
        if (interfaceC5237pb != null) {
            interfaceC5237pb.onAdRewarded(levelPlayReward, c12400oN0);
        }
    }

    /* renamed from: a */
    public final void m23288a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f36928d, "onAdLoaded adInfo: " + c12400oN0, (String) null, 2, (Object) null));
        this.f36928d.m18872a(new RunnableC1311Tj(this, C5399w5.m24564a(this.f36939o), 3));
        this.f36928d.m18883b(new RunnableC6909J0(26, this, c12400oN0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23248a(C5218ob c5218ob, long j) {
        c5218ob.f36928d.m24638f().m19311f().m23413a(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23255a(C5218ob c5218ob, C12400oN0 c12400oN0) {
        InterfaceC5237pb interfaceC5237pb = c5218ob.f36935k;
        if (interfaceC5237pb != null) {
            interfaceC5237pb.onAdLoaded(c12400oN0);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m23253a(C5218ob c5218ob, C12235nN0 c12235nN0, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        c5218ob.m23286a(c12235nN0, j);
    }

    /* renamed from: a */
    public final void m23286a(C12235nN0 c12235nN0, long j) {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f36928d, "onAdLoadFailed error: " + c12235nN0, (String) null, 2, (Object) null));
        this.f36928d.m18872a(new RunnableC10508cn2(this, j, c12235nN0, 6));
        this.f36928d.m18883b(new BA2(c12235nN0, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23249a(C5218ob c5218ob, long j, C12235nN0 c12235nN0) {
        IronSourceError ironSourceError;
        C5239pd m19311f = c5218ob.f36928d.m24638f().m19311f();
        int i = 0;
        if (c12235nN0 != null && (ironSourceError = c12235nN0.f53176a) != null) {
            i = ironSourceError.getErrorCode();
        }
        m19311f.m23414a(j, i, c12235nN0 != null ? c12235nN0.m32696a() : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23258a(C12235nN0 c12235nN0, C5218ob c5218ob) {
        InterfaceC5237pb interfaceC5237pb;
        if (c12235nN0 == null || (interfaceC5237pb = c5218ob.f36935k) == null) {
            return;
        }
        interfaceC5237pb.onAdLoadFailed(c12235nN0);
    }

    /* renamed from: a */
    public final void m23287a(C12235nN0 c12235nN0, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f36928d, "onAdDisplayFailed error: " + c12235nN0 + ", adInfo: " + c12400oN0, (String) null, 2, (Object) null));
        this.f36928d.m18872a(new BA2(this, c12235nN0));
        this.f36928d.m18883b(new RunnableC11393iA2(this, c12235nN0, c12400oN0, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23252a(C5218ob c5218ob, C12235nN0 c12235nN0) {
        c5218ob.f36928d.m24638f().m19313h().m18463a(c12235nN0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23254a(C5218ob c5218ob, C12235nN0 c12235nN0, C12400oN0 c12400oN0) {
        InterfaceC5237pb interfaceC5237pb = c5218ob.f36935k;
        if (interfaceC5237pb != null) {
            interfaceC5237pb.onAdDisplayFailed(c12235nN0, c12400oN0);
        }
    }

    /* renamed from: a */
    public final LevelPlayReward m23277a(String str) {
        InterfaceC4972e8 mo20251G = this.f36932h.mo20251G();
        InterfaceC3726Y8 mo20257f = this.f36932h.mo20257f();
        C5239pd m19311f = this.f36928d.m24638f().m19311f();
        InterfaceC4946d1 m21708a = this.f36930f.m21708a(this.f36926b, this.f36925a, mo20257f);
        if (m21708a instanceof InterfaceC4946d1.a) {
            IronLog.INTERNAL.warning(C5413x0.m24624a(this.f36928d, AbstractC8323vk.m35202m("getReward() returned a default reward. Reason: ", ((InterfaceC4946d1.a) m21708a).m21350b()), (String) null, 2, (Object) null));
            LevelPlayReward levelPlayReward = new LevelPlayReward("", 0);
            this.f36928d.m18872a(new Yz2(m19311f, levelPlayReward, str, (InterfaceC4946d1.a) m21708a, 1));
            return levelPlayReward;
        }
        LevelPlayReward mo21587a = mo20251G.mo21587a(str, this.f36926b);
        this.f36928d.m18872a(new RunnableC11393iA2(m19311f, str, 5, mo21587a));
        return mo21587a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23257a(C5239pd c5239pd, LevelPlayReward levelPlayReward, String str, InterfaceC4946d1 interfaceC4946d1) {
        c5239pd.m23415a(levelPlayReward, str, ((InterfaceC4946d1.a) interfaceC4946d1).m21350b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23256a(C5239pd c5239pd, LevelPlayReward levelPlayReward, String str) {
        C5239pd.m23410a(c5239pd, levelPlayReward, str, null, 4, null);
    }
}
