package com.ironsource;

import com.ironsource.AbstractC5452z3;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.F3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3380F3<Smash extends AbstractC5452z3<?>> extends AbstractC5262qh<Smash> {

    /* renamed from: h */
    private boolean f28391h;

    public /* synthetic */ C3380F3(int i, boolean z, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, list, (i2 & 8) != 0 ? false : z2);
    }

    @Override // com.ironsource.AbstractC5262qh
    /* renamed from: c */
    public void mo18290c(Smash smash) {
        String m35203n;
        AbstractC10379bz0.m10865q(smash, "smash");
        if (!smash.m24920w()) {
            IronLog.INTERNAL.verbose(smash.m24907g().name() + " - Smash " + smash.mo21203c() + " (non-bidder) is ready to load");
            smash.m24902a(true);
            m23493c().add(smash);
            return;
        }
        this.f28391h = true;
        if (m23494d() == 0) {
            m35203n = "Advanced Loading: Starting to load bidder " + smash.mo21203c() + ". No other instances will be loaded at the same time.";
            smash.m24902a(true);
            m23493c().add(smash);
        } else {
            m35203n = AbstractC8323vk.m35203n("Advanced Loading: Won't start loading bidder ", smash.mo21203c(), " as a non bidder is being loaded");
        }
        IronLog.INTERNAL.verbose(smash.m24907g().name() + " - " + m35203n);
        IronSourceUtils.m23073i(m35203n);
    }

    @Override // com.ironsource.AbstractC5262qh
    /* renamed from: e */
    public boolean mo18291e() {
        return super.mo18291e() || this.f28391h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3380F3(int i, boolean z, List<? extends Smash> list, boolean z2) {
        super(i, z, list);
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
        this.f28391h = z2;
    }
}
