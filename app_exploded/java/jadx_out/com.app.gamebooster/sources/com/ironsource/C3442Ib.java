package com.ironsource;

import android.content.Context;
import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3442Ib;
import com.ironsource.C3503M0;
import com.ironsource.C3673V9;
import com.ironsource.C4957dc;
import com.ironsource.C5133mb;
import com.ironsource.C5408we;
import com.ironsource.InterfaceC3726Y8;
import com.ironsource.InterfaceC3762a8;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13216tN0;
import p000.BN0;
import p000.C1401V9;
import p000.C1624YX;
import p000.C1691ZX;
import p000.EnumC12072mN0;
import p000.EnumC6439dY;
import p000.InterfaceC13053sN0;
import p000.InterfaceC13254te0;
import p000.RunnableC0400G7;
import p000.RunnableC1027PP;
import p000.RunnableC1614YN;
import p000.RunnableC7441j;
import p000.Ti2;
import p000.Y51;

/* renamed from: com.ironsource.Ib */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3442Ib {

    /* renamed from: a */
    public static final C3442Ib f28611a = new C3442Ib();

    /* renamed from: b */
    private static final C3478Kb f28612b = new C3478Kb();

    /* renamed from: com.ironsource.Ib$a */
    public static final class a implements InterfaceC3553Oe {

        /* renamed from: a */
        final /* synthetic */ AbstractC13216tN0 f28613a;

        /* renamed from: b */
        final /* synthetic */ Context f28614b;

        /* renamed from: c */
        final /* synthetic */ C5399w5 f28615c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC13053sN0 f28616d;

        public a(AbstractC13216tN0 abstractC13216tN0, Context context, C5399w5 c5399w5, InterfaceC13053sN0 interfaceC13053sN0) {
            this.f28614b = context;
            this.f28615c = c5399w5;
        }

        @Override // com.ironsource.InterfaceC3553Oe
        /* renamed from: a */
        public void mo18645a(C3427He c3427He) {
            AbstractC10379bz0.m10865q(c3427He, "sdkConfig");
            C3442Ib.f28612b.m18872a(new RunnableC0400G7(c3427He, this.f28614b, this.f28615c, 18));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m18643a(AbstractC13216tN0 abstractC13216tN0, C3427He c3427He, Context context, C5399w5 c5399w5, InterfaceC13053sN0 interfaceC13053sN0) {
            C3442Ib.f28611a.m18619a(abstractC13216tN0, c3427He, context, c5399w5, interfaceC13053sN0);
        }

        @Override // com.ironsource.InterfaceC3553Oe
        /* renamed from: a */
        public void mo18646a(C3463Je c3463Je) {
            AbstractC10379bz0.m10865q(c3463Je, "error");
            C3442Ib.f28612b.m18872a(new RunnableC1614YN(13, this.f28615c, c3463Je));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m18642a(InterfaceC13053sN0 interfaceC13053sN0, C5399w5 c5399w5, C3463Je c3463Je) {
            C3442Ib.f28611a.m18618a(interfaceC13053sN0, c5399w5, c3463Je);
        }
    }

    private C3442Ib() {
    }

    /* renamed from: a */
    public final void m18633a(Context context, AbstractC13216tN0 abstractC13216tN0, InterfaceC13053sN0 interfaceC13053sN0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(abstractC13216tN0, "initRequest");
        throw null;
    }

    /* renamed from: b */
    public final void m18638b(BN0 bn0) {
        AbstractC10379bz0.m10865q(bn0, C3629T1.f29871i);
        throw null;
    }

    /* renamed from: c */
    public final void m18640c(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        AbstractC10379bz0.m10865q(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C4957dc.a aVar = C4957dc.f34873x;
        if (aVar.m21537d().mo20259h().mo18083e()) {
            aVar.m21537d().mo20250F().mo20037a(levelPlayImpressionDataListener);
        } else {
            m18639b(levelPlayImpressionDataListener);
        }
    }

    /* renamed from: b */
    private static final void m18625b(Context context, AbstractC13216tN0 abstractC13216tN0, InterfaceC13053sN0 interfaceC13053sN0) {
        f28611a.m18628c(context, abstractC13216tN0, interfaceC13053sN0);
    }

    /* renamed from: b */
    public final void m18639b(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        AbstractC10379bz0.m10865q(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C5176p.m22887g().mo22911a(new C5256qb(levelPlayImpressionDataListener));
    }

    @InterfaceC3460Jb
    /* renamed from: c */
    private final void m18628c(Context context, AbstractC13216tN0 abstractC13216tN0, InterfaceC13053sN0 interfaceC13053sN0) {
        IronLog ironLog = IronLog.API;
        throw null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m18611a(C3442Ib c3442Ib, Context context, AbstractC13216tN0 abstractC13216tN0, InterfaceC13053sN0 interfaceC13053sN0, int i, Object obj) {
        if ((i & 4) != 0) {
            interfaceC13053sN0 = null;
        }
        c3442Ib.m18633a(context, abstractC13216tN0, interfaceC13053sN0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m18627b(Class cls) {
        JSONObject m23043b = IronSourceUtils.m23043b(false);
        m23043b.put(IronSourceConstants.EVENTS_EXT1, cls.getName());
        C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29159K3, m23043b));
    }

    /* renamed from: a */
    public final void m18634a(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        AbstractC10379bz0.m10865q(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C5176p.m22887g().mo22921b(new C5256qb(levelPlayImpressionDataListener));
        m18616a(levelPlayImpressionDataListener.getClass());
    }

    /* renamed from: a */
    public final void m18635a(LevelPlayImpressionDataListener levelPlayImpressionDataListener, String str) {
        AbstractC10379bz0.m10865q(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        AbstractC10379bz0.m10865q(str, "subscriberId");
        C4957dc.a aVar = C4957dc.f34873x;
        if (!aVar.m21537d().mo20259h().mo18083e()) {
            m18634a(levelPlayImpressionDataListener);
        } else {
            aVar.m21537d().mo20250F().mo20038a(str, levelPlayImpressionDataListener);
        }
    }

    /* renamed from: b */
    private final void m18626b(C5133mb c5133mb, C5399w5 c5399w5, long j, InterfaceC13053sN0 interfaceC13053sN0) {
        C4957dc.f34873x.m21535a().mo20161I().mo18652d();
        long m24564a = C5399w5.m24564a(c5399w5);
        C3478Kb c3478Kb = f28612b;
        C3478Kb.m18863a(c3478Kb, m24564a, c5133mb.m18541f(), j, null, 8, null);
        c3478Kb.m18883b(new RunnableC1027PP(c5133mb, 20));
    }

    /* renamed from: a */
    private final void m18616a(Class<?> cls) {
        f28612b.m18872a(new RunnableC1027PP(cls, 19));
    }

    /* renamed from: a */
    private final C5366ua m18609a(BN0 bn0) {
        new C5366ua();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m18619a(AbstractC13216tN0 abstractC13216tN0, C3427He c3427He, Context context, final C5399w5 c5399w5, InterfaceC13053sN0 interfaceC13053sN0) {
        C4957dc.a aVar = C4957dc.f34873x;
        InterfaceC3726Y8.a mo20161I = aVar.m21535a().mo20161I();
        final C5133mb c5133mb = new C5133mb(c3427He);
        if (c5133mb.m22437m()) {
            f28612b.m18870a(context);
        }
        InterfaceC3762a8.a mo20163b = aVar.m21535a().mo20163b();
        C3478Kb c3478Kb = f28612b;
        c5133mb.m22425b(c3478Kb).m18374a(mo20163b);
        c5133mb.m22420a(c3478Kb).mo17959a(aVar.m21535a().mo20168l());
        c5133mb.m22428c(c3478Kb).m22441a(aVar.m21535a().mo20171w());
        C3442Ib c3442Ib = f28611a;
        c3442Ib.m18620a(abstractC13216tN0, c5133mb);
        aVar.m21537d().mo20249E().mo19629a(c5133mb);
        aVar.m21537d().mo20252J().mo19629a(c5133mb);
        if (aVar.m21537d().mo20259h().mo18083e()) {
            aVar.m21537d().mo20250F().mo20039a(c5133mb.m22433i());
        }
        final long mo18094p = aVar.m21537d().mo20259h().mo18094p();
        ContextProvider.getInstance().updateStrategyIfNeeded();
        C5141c.m22536c().m22565h();
        c3442Ib.m18610a(mo18094p, new InterfaceC13254te0() { // from class: up0
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                Ti2 m18607a;
                m18607a = C3442Ib.m18607a(C5133mb.this, c5399w5, mo18094p, (InterfaceC13053sN0) null);
                return m18607a;
            }
        });
        mo20161I.mo18649a(c5133mb);
        if (c3427He.m18536a().m21274f()) {
            new C5019ge(null, null, null, IronSourceThreadManager.INSTANCE.getThreadPoolExecutor(), 7, null).m21847c(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final Ti2 m18624b(String str, List list) {
        C5176p.m22887g().m22913a(str, (List<String>) list);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Ti2 m18607a(C5133mb c5133mb, C5399w5 c5399w5, long j, InterfaceC13053sN0 interfaceC13053sN0) {
        f28611a.m18626b(c5133mb, c5399w5, j, interfaceC13053sN0);
        return Ti2.f14964a;
    }

    /* renamed from: a */
    private final void m18610a(long j, InterfaceC13254te0 interfaceC13254te0) {
        if (!C4957dc.f34873x.m21537d().mo20257f().mo18651c() && j > 0) {
            C3679Vf c3679Vf = new C3679Vf(null, null, null, 7, null);
            RunnableC7441j runnableC7441j = new RunnableC7441j(interfaceC13254te0, 6);
            C1624YX c1624yx = C1691ZX.f19391b;
            c3679Vf.mo19993b(runnableC7441j, Y51.m8414U(j, EnumC6439dY.f43421d));
            return;
        }
        interfaceC13254te0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m18621a(InterfaceC13254te0 interfaceC13254te0) {
        interfaceC13254te0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m18617a(InterfaceC13053sN0 interfaceC13053sN0, C5133mb c5133mb) {
        IronLog.CALLBACK.info("LevelPlayInitListener.onInitSuccess()");
        if (interfaceC13053sN0 != null) {
            c5133mb.m22436l();
            c5133mb.m22432h();
            interfaceC13053sN0.onInitSuccess();
        }
    }

    /* renamed from: a */
    private final void m18620a(AbstractC13216tN0 abstractC13216tN0, C5133mb c5133mb) {
        EnumC12072mN0 enumC12072mN0 = EnumC12072mN0.f52442d;
        if (m18622a(abstractC13216tN0, enumC12072mN0) && c5133mb.m18539d().m22334c().m21366f() != null) {
            C5408we.a aVar = C5408we.f38174A;
            IronSource.EnumC5137a enumC5137a = IronSource.EnumC5137a.REWARDED_VIDEO;
            C5408we m24616a = aVar.m24616a(new C5005g0(enumC5137a, C3492L7.f28882a.m18945a(), "", null, null, null, 56, null), c5133mb, true);
            List<C3640Tc> m22430d = c5133mb.m22430d(enumC12072mN0);
            C3503M0.b bVar = C3503M0.b.MEDIATION;
            new C3731Yd(new C4908b1(new C5413x0(enumC5137a, bVar), m24616a, bVar), enumC12072mN0, m22430d, m24616a).m20286a();
        }
        EnumC12072mN0 enumC12072mN02 = EnumC12072mN0.f52441c;
        if (m18622a(abstractC13216tN0, enumC12072mN02) && c5133mb.m18539d().m22334c().m21364d() != null) {
            C3673V9.a aVar2 = C3673V9.f30043A;
            IronSource.EnumC5137a enumC5137a2 = IronSource.EnumC5137a.INTERSTITIAL;
            C3673V9 m19926a = aVar2.m19926a(new C5005g0(enumC5137a2, C3492L7.f28882a.m18945a(), "", null, null, null, 56, null), c5133mb, true);
            List<C3640Tc> m22430d2 = c5133mb.m22430d(enumC12072mN02);
            C3503M0.b bVar2 = C3503M0.b.MEDIATION;
            new C3731Yd(new C4908b1(new C5413x0(enumC5137a2, bVar2), m19926a, bVar2), enumC12072mN02, m22430d2, m19926a).m20286a();
        }
        EnumC12072mN0 enumC12072mN03 = EnumC12072mN0.f52440b;
        if (!m18622a(abstractC13216tN0, enumC12072mN03) || c5133mb.m18539d().m22334c().m21363c() == null) {
            return;
        }
        C4948d3 m21360a = C4948d3.f34824A.m21360a(new C3757a3(), c5133mb, true);
        List<C3640Tc> m22430d3 = c5133mb.m22430d(enumC12072mN03);
        IronSource.EnumC5137a enumC5137a3 = IronSource.EnumC5137a.BANNER;
        C3503M0.b bVar3 = C3503M0.b.MEDIATION;
        new C3731Yd(new C4908b1(new C5413x0(enumC5137a3, bVar3), m21360a, bVar3), enumC12072mN03, m22430d3, m21360a).m20286a();
    }

    /* renamed from: a */
    private final boolean m18622a(AbstractC13216tN0 abstractC13216tN0, EnumC12072mN0 enumC12072mN0) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m18618a(InterfaceC13053sN0 interfaceC13053sN0, C5399w5 c5399w5, C3463Je c3463Je) {
        long m24564a = C5399w5.m24564a(c5399w5);
        C3478Kb c3478Kb = f28612b;
        C3463Je m18881b = c3478Kb.m18881b(c3463Je);
        C3478Kb.m18864a(c3478Kb, m18881b, m24564a, null, 4, null);
        c3478Kb.m18883b(new RunnableC1614YN(12, c3463Je, m18881b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m18615a(C3463Je c3463Je, InterfaceC13053sN0 interfaceC13053sN0, C3463Je c3463Je2) {
        IronLog.CALLBACK.info("LevelPlayInitListener.LevelPlayInitError() error: " + c3463Je);
        if (interfaceC13053sN0 != null) {
            C3463Je m18867a = f28612b.m18867a(c3463Je2);
            AbstractC10379bz0.m10865q(m18867a, "sdkError");
            m18867a.m18726c();
            AbstractC10379bz0.m10865q(m18867a.m18727d(), "errorMessage");
            interfaceC13053sN0.m34223a();
        }
    }

    /* renamed from: a */
    public final void m18636a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        m18637a(str, arrayList);
    }

    /* renamed from: a */
    public final void m18637a(String str, List<String> list) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(list, AdaptyCustomAssetTypeAdapterFactory.VALUES);
        IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, AbstractRunnableC4983a.f35023a.m21696a(new C1401V9(str, list)), 0L, 2, null);
    }
}
