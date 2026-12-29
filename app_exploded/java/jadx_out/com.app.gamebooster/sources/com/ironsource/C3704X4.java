package com.ironsource;

import com.ironsource.AbstractC5452z3;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.X4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3704X4<Smash extends AbstractC5452z3<?>> extends AbstractC5262qh<Smash> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3704X4(int i, boolean z, List<? extends Smash> list) {
        super(i, z, list);
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
    }

    @Override // com.ironsource.AbstractC5262qh
    /* renamed from: c */
    public void mo18290c(Smash smash) {
        AbstractC10379bz0.m10865q(smash, "smash");
        IronLog.INTERNAL.verbose(smash.m24907g().name() + " - Smash " + smash.m24911k() + " is ready to load");
        smash.m24902a(true);
        m23493c().add(smash);
    }
}
