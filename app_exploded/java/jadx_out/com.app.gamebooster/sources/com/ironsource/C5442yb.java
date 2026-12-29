package com.ironsource;

import com.ironsource.C3503M0;
import com.ironsource.InterfaceC5424xb;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.RunnableC10091aB2;
import p000.RunnableC10744eB2;
import p000.RunnableC10907fB2;

/* renamed from: com.ironsource.yb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5442yb extends AbstractC3549Oa implements InterfaceC5257qc {

    /* renamed from: d */
    private final UUID f38288d;

    /* renamed from: e */
    private final C5405wb f38289e;

    /* renamed from: f */
    private C5200nc f38290f;

    /* renamed from: g */
    private String f38291g;

    /* renamed from: h */
    private C3336Cd f38292h;

    /* renamed from: i */
    private InterfaceC3298Ab f38293i;

    /* renamed from: j */
    private AdapterNativeAdData f38294j;

    /* renamed from: k */
    private AdapterNativeAdViewBinder f38295k;

    public /* synthetic */ C5442yb(UUID uuid, C5405wb c5405wb, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C3492L7.f28882a.m18945a() : uuid, c5405wb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24805a(C5442yb c5442yb) {
        c5442yb.m19239a().m24638f().m19305a(new C5187n(IronSource.EnumC5137a.NATIVE_AD, c5442yb.f38288d, c5442yb.m19244b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m24810b(C5442yb c5442yb) {
        IronLog.API.info(String.valueOf(c5442yb));
        try {
            C5200nc c5200nc = c5442yb.f38290f;
            if (c5200nc == null) {
                AbstractC10379bz0.m10851d0("nativeAdController");
                throw null;
            }
            c5200nc.m23149n();
            c5442yb.f38293i = null;
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.API.error("destroyNativeAd()");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m24812c(C5442yb c5442yb) {
        if (c5442yb.m19246c()) {
            IronLog.INTERNAL.warning(C5413x0.m24624a(c5442yb.m19239a(), "Native ad load already called", (String) null, 2, (Object) null));
            return;
        }
        c5442yb.m19243a(true);
        if (c5442yb.mo19247d()) {
            C5200nc c5200nc = c5442yb.f38290f;
            if (c5200nc != null) {
                c5200nc.m23150o();
            } else {
                AbstractC10379bz0.m10851d0("nativeAdController");
                throw null;
            }
        }
    }

    @Override // com.ironsource.AbstractC3549Oa
    /* renamed from: d */
    public boolean mo19247d() {
        this.f38290f = m24813e();
        return true;
    }

    /* renamed from: m */
    public final String m24831m() {
        AdapterNativeAdData adapterNativeAdData = this.f38294j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    /* renamed from: n */
    public final void m24832n() {
        m19239a().m18872a(new RunnableC10744eB2(this, 2));
    }

    @Override // com.ironsource.InterfaceC5257qc
    public void onNativeAdLoadFailed(IronSourceError ironSourceError) {
        String uuid = this.f38288d.toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        m19245b(new RunnableC10091aB2(2, this, new C12235nN0(ironSourceError, uuid, m19244b())));
    }

    @InterfaceC3460Jb
    /* renamed from: e */
    private final C5200nc m24813e() {
        this.f38292h = m19239a().m24633c(this.f38291g);
        UUID uuid = this.f38288d;
        String m19244b = m19244b();
        C3336Cd c3336Cd = this.f38292h;
        if (c3336Cd == null) {
            AbstractC10379bz0.m10851d0("placement");
            throw null;
        }
        C5425xc c5425xc = new C5425xc(uuid, m19244b, c3336Cd);
        m19240a(c5425xc);
        return new C5200nc(this, m19239a(), c5425xc);
    }

    /* renamed from: a */
    public final void m24822a(InterfaceC3298Ab interfaceC3298Ab) {
        m19241a(new RunnableC10091aB2(4, this, interfaceC3298Ab));
    }

    /* renamed from: f */
    public final void m24824f() {
        m19239a().m18872a(new RunnableC10744eB2(this, 0));
    }

    /* renamed from: g */
    public final UUID m24825g() {
        return this.f38288d;
    }

    /* renamed from: h */
    public final String m24826h() {
        AdapterNativeAdData adapterNativeAdData = this.f38294j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    /* renamed from: i */
    public final String m24827i() {
        AdapterNativeAdData adapterNativeAdData = this.f38294j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    /* renamed from: j */
    public final String m24828j() {
        AdapterNativeAdData adapterNativeAdData = this.f38294j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    /* renamed from: k */
    public final InterfaceC5424xb.a m24829k() {
        NativeAdDataInterface.Image icon;
        AdapterNativeAdData adapterNativeAdData = this.f38294j;
        if (adapterNativeAdData == null || (icon = adapterNativeAdData.getIcon()) == null) {
            return null;
        }
        return new InterfaceC5424xb.a(icon.getDrawable(), icon.getUri());
    }

    /* renamed from: l */
    public final AdapterNativeAdViewBinder m24830l() {
        return this.f38295k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5442yb(UUID uuid, C5405wb c5405wb) {
        super(new C5413x0(IronSource.EnumC5137a.NATIVE_AD, C3503M0.b.MEDIATION));
        AbstractC10379bz0.m10865q(uuid, "adId");
        AbstractC10379bz0.m10865q(c5405wb, "nativeAd");
        this.f38288d = uuid;
        this.f38289e = c5405wb;
        this.f38291g = "";
        m19239a().m18872a(new RunnableC10744eB2(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24806a(C5442yb c5442yb, InterfaceC3298Ab interfaceC3298Ab) {
        c5442yb.f38293i = interfaceC3298Ab;
    }

    @Override // com.ironsource.InterfaceC5257qc
    /* renamed from: a */
    public void mo23467a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        IronLog.CALLBACK.info(String.valueOf(this));
        C5093kc c5093kc = new C5093kc();
        C5200nc c5200nc = this.f38290f;
        if (c5200nc != null) {
            c5200nc.m23148a(c5093kc);
            this.f38294j = c5093kc.m22206a();
            this.f38295k = c5093kc.m22209b();
            m19245b(new RunnableC10907fB2(this, c12400oN0, 1));
            return;
        }
        AbstractC10379bz0.m10851d0("nativeAdController");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m24811b(C5442yb c5442yb, C12400oN0 c12400oN0) {
        InterfaceC3298Ab interfaceC3298Ab = c5442yb.f38293i;
        if (interfaceC3298Ab != null) {
            interfaceC3298Ab.m17618b(c5442yb.f38289e, c12400oN0);
        }
    }

    @Override // com.ironsource.InterfaceC5257qc
    /* renamed from: b */
    public void mo23468b(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        m19245b(new RunnableC10907fB2(this, c12400oN0, 0));
    }

    /* renamed from: b */
    public final void m24823b(String str) {
        AbstractC10379bz0.m10865q(str, "placementName");
        m19241a(new RunnableC10091aB2(3, this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24808a(C5442yb c5442yb, C12235nN0 c12235nN0) {
        InterfaceC3298Ab interfaceC3298Ab = c5442yb.f38293i;
        if (interfaceC3298Ab != null) {
            interfaceC3298Ab.m17616a(c5442yb.f38289e, c12235nN0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24809a(C5442yb c5442yb, C12400oN0 c12400oN0) {
        InterfaceC3298Ab interfaceC3298Ab = c5442yb.f38293i;
        if (interfaceC3298Ab != null) {
            interfaceC3298Ab.m17619c(c5442yb.f38289e, c12400oN0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24807a(C5442yb c5442yb, String str) {
        c5442yb.f38291g = str;
    }
}
