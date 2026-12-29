package com.ironsource;

import com.ironsource.InterfaceC5382v7;
import com.ironsource.mediationsdk.IronSource;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;

/* renamed from: com.ironsource.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5263r implements InterfaceC5382v7, InterfaceC5382v7.a {

    /* renamed from: a */
    private final Map<IronSource.EnumC5137a, AtomicBoolean> f37125a = AbstractC10949fW0.m29437j0(new Pair(IronSource.EnumC5137a.REWARDED_VIDEO, new AtomicBoolean(false)), new Pair(IronSource.EnumC5137a.INTERSTITIAL, new AtomicBoolean(false)), new Pair(IronSource.EnumC5137a.BANNER, new AtomicBoolean(false)));

    @Override // com.ironsource.InterfaceC5382v7.a
    /* renamed from: a */
    public void mo23497a(IronSource.EnumC5137a enumC5137a, boolean z) {
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        AtomicBoolean atomicBoolean = this.f37125a.get(enumC5137a);
        if (atomicBoolean != null) {
            atomicBoolean.set(z);
        }
    }

    @Override // com.ironsource.InterfaceC5382v7
    /* renamed from: a */
    public boolean mo23498a(IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        AtomicBoolean atomicBoolean = this.f37125a.get(enumC5137a);
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        return false;
    }
}
