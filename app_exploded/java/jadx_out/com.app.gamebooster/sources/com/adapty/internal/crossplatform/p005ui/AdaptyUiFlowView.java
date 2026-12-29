package com.adapty.internal.crossplatform.p005ui;

import com.adapty.models.AdaptyFlow;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B%\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007B)\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;", "", "flow", "Lcom/adapty/models/AdaptyFlow;", "id", "", "locale", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/lang/String;)V", "placementId", "variationId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLocale", "getPlacementId", "getVariationId", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyUiFlowView {
    private final String id;
    private final String locale;
    private final String placementId;
    private final String variationId;

    public AdaptyUiFlowView(String str, String str2, String str3, String str4) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(str2, "placementId");
        AbstractC10379bz0.m10865q(str3, "variationId");
        this.id = str;
        this.placementId = str2;
        this.variationId = str3;
        this.locale = str4;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final String getVariationId() {
        return this.variationId;
    }

    public /* synthetic */ AdaptyUiFlowView(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4);
    }

    public /* synthetic */ AdaptyUiFlowView(AdaptyFlow adaptyFlow, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(adaptyFlow, (i & 2) != 0 ? AbstractC8432xM.m35719e("randomUUID().toString()") : str, (i & 4) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptyUiFlowView(AdaptyFlow adaptyFlow, String str, String str2) {
        this(str, adaptyFlow.getPlacement().getId(), adaptyFlow.getVariationId(), str2);
        AbstractC10379bz0.m10865q(adaptyFlow, "flow");
        AbstractC10379bz0.m10865q(str, "id");
    }
}
