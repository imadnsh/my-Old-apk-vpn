package com.adapty.internal.crossplatform.p005ui;

import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.crossplatform.CrossplatformHelper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/crossplatform/CrossplatformHelper;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$3 extends EI0 implements InterfaceC13254te0 {
    public static final Dependencies$init$3 INSTANCE = new Dependencies$init$3();

    public Dependencies$init$3() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final CrossplatformHelper invoke() {
        Object obj = Dependencies.INSTANCE.getMap$crossplatform_release().get(AdaptyCallHandler.class);
        AbstractC10379bz0.m10862n(obj);
        Object obj2 = ((Map) obj).get(null);
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>");
        return new CrossplatformHelper((AdaptyCallHandler) ((DIObject) obj2).provide());
    }
}
