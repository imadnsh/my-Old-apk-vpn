package com.adapty.p007ui.internal.p008ui.attributes;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C14046yV0;
import p000.C1739aF;
import p000.InterfaceC2003cF;
import p000.InterfaceC7869p7;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/AspectRatio;", "LcF;", "toComposeContentScale", "(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;)LcF;", "Lp7;", "parentContentAlignment", "evaluateComposeImageAlignment", "(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;Lp7;)Lp7;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AspectRatioKt {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AspectRatio.values().length];
            try {
                iArr[AspectRatio.STRETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AspectRatio.FILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AspectRatio.FIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final InterfaceC7869p7 evaluateComposeImageAlignment(AspectRatio aspectRatio, InterfaceC7869p7 interfaceC7869p7) {
        AbstractC10379bz0.m10865q(aspectRatio, "<this>");
        AbstractC10379bz0.m10865q(interfaceC7869p7, "parentContentAlignment");
        int i = WhenMappings.$EnumSwitchMapping$0[aspectRatio.ordinal()];
        return i != 2 ? i != 3 ? C14046yV0.f61195f : interfaceC7869p7 : C14046yV0.f61192c;
    }

    public static final InterfaceC2003cF toComposeContentScale(AspectRatio aspectRatio) {
        AbstractC10379bz0.m10865q(aspectRatio, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[aspectRatio.ordinal()];
        return i != 1 ? i != 2 ? C1739aF.f19907b : C1739aF.f19906a : C1739aF.f19908c;
    }
}
