package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10002Za0;
import p000.C11574jI1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;
import p000.V31;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextFieldElement$toComposable$1$3$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $currentFocusId;
    final /* synthetic */ String $focusId;
    final /* synthetic */ C10002Za0 $focusRequester;
    final /* synthetic */ V31 $reclaimed;
    final /* synthetic */ TextFieldElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldElement$toComposable$1$3$1(V31 v31, String str, String str2, TextFieldElement textFieldElement, C10002Za0 c10002Za0) {
        super(0);
        this.$reclaimed = v31;
        this.$currentFocusId = str;
        this.$focusId = str2;
        this.this$0 = textFieldElement;
        this.$focusRequester = c10002Za0;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36596invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36596invoke() {
        Object m34972o;
        if (((Boolean) this.$reclaimed.getValue()).booleanValue() || !AbstractC10379bz0.m10859k(this.$currentFocusId, this.$focusId)) {
            return;
        }
        this.$reclaimed.setValue(Boolean.TRUE);
        try {
            m34972o = Boolean.valueOf(C10002Za0.m9008a(this.$focusRequester));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        String str = this.$focusId;
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            UtilsKt.log(AdaptyLogLevel.WARN, new TextFieldElement$toComposable$1$3$1$2$1(str, m31478a));
        }
    }
}
