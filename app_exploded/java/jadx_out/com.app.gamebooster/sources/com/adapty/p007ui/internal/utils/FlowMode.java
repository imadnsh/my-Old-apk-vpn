package com.adapty.p007ui.internal.utils;

import com.adapty.models.AdaptyFlow;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/FlowMode;", "", "()V", "placementId", "", "getPlacementId", "()Ljava/lang/String;", "Live", "Preview", "Lcom/adapty/ui/internal/utils/FlowMode$Live;", "Lcom/adapty/ui/internal/utils/FlowMode$Preview;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class FlowMode {

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/FlowMode$Live;", "Lcom/adapty/ui/internal/utils/FlowMode;", "flow", "Lcom/adapty/models/AdaptyFlow;", "(Lcom/adapty/models/AdaptyFlow;)V", "getFlow", "()Lcom/adapty/models/AdaptyFlow;", "placementId", "", "getPlacementId", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Live extends FlowMode {
        public static final int $stable = 8;
        private final AdaptyFlow flow;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Live(AdaptyFlow adaptyFlow) {
            super(null);
            AbstractC10379bz0.m10865q(adaptyFlow, "flow");
            this.flow = adaptyFlow;
        }

        public final AdaptyFlow getFlow() {
            return this.flow;
        }

        @Override // com.adapty.p007ui.internal.utils.FlowMode
        public String getPlacementId() {
            return this.flow.getPlacement().getId();
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/FlowMode$Preview;", "Lcom/adapty/ui/internal/utils/FlowMode;", "()V", "placementId", "", "getPlacementId", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Preview extends FlowMode {
        public static final int $stable = 0;
        public static final Preview INSTANCE = new Preview();
        private static final String placementId = "preview";

        private Preview() {
            super(null);
        }

        @Override // com.adapty.p007ui.internal.utils.FlowMode
        public String getPlacementId() {
            return placementId;
        }
    }

    public /* synthetic */ FlowMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getPlacementId();

    private FlowMode() {
    }
}
