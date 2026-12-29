package com.adapty.p007ui;

import com.adapty.p007ui.AdaptyUI;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomColorAsset;", "Lcom/adapty/ui/AdaptyCustomAsset;", "value", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;)V", "getValue$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyCustomColorAsset extends AdaptyCustomAsset {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AdaptyUI.FlowConfiguration.Asset.Color value;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomColorAsset$Companion;", "", "()V", "of", "Lcom/adapty/ui/AdaptyCustomColorAsset;", C5126m4.i.f35949V, "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: of */
        public final AdaptyCustomColorAsset m11237of(int color) {
            return new AdaptyCustomColorAsset(new AdaptyUI.FlowConfiguration.Asset.Color(color, null, 2, null), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ AdaptyCustomColorAsset(AdaptyUI.FlowConfiguration.Asset.Color color, DefaultConstructorMarker defaultConstructorMarker) {
        this(color);
    }

    /* renamed from: getValue$adapty_ui_release, reason: from getter */
    public final AdaptyUI.FlowConfiguration.Asset.Color getValue() {
        return this.value;
    }

    private AdaptyCustomColorAsset(AdaptyUI.FlowConfiguration.Asset.Color color) {
        super(null);
        this.value = color;
    }
}
