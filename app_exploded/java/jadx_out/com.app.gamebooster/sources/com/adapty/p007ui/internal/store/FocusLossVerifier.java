package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.internal.store.Effect;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/FocusLossVerifier;", "Lcom/adapty/ui/internal/store/EffectHandler;", "LSG;", "scope", "<init>", "(LSG;)V", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "LSG;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class FocusLossVerifier implements EffectHandler {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long FOCUS_LOSS_VERIFY_DELAY_MS = 150;
    private final InterfaceC1218SG scope;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/internal/store/FocusLossVerifier$Companion;", "", "()V", "FOCUS_LOSS_VERIFY_DELAY_MS", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public FocusLossVerifier(InterfaceC1218SG interfaceC1218SG) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        this.scope = interfaceC1218SG;
    }

    @Override // com.adapty.p007ui.internal.store.EffectHandler
    public void handle(Effect effect, Function1 dispatch) {
        AbstractC10379bz0.m10865q(effect, "effect");
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        if (effect instanceof Effect.VerifyFocusLost) {
            AbstractC13263th0.m34687G(this.scope, null, null, new FocusLossVerifier$handle$1(dispatch, effect, null), 3);
        }
    }
}
