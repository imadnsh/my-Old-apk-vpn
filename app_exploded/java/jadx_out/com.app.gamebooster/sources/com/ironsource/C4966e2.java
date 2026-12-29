package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.e2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4966e2 implements InterfaceC3294A7 {

    /* renamed from: a */
    private final InterfaceC3653U7 f34915a;

    /* renamed from: b */
    private InterfaceC4988f2 f34916b;

    /* renamed from: com.ironsource.e2$a */
    public static final class a {
        /* renamed from: a */
        public final InterfaceC4988f2 m21562a(C4928c2 c4928c2, InterfaceC3653U7 interfaceC3653U7) {
            AbstractC10379bz0.m10865q(interfaceC3653U7, "featureAvailabilityService");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("isAndroidxApplicationLifecycleAvailable: " + interfaceC3653U7.mo19845a());
            ironLog.verbose("isAndroidxApplicationLifecycleEnabled: " + (c4928c2 != null ? Boolean.valueOf(c4928c2.m21280l()) : null));
            boolean z = false;
            if (interfaceC3653U7.mo19845a()) {
                C3301Ae.m17652i().mo17760a(new C3526N5(EnumC3544O5.f29151J3, IronSourceUtils.m23043b(false)));
            }
            if ((c4928c2 != null ? c4928c2.m21280l() : false) && interfaceC3653U7.mo19845a()) {
                z = true;
            }
            ironLog.verbose("isAndroidxEnabled: " + z);
            return z ? new C3360E1() : new C5070j8();
        }
    }

    public C4966e2(InterfaceC3653U7 interfaceC3653U7) {
        AbstractC10379bz0.m10865q(interfaceC3653U7, "featureAvailabilityService");
        this.f34915a = interfaceC3653U7;
    }

    @Override // com.ironsource.InterfaceC3294A7
    /* renamed from: a */
    public void mo17598a(C4928c2 c4928c2) {
        if (this.f34916b == null) {
            this.f34916b = new a().m21562a(c4928c2, this.f34915a);
        }
    }

    @Override // com.ironsource.InterfaceC4988f2
    /* renamed from: b */
    public void mo18183b(InterfaceC3333Ca interfaceC3333Ca) {
        AbstractC10379bz0.m10865q(interfaceC3333Ca, "observer");
        InterfaceC4988f2 interfaceC4988f2 = this.f34916b;
        if (interfaceC4988f2 != null) {
            interfaceC4988f2.mo18183b(interfaceC3333Ca);
        }
    }

    @Override // com.ironsource.InterfaceC4988f2
    /* renamed from: a */
    public void mo18182a(InterfaceC3333Ca interfaceC3333Ca) {
        AbstractC10379bz0.m10865q(interfaceC3333Ca, "observer");
        InterfaceC4988f2 interfaceC4988f2 = this.f34916b;
        if (interfaceC4988f2 != null) {
            interfaceC4988f2.mo18182a(interfaceC3333Ca);
        }
    }
}
