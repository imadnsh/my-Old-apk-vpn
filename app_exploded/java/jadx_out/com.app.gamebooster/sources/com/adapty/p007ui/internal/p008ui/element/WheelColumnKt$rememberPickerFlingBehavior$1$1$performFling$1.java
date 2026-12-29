package com.adapty.p007ui.internal.p008ui.element;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.WheelColumnKt$rememberPickerFlingBehavior$1$1", m28806f = "WheelColumn.kt", m28807l = {232}, m28808m = "performFling")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1 extends AbstractC0017AF {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WheelColumnKt$rememberPickerFlingBehavior$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1(WheelColumnKt$rememberPickerFlingBehavior$1$1 wheelColumnKt$rememberPickerFlingBehavior$1$1, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = wheelColumnKt$rememberPickerFlingBehavior$1$1;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.performFling(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this);
    }
}
