package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.C5376v1;
import com.ironsource.InterfaceC4935c9;
import com.ironsource.InterfaceC5284s1;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.FA2;
import p000.JA2;
import p000.LI1;

/* renamed from: com.ironsource.qe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5259qe implements InterfaceC5289s6 {

    /* renamed from: a */
    private C4955da f37104a;

    /* renamed from: b */
    private InterfaceC4907b0 f37105b;

    /* renamed from: c */
    private InterfaceC5228p2 f37106c;

    /* renamed from: d */
    private InterfaceC5450z1 f37107d;

    /* renamed from: e */
    private InterfaceC3407Gc f37108e;

    /* renamed from: f */
    private InterfaceC5447yg f37109f;

    /* renamed from: g */
    private InterfaceC4935c9 f37110g;

    /* renamed from: h */
    private InterfaceC4935c9.a f37111h;

    /* renamed from: i */
    private final Map<String, C5259qe> f37112i;

    /* renamed from: j */
    private LI1 f37113j;

    /* renamed from: k */
    private InterfaceC5278re f37114k;

    public C5259qe(C4955da c4955da, InterfaceC4907b0 interfaceC4907b0, InterfaceC5228p2 interfaceC5228p2, InterfaceC5450z1 interfaceC5450z1, InterfaceC3407Gc interfaceC3407Gc, InterfaceC5447yg interfaceC5447yg, InterfaceC4935c9 interfaceC4935c9, InterfaceC4935c9.a aVar, Map<String, C5259qe> map) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(interfaceC4907b0, "adNetworkShow");
        AbstractC10379bz0.m10865q(interfaceC5228p2, "auctionDataReporter");
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(interfaceC3407Gc, "networkDestroyAPI");
        AbstractC10379bz0.m10865q(interfaceC5447yg, "threadManager");
        AbstractC10379bz0.m10865q(interfaceC4935c9, "sessionDepthService");
        AbstractC10379bz0.m10865q(aVar, "sessionDepthServiceEditor");
        AbstractC10379bz0.m10865q(map, "retainer");
        this.f37104a = c4955da;
        this.f37105b = interfaceC4907b0;
        this.f37106c = interfaceC5228p2;
        this.f37107d = interfaceC5450z1;
        this.f37108e = interfaceC3407Gc;
        this.f37109f = interfaceC5447yg;
        this.f37110g = interfaceC4935c9;
        this.f37111h = aVar;
        this.f37112i = map;
        String m21450f = c4955da.m21450f();
        AbstractC10379bz0.m10864p(m21450f, "getInstanceId(...)");
        String m21449e = this.f37104a.m21449e();
        AbstractC10379bz0.m10864p(m21449e, "getId(...)");
        this.f37113j = new LI1(m21450f, m21449e);
        C5251q6 c5251q6 = new C5251q6();
        this.f37104a.m21444a(c5251q6);
        c5251q6.m23453a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m23475e(C5259qe c5259qe) {
        InterfaceC5278re interfaceC5278re = c5259qe.f37114k;
        if (interfaceC5278re != null) {
            interfaceC5278re.onRewardedAdShown();
        }
    }

    /* renamed from: a */
    public final void m23483a(LI1 li1) {
        AbstractC10379bz0.m10865q(li1, "<set-?>");
        this.f37113j = li1;
    }

    /* renamed from: b */
    public final LI1 m23486b() {
        return this.f37113j;
    }

    /* renamed from: c */
    public final InterfaceC5278re m23487c() {
        return this.f37114k;
    }

    /* renamed from: d */
    public final boolean m23488d() {
        boolean mo21161a = this.f37105b.mo21161a(this.f37104a);
        InterfaceC5284s1.a.f37195a.m23617a(mo21161a).mo23605a(this.f37107d);
        return mo21161a;
    }

    public final void finalize() {
        m23482a();
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidBecomeVisible() {
        InterfaceC5284s1.a.f37195a.m23623f(new InterfaceC5395w1[0]).mo23605a(this.f37107d);
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidClick() {
        InterfaceC5284s1.a.f37195a.m23615a().mo23605a(this.f37107d);
        this.f37109f.mo21886a(new JA2(this, 0));
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidDismiss() {
        this.f37112i.remove(this.f37113j.f8611b);
        InterfaceC5284s1.a.f37195a.m23618a(new InterfaceC5395w1[0]).mo23605a(this.f37107d);
        this.f37109f.mo21886a(new JA2(this, 3));
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidReward(String str, int i) {
        C5376v1.u uVar = new C5376v1.u("Virtual Item");
        C5376v1.t tVar = new C5376v1.t(1);
        C5376v1.q qVar = new C5376v1.q("DefaultRewardedVideo");
        String m23024a = IronSourceUtils.m23024a(System.currentTimeMillis(), this.f37104a.m21451g());
        AbstractC10379bz0.m10864p(m23024a, "getTransId(...)");
        InterfaceC5284s1.a.f37195a.m23620c(uVar, tVar, qVar, new C5376v1.y(m23024a)).mo23605a(this.f37107d);
        this.f37109f.mo21886a(new JA2(this, 1));
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidShow() {
        InterfaceC4935c9 interfaceC4935c9 = this.f37110g;
        IronSource.EnumC5137a enumC5137a = IronSource.EnumC5137a.REWARDED_VIDEO;
        InterfaceC5284s1.a.f37195a.m23619b(new C5376v1.w(interfaceC4935c9.mo21297a(enumC5137a))).mo23605a(this.f37107d);
        this.f37111h.mo21299b(enumC5137a);
        this.f37106c.mo23199b("onAdInstanceDidShow");
        this.f37109f.mo21886a(new JA2(this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m23472b(C5259qe c5259qe) {
        InterfaceC5278re interfaceC5278re = c5259qe.f37114k;
        if (interfaceC5278re != null) {
            interfaceC5278re.onRewardedAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m23473c(C5259qe c5259qe) {
        InterfaceC5278re interfaceC5278re = c5259qe.f37114k;
        if (interfaceC5278re != null) {
            interfaceC5278re.onRewardedAdDismissed();
        }
    }

    /* renamed from: a */
    public final void m23485a(InterfaceC5278re interfaceC5278re) {
        this.f37114k = interfaceC5278re;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m23474d(C5259qe c5259qe) {
        InterfaceC5278re interfaceC5278re = c5259qe.f37114k;
        if (interfaceC5278re != null) {
            interfaceC5278re.onUserEarnedReward();
        }
    }

    /* renamed from: a */
    public final void m23484a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f37112i.put(this.f37113j.f8611b, this);
        if (!this.f37105b.mo21161a(this.f37104a)) {
            m23469a(C3472K5.f28828a.m18828t());
        } else {
            InterfaceC5284s1.a.f37195a.m23621d(new InterfaceC5395w1[0]).mo23605a(this.f37107d);
            this.f37105b.mo21160a(activity, this.f37104a);
        }
    }

    @Override // com.ironsource.InterfaceC5289s6
    /* renamed from: a */
    public void mo19333a(String str) {
        m23469a(C3472K5.f28828a.m18809c(new IronSourceError(0, str)));
    }

    /* renamed from: a */
    private final void m23469a(IronSourceError ironSourceError) {
        this.f37112i.remove(this.f37113j.f8611b);
        InterfaceC5284s1.a.f37195a.m23616a(new C5376v1.j(ironSourceError.getErrorCode()), new C5376v1.k(ironSourceError.getErrorMessage())).mo23605a(this.f37107d);
        this.f37109f.mo21886a(new FA2(6, this, ironSourceError));
    }

    public /* synthetic */ C5259qe(C4955da c4955da, InterfaceC4907b0 interfaceC4907b0, InterfaceC5228p2 interfaceC5228p2, InterfaceC5450z1 interfaceC5450z1, InterfaceC3407Gc interfaceC3407Gc, InterfaceC5447yg interfaceC5447yg, InterfaceC4935c9 interfaceC4935c9, InterfaceC4935c9.a aVar, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4955da, interfaceC4907b0, interfaceC5228p2, interfaceC5450z1, (i & 16) != 0 ? new C3425Hc() : interfaceC3407Gc, (i & 32) != 0 ? C5032h8.f35160a : interfaceC5447yg, (i & 64) != 0 ? C4957dc.f34873x.m21537d().mo20265s() : interfaceC4935c9, (i & 128) != 0 ? C4957dc.f34873x.m21535a().mo20166i() : aVar, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23471a(C5259qe c5259qe, IronSourceError ironSourceError) {
        InterfaceC5278re interfaceC5278re = c5259qe.f37114k;
        if (interfaceC5278re != null) {
            interfaceC5278re.onRewardedAdFailedToShow(ironSourceError);
        }
    }

    /* renamed from: a */
    public final void m23482a() {
        InterfaceC5447yg.m24860a(this.f37109f, new JA2(this, 2), 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23470a(C5259qe c5259qe) {
        InterfaceC5284s1.d.f37218a.m23653b().mo23605a(c5259qe.f37107d);
        c5259qe.f37108e.mo18435a(c5259qe.f37104a);
    }
}
