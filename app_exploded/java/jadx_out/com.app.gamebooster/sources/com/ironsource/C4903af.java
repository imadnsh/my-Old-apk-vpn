package com.ironsource;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C4957dc;
import com.ironsource.C5115lf;
import com.ironsource.InterfaceC5438y7;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C10319bf0;
import p000.InterfaceC8986Ge0;
import p000.InterfaceC9472Pe0;

/* renamed from: com.ironsource.af */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4903af implements InterfaceC4922bf {

    /* renamed from: a */
    private final InterfaceC3712Xc f34517a;

    /* renamed from: b */
    private final C5198na f34518b;

    /* renamed from: c */
    private final InterfaceC3528N7 f34519c;

    /* renamed from: com.ironsource.af$a */
    public /* synthetic */ class a implements InterfaceC3712Xc, InterfaceC9472Pe0 {

        /* renamed from: a */
        public static final a f34520a = new a();

        @Override // com.ironsource.InterfaceC3712Xc
        /* renamed from: a */
        public final NetworkStateReceiver mo20189a(Context context, InterfaceC3730Yc interfaceC3730Yc) {
            return new NetworkStateReceiver(context, interfaceC3730Yc);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC3712Xc) && (obj instanceof InterfaceC9472Pe0)) {
                return AbstractC10379bz0.m10859k(getFunctionDelegate(), ((InterfaceC9472Pe0) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p000.InterfaceC9472Pe0
        public final InterfaceC8986Ge0 getFunctionDelegate() {
            return new C10319bf0(2, NetworkStateReceiver.class, "<init>", "<init>(Landroid/content/Context;Lcom/ironsource/environment/NetworkStateReceiverListener;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4903af() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public InterfaceC3528N7 mo21124a() {
        return this.f34519c;
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: b */
    public void mo21136b(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: c */
    public void mo21140c(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.getLevelPlayThread().m21698a(runnable);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: d */
    public void mo21142d(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: e */
    public void mo21144e() {
        C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29171M, IronSourceUtils.m23043b(false)));
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: f */
    public void mo21145f() {
        C4957dc.a aVar = C4957dc.f34873x;
        if (aVar.m21537d().mo20259h().mo18072N()) {
            aVar.m21537d().mo20267u().start();
        }
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: g */
    public void mo21146g() {
        C5176p.m22887g().m22904H();
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: h */
    public void mo21147h() {
        C4959de.m21538c().m21540a();
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: i */
    public C5198na mo21148i() {
        return this.f34518b;
    }

    public C4903af(InterfaceC3712Xc interfaceC3712Xc) {
        AbstractC10379bz0.m10865q(interfaceC3712Xc, "receiverFactory");
        this.f34517a = interfaceC3712Xc;
        this.f34518b = new C5198na();
        this.f34519c = C4957dc.f34873x.m21537d().mo20255a();
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public void mo21133a(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(runnable, j);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: b */
    public boolean mo21137b(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return IronSourceUtils.m23069f(context);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: c */
    public String mo21139c(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        String mo22416b = C5176p.m22887g().mo22416b(context);
        AbstractC10379bz0.m10864p(mo22416b, "getAdvertiserId(...)");
        return mo22416b;
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: d */
    public void mo21141d(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        InterfaceC5438y7.a mo20172y = C4957dc.f34873x.m21535a().mo20172y();
        if (mo20172y != null) {
            mo20172y.mo23427a(context);
        }
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public void mo21132a(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, AbstractRunnableC4983a.f35023a.m21695a(runnable), 0L, 2, null);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: b */
    public void mo21135b() {
        C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29179N, IronSourceUtils.m23043b(false)));
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: c */
    public C5366ua mo21138c() {
        return C5176p.m22887g().m22934m();
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: d */
    public boolean mo21143d() {
        return IronSourceUtils.m23071g();
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public void mo21134a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        C3742Z6.m20342a().m20344a(str, str2);
    }

    public /* synthetic */ C4903af(InterfaceC3712Xc interfaceC3712Xc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? a.f34520a : interfaceC3712Xc);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public void mo21128a(long j, C5115lf.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "responseOrigin");
        C5176p.m22887g().m22909a(j, aVar);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public NetworkStateReceiver mo21125a(Context context, InterfaceC3730Yc interfaceC3730Yc) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(interfaceC3730Yc, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Context applicationContext = context.getApplicationContext();
        try {
            InterfaceC3712Xc interfaceC3712Xc = this.f34517a;
            AbstractC10379bz0.m10862n(applicationContext);
            NetworkStateReceiver mo20189a = interfaceC3712Xc.mo20189a(applicationContext, interfaceC3730Yc);
            applicationContext.registerReceiver(mo20189a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return mo20189a;
        } catch (Exception e) {
            IronLog.INTERNAL.error("Failed to register network state receiver: " + e.getMessage());
            C3327C4.m17884d().m17887a(e);
            return null;
        }
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public void mo21129a(Context context, NetworkStateReceiver networkStateReceiver) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(networkStateReceiver, "receiver");
        try {
            context.getApplicationContext().unregisterReceiver(networkStateReceiver);
        } catch (Exception e) {
            IronLog.INTERNAL.error("Failed to unregister network state receiver: " + e.getMessage());
            C3327C4.m17884d().m17887a(e);
        }
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public C5115lf mo21126a(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "appKey");
        return C5176p.m22887g().m22906a(context, str);
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public String mo21127a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        String mo19127a = mo21124a().mo19127a(context);
        AbstractC10379bz0.m10864p(mo19127a, "getOrGenerateOnceUniqueIdentifier(...)");
        return mo19127a;
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public void mo21130a(C3665V1 c3665v1) {
        AbstractC10379bz0.m10865q(c3665v1, "reporterSettings");
        C3327C4.m17884d().m17888a(c3665v1.m19904b(), c3665v1.m19906d(), c3665v1.m19905c(), c3665v1.m19907e(), IronSourceUtils.m23056d(), c3665v1.m19903a(), c3665v1.m19909g());
    }

    @Override // com.ironsource.InterfaceC4922bf
    /* renamed from: a */
    public void mo21131a(EnumC3732Ye enumC3732Ye) {
        AbstractC10379bz0.m10865q(enumC3732Ye, "initStatus");
        C3750Ze.f30345a.m20359a(enumC3732Ye);
    }
}
