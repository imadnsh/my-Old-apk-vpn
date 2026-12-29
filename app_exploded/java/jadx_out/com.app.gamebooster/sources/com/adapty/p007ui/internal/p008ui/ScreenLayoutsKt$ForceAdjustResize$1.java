package com.adapty.p007ui.internal.p008ui;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C1033PU;
import p000.EI0;
import p000.InterfaceC0966OU;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$ForceAdjustResize$1 extends EI0 implements Function1 {
    final /* synthetic */ Context $context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$ForceAdjustResize$1(Context context) {
        super(1);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final InterfaceC0966OU invoke(C1033PU c1033pu) {
        WindowManager.LayoutParams attributes;
        AbstractC10379bz0.m10865q(c1033pu, "$this$DisposableEffect");
        Activity activityOrNull = UtilsKt.getActivityOrNull(this.$context);
        final Integer num = null;
        final Window window = activityOrNull != null ? activityOrNull.getWindow() : null;
        if (window != null && (attributes = window.getAttributes()) != null) {
            num = Integer.valueOf(attributes.softInputMode);
        }
        if (window != null && num != null) {
            window.setSoftInputMode((num.intValue() & (-241)) | 16);
        }
        return new InterfaceC0966OU() { // from class: com.adapty.ui.internal.ui.ScreenLayoutsKt$ForceAdjustResize$1$invoke$$inlined$onDispose$1
            @Override // p000.InterfaceC0966OU
            public void dispose() {
                Integer num2;
                Window window2 = window;
                if (window2 == null || (num2 = num) == null) {
                    return;
                }
                window2.setSoftInputMode(num2.intValue());
            }
        };
    }
}
