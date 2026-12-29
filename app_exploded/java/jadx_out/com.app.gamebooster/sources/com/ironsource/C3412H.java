package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.UUID;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.C1401V9;

/* renamed from: com.ironsource.H */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3412H {

    /* renamed from: a */
    private final AbstractC3377F0 f28550a;

    /* renamed from: b */
    private final NetworkSettings f28551b;

    /* renamed from: c */
    private final Lazy f28552c;

    public C3412H(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        this.f28550a = abstractC3377F0;
        this.f28551b = networkSettings;
        this.f28552c = AbstractC13019s81.m34078U(new C1401V9(13, c4908b1, this));
    }

    /* renamed from: a */
    public final IronSource.EnumC5137a m18495a() {
        return this.f28550a.mo17624b().m21756a();
    }

    /* renamed from: c */
    public final String m18497c() {
        String providerName = this.f28551b.getProviderName();
        AbstractC10379bz0.m10864p(providerName, "getProviderName(...)");
        return providerName;
    }

    /* renamed from: d */
    public final UUID m18498d() {
        return this.f28550a.mo17624b().m21758b();
    }

    /* renamed from: e */
    public final NetworkSettings m18499e() {
        return this.f28551b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final BaseAdAdapter m18493a(C4908b1 c4908b1, C3412H c3412h) {
        return c4908b1.m21163a(c3412h.f28551b, c3412h.m18495a(), c3412h.m18498d());
    }

    /* renamed from: b */
    public final BaseAdAdapter<?, ?> m18496b() {
        return (BaseAdAdapter) this.f28552c.getValue();
    }
}
