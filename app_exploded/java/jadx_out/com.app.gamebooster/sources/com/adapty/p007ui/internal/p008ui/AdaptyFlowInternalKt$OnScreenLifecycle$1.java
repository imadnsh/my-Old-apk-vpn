package com.adapty.p007ui.internal.p008ui;

import android.app.Activity;
import android.content.Context;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C1033PU;
import p000.EI0;
import p000.EN0;
import p000.InterfaceC0966OU;
import p000.InterfaceC13254te0;
import p000.PN0;
import p000.V31;
import p000.XN0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$OnScreenLifecycle$1 extends EI0 implements Function1 {
    final /* synthetic */ Context $context;
    final /* synthetic */ V31 $hasAppeared;
    final /* synthetic */ XN0 $lifecycleOwner;
    final /* synthetic */ InterfaceC13254te0 $onEnter;
    final /* synthetic */ InterfaceC13254te0 $onExit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$OnScreenLifecycle$1(XN0 xn0, V31 v31, InterfaceC13254te0 interfaceC13254te0, Context context, InterfaceC13254te0 interfaceC13254te02) {
        super(1);
        this.$lifecycleOwner = xn0;
        this.$hasAppeared = v31;
        this.$onEnter = interfaceC13254te0;
        this.$context = context;
        this.$onExit = interfaceC13254te02;
    }

    @Override // kotlin.jvm.functions.Function1
    public final InterfaceC0966OU invoke(C1033PU c1033pu) {
        AbstractC10379bz0.m10865q(c1033pu, "$this$DisposableEffect");
        final V31 v31 = this.$hasAppeared;
        final InterfaceC13254te0 interfaceC13254te0 = this.$onEnter;
        final PN0 pn0 = new PN0() { // from class: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$OnScreenLifecycle$1$observer$1

            @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[EN0.values().length];
                    try {
                        iArr[EN0.ON_RESUME.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // p000.PN0
            public final void onStateChanged(XN0 xn0, EN0 en0) {
                AbstractC10379bz0.m10865q(xn0, "<anonymous parameter 0>");
                AbstractC10379bz0.m10865q(en0, "event");
                if (WhenMappings.$EnumSwitchMapping$0[en0.ordinal()] != 1 || ((Boolean) V31.this.getValue()).booleanValue()) {
                    return;
                }
                V31.this.setValue(Boolean.TRUE);
                interfaceC13254te0.invoke();
            }
        };
        this.$lifecycleOwner.getLifecycle().mo3078a(pn0);
        final Context context = this.$context;
        final InterfaceC13254te0 interfaceC13254te02 = this.$onExit;
        final XN0 xn0 = this.$lifecycleOwner;
        return new InterfaceC0966OU() { // from class: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1
            @Override // p000.InterfaceC0966OU
            public void dispose() {
                Activity activityOrNull = UtilsKt.getActivityOrNull(context);
                if (!(activityOrNull != null ? activityOrNull.isChangingConfigurations() : false)) {
                    interfaceC13254te02.invoke();
                }
                xn0.getLifecycle().mo3079b(pn0);
            }
        };
    }
}
