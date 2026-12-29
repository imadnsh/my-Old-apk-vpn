package com.adapty.p007ui.onboardings.internal.serialization;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC9327Mm1;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OnboardingCommonDeserializer$deserialize$2$1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: $e */
    final /* synthetic */ Throwable f22918$e;
    final /* synthetic */ String $input;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingCommonDeserializer$deserialize$2$1(Throwable th, String str) {
        super(0);
        this.f22918$e = th;
        this.$input = str;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC9327Mm1.m4812s("UI v4.0.2 error: OnboardingCommonDeserializer failed: ", this.f22918$e.getMessage(), ") ; input: ", this.$input);
    }
}
