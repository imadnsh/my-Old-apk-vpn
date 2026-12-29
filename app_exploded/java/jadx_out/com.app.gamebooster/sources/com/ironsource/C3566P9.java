package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.C5376v1;
import com.ironsource.InterfaceC4935c9;
import com.ironsource.InterfaceC5284s1;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C9242Ky0;
import p000.RunnableC10383c01;
import p000.RunnableC9375Nj1;

/* renamed from: com.ironsource.P9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3566P9 implements InterfaceC5289s6 {

    /* renamed from: a */
    private C4955da f29580a;

    /* renamed from: b */
    private InterfaceC4907b0 f29581b;

    /* renamed from: c */
    private InterfaceC5228p2 f29582c;

    /* renamed from: d */
    private InterfaceC5450z1 f29583d;

    /* renamed from: e */
    private InterfaceC3407Gc f29584e;

    /* renamed from: f */
    private InterfaceC5447yg f29585f;

    /* renamed from: g */
    private InterfaceC4935c9 f29586g;

    /* renamed from: h */
    private InterfaceC4935c9.a f29587h;

    /* renamed from: i */
    private final Map<String, C3566P9> f29588i;

    /* renamed from: j */
    private C9242Ky0 f29589j;

    /* renamed from: k */
    private InterfaceC3584Q9 f29590k;

    public C3566P9(C4955da c4955da, InterfaceC4907b0 interfaceC4907b0, InterfaceC5228p2 interfaceC5228p2, InterfaceC5450z1 interfaceC5450z1, InterfaceC3407Gc interfaceC3407Gc, InterfaceC5447yg interfaceC5447yg, InterfaceC4935c9 interfaceC4935c9, InterfaceC4935c9.a aVar, Map<String, C3566P9> map) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(interfaceC4907b0, "adNetworkShow");
        AbstractC10379bz0.m10865q(interfaceC5228p2, "auctionDataReporter");
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(interfaceC3407Gc, "networkDestroyAPI");
        AbstractC10379bz0.m10865q(interfaceC5447yg, "threadManager");
        AbstractC10379bz0.m10865q(interfaceC4935c9, "sessionDepthService");
        AbstractC10379bz0.m10865q(aVar, "sessionDepthServiceEditor");
        AbstractC10379bz0.m10865q(map, "retainer");
        this.f29580a = c4955da;
        this.f29581b = interfaceC4907b0;
        this.f29582c = interfaceC5228p2;
        this.f29583d = interfaceC5450z1;
        this.f29584e = interfaceC3407Gc;
        this.f29585f = interfaceC5447yg;
        this.f29586g = interfaceC4935c9;
        this.f29587h = aVar;
        this.f29588i = map;
        String m21450f = c4955da.m21450f();
        AbstractC10379bz0.m10864p(m21450f, "getInstanceId(...)");
        String m21449e = this.f29580a.m21449e();
        AbstractC10379bz0.m10864p(m21449e, "getId(...)");
        this.f29589j = new C9242Ky0(m21450f, m21449e);
        C5251q6 c5251q6 = new C5251q6();
        this.f29580a.m21444a(c5251q6);
        c5251q6.m23453a(this);
    }

    /* renamed from: a */
    public final void m19330a(C9242Ky0 c9242Ky0) {
        AbstractC10379bz0.m10865q(c9242Ky0, "<set-?>");
        this.f29589j = c9242Ky0;
    }

    /* renamed from: b */
    public final C9242Ky0 m19334b() {
        return this.f29589j;
    }

    /* renamed from: c */
    public final InterfaceC3584Q9 m19335c() {
        return this.f29590k;
    }

    /* renamed from: d */
    public final boolean m19336d() {
        boolean mo21161a = this.f29581b.mo21161a(this.f29580a);
        InterfaceC5284s1.a.f37195a.m23617a(mo21161a).mo23605a(this.f29583d);
        return mo21161a;
    }

    public final void finalize() {
        m19329a();
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidBecomeVisible() {
        InterfaceC5284s1.a.f37195a.m23623f(new InterfaceC5395w1[0]).mo23605a(this.f29583d);
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidClick() {
        InterfaceC5284s1.a.f37195a.m23615a().mo23605a(this.f29583d);
        this.f29585f.mo21886a(new RunnableC9375Nj1(this, 3));
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidDismiss() {
        this.f29588i.remove(this.f29589j.f8302b);
        InterfaceC5284s1.a.f37195a.m23618a(new InterfaceC5395w1[0]).mo23605a(this.f29583d);
        this.f29585f.mo21886a(new RunnableC9375Nj1(this, 0));
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidReward(String str, int i) {
    }

    @Override // com.ironsource.InterfaceC5289s6
    public void onAdInstanceDidShow() {
        InterfaceC4935c9 interfaceC4935c9 = this.f29586g;
        IronSource.EnumC5137a enumC5137a = IronSource.EnumC5137a.INTERSTITIAL;
        InterfaceC5284s1.a.f37195a.m23619b(new C5376v1.w(interfaceC4935c9.mo21297a(enumC5137a))).mo23605a(this.f29583d);
        this.f29587h.mo21299b(enumC5137a);
        this.f29582c.mo23199b("onAdInstanceDidShow");
        this.f29585f.mo21886a(new RunnableC9375Nj1(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m19321b(C3566P9 c3566p9) {
        InterfaceC3584Q9 interfaceC3584Q9 = c3566p9.f29590k;
        if (interfaceC3584Q9 != null) {
            interfaceC3584Q9.onAdInstanceDidClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m19322c(C3566P9 c3566p9) {
        InterfaceC3584Q9 interfaceC3584Q9 = c3566p9.f29590k;
        if (interfaceC3584Q9 != null) {
            interfaceC3584Q9.onAdInstanceDidDismiss();
        }
    }

    /* renamed from: a */
    public final void m19332a(InterfaceC3584Q9 interfaceC3584Q9) {
        this.f29590k = interfaceC3584Q9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m19323d(C3566P9 c3566p9) {
        InterfaceC3584Q9 interfaceC3584Q9 = c3566p9.f29590k;
        if (interfaceC3584Q9 != null) {
            interfaceC3584Q9.onAdInstanceDidShow();
        }
    }

    /* renamed from: a */
    public final void m19331a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f29588i.put(this.f29589j.f8302b, this);
        if (!this.f29581b.mo21161a(this.f29580a)) {
            m19320a(C3472K5.f28828a.m18828t());
        } else {
            InterfaceC5284s1.a.f37195a.m23621d(new InterfaceC5395w1[0]).mo23605a(this.f29583d);
            this.f29581b.mo21160a(activity, this.f29580a);
        }
    }

    @Override // com.ironsource.InterfaceC5289s6
    /* renamed from: a */
    public void mo19333a(String str) {
        m19320a(C3472K5.f28828a.m18809c(new IronSourceError(0, str)));
    }

    /* renamed from: a */
    private final void m19320a(IronSourceError ironSourceError) {
        this.f29588i.remove(this.f29589j.f8302b);
        InterfaceC5284s1.a.f37195a.m23616a(new C5376v1.j(ironSourceError.getErrorCode()), new C5376v1.k(ironSourceError.getErrorMessage())).mo23605a(this.f29583d);
        this.f29585f.mo21886a(new RunnableC10383c01(13, this, ironSourceError));
    }

    public /* synthetic */ C3566P9(C4955da c4955da, InterfaceC4907b0 interfaceC4907b0, InterfaceC5228p2 interfaceC5228p2, InterfaceC5450z1 interfaceC5450z1, InterfaceC3407Gc interfaceC3407Gc, InterfaceC5447yg interfaceC5447yg, InterfaceC4935c9 interfaceC4935c9, InterfaceC4935c9.a aVar, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4955da, interfaceC4907b0, interfaceC5228p2, interfaceC5450z1, (i & 16) != 0 ? new C3425Hc() : interfaceC3407Gc, (i & 32) != 0 ? C5032h8.f35160a : interfaceC5447yg, (i & 64) != 0 ? C4957dc.f34873x.m21537d().mo20265s() : interfaceC4935c9, (i & 128) != 0 ? C4957dc.f34873x.m21535a().mo20166i() : aVar, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19319a(C3566P9 c3566p9, IronSourceError ironSourceError) {
        InterfaceC3584Q9 interfaceC3584Q9 = c3566p9.f29590k;
        if (interfaceC3584Q9 != null) {
            interfaceC3584Q9.onAdInstanceDidFailedToShow(ironSourceError);
        }
    }

    /* renamed from: a */
    public final void m19329a() {
        InterfaceC5447yg.m24860a(this.f29585f, new RunnableC9375Nj1(this, 1), 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19318a(C3566P9 c3566p9) {
        InterfaceC5284s1.d.f37218a.m23653b().mo23605a(c3566p9.f29583d);
        c3566p9.f29584e.mo18435a(c3566p9.f29580a);
    }
}
