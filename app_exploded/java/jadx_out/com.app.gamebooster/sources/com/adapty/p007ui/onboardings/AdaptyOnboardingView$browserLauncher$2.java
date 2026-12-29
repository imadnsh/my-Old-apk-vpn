package com.adapty.p007ui.onboardings;

import com.adapty.internal.data.cloud.BrowserLauncher;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.UtilsKt$withAdaptyUIActivated$2$1;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/cloud/BrowserLauncher;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingView$browserLauncher$2 extends EI0 implements InterfaceC13254te0 {
    public static final AdaptyOnboardingView$browserLauncher$2 INSTANCE = new AdaptyOnboardingView$browserLauncher$2();

    public AdaptyOnboardingView$browserLauncher$2() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final BrowserLauncher invoke() {
        Object m34972o;
        try {
            m34972o = (BrowserLauncher) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(BrowserLauncher.class), null);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            if (!(m31478a instanceof NullPointerException)) {
                throw m31478a;
            }
            UtilsKt.log(AdaptyLogLevel.WARN, UtilsKt$withAdaptyUIActivated$2$1.INSTANCE);
            UtilsKt.ensureAdaptyUIInitialized();
            m34972o = (BrowserLauncher) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(BrowserLauncher.class), null);
        }
        return (BrowserLauncher) m34972o;
    }
}
