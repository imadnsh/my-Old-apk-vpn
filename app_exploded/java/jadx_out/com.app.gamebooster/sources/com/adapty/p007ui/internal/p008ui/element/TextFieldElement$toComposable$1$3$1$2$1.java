package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextFieldElement$toComposable$1$3$1$2$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $focusId;
    final /* synthetic */ Throwable $it;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldElement$toComposable$1$3$1$2$1(String str, Throwable th) {
        super(0);
        this.$focusId = str;
        this.$it = th;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC0804Lz.m4594k("UI v4.0.2: TextField: focus restore for '", this.$focusId, "' dropped (", this.$it.getMessage(), ")");
    }
}
