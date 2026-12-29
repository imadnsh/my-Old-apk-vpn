package com.adapty.p007ui;

import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomFontAsset;", "Lcom/adapty/ui/AdaptyCustomAsset;", "value", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;)V", "getValue$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyCustomFontAsset extends AdaptyCustomAsset {
    private final AdaptyUI.FlowConfiguration.Asset.Font value;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomFontAsset$Companion;", "", "()V", "of", "Lcom/adapty/ui/AdaptyCustomFontAsset;", "font", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: of */
        public final AdaptyCustomFontAsset m11238of(AdaptyUI.FlowConfiguration.Asset.Font font) {
            AbstractC10379bz0.m10865q(font, "font");
            return new AdaptyCustomFontAsset(font);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyCustomFontAsset(AdaptyUI.FlowConfiguration.Asset.Font font) {
        super(null);
        AbstractC10379bz0.m10865q(font, "value");
        this.value = font;
    }

    /* renamed from: getValue$adapty_ui_release, reason: from getter */
    public final AdaptyUI.FlowConfiguration.Asset.Font getValue() {
        return this.value;
    }
}
