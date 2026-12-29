package com.adapty.p007ui.internal.script;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC9327Mm1;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m32050d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineAndroidx$withSandboxRecovery$2 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: $e */
    final /* synthetic */ Exception f22846$e;
    final /* synthetic */ String $operationName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineAndroidx$withSandboxRecovery$2(String str, Exception exc) {
        super(0);
        this.$operationName = str;
        this.f22846$e = exc;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC9327Mm1.m4812s("UI v4.0.2: Sandbox died during ", this.$operationName, ", re-initializing…: ", this.f22846$e.getLocalizedMessage());
    }
}
