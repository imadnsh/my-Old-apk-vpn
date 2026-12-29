package com.ironsource;

import com.ironsource.lifecycle.C5120b;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.j8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5070j8 implements InterfaceC4988f2 {
    @Override // com.ironsource.InterfaceC4988f2
    /* renamed from: a */
    public void mo18182a(InterfaceC3333Ca interfaceC3333Ca) {
        AbstractC10379bz0.m10865q(interfaceC3333Ca, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        C5120b.m22366d().m22376a(interfaceC3333Ca);
    }

    @Override // com.ironsource.InterfaceC4988f2
    /* renamed from: b */
    public void mo18183b(InterfaceC3333Ca interfaceC3333Ca) {
        AbstractC10379bz0.m10865q(interfaceC3333Ca, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        C5120b.m22366d().m22378b(interfaceC3333Ca);
    }
}
