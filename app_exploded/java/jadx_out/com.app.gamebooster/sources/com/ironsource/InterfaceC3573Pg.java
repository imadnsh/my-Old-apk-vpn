package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;

/* renamed from: com.ironsource.Pg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC3573Pg {
    /* renamed from: a */
    void mo19366a() throws C3517Me;

    /* renamed from: a */
    default void m19367a(boolean z, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "lazyError");
        if (!z) {
            throw new C3517Me((IronSourceError) interfaceC13254te0.invoke());
        }
    }
}
