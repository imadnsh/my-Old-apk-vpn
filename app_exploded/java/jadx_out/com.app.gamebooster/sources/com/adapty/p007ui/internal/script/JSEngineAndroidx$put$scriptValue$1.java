package com.adapty.p007ui.internal.script;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC8323vk;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineAndroidx$put$scriptValue$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Object $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineAndroidx$put$scriptValue$1(Object obj) {
        super(0);
        this.$value = obj;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC8323vk.m35203n("UI v4.0.2: Unsupported type for 'put' method: ", this.$value.getClass().getName(), ". Only primitives, Maps, Lists, and Strings are supported.");
    }
}
