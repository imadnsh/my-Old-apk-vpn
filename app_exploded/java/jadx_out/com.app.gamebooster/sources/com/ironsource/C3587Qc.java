package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.sdk.IronSourceNetwork;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Qc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3587Qc implements InterfaceC3569Pc {
    @Override // com.ironsource.InterfaceC3569Pc
    /* renamed from: a */
    public void mo19358a(C4955da c4955da, C3604Rc c3604Rc) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(c3604Rc, "loadParams");
        IronSourceNetwork.loadAd(c4955da, c3604Rc.m19499a());
    }

    @Override // com.ironsource.InterfaceC3569Pc
    /* renamed from: a */
    public String mo19357a() {
        String version = IronSourceNetwork.getVersion();
        AbstractC10379bz0.m10864p(version, "getVersion(...)");
        return version;
    }
}
