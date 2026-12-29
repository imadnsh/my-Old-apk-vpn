package com.adapty.p007ui.internal.p008ui;

import android.graphics.Shader;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.ShapeKt;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC1191Rq;
import p000.AbstractC12738qS1;

@Metadata(m32049d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u0010\u001a\u00060\fj\u0002`\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u001b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;", "LqS1;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;", "startGradient", "endGradient", "", ReactProgressBarViewManager.PROP_PROGRESS, "<init>", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)V", "LoV1;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "createShader-uvyYCjk", "(J)Landroid/graphics/Shader;", "createShader", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "F", "LRq;", "getStartBrush", "()LRq;", "startBrush", "getEndBrush", "endBrush", "getCrossFadeProgress", "()F", "crossFadeProgress", "", "isCrossFade", "()Z", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CrossFadeGradientBrush extends AbstractC12738qS1 {
    private final AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> endGradient;
    private final float progress;
    private final AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> startGradient;

    public CrossFadeGradientBrush(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite2, float f) {
        AbstractC10379bz0.m10865q(composite, "startGradient");
        AbstractC10379bz0.m10865q(composite2, "endGradient");
        this.startGradient = composite;
        this.endGradient = composite2;
        this.progress = f;
    }

    @Override // p000.AbstractC12738qS1
    /* renamed from: createShader-uvyYCjk */
    public Shader mo36438createShaderuvyYCjk(long size) {
        AbstractC1191Rq shader = ShapeKt.m36552toComposeFill(this.startGradient).getShader();
        AbstractC10379bz0.m10863o(shader, "null cannot be cast to non-null type androidx.compose.ui.graphics.ShaderBrush");
        return ((AbstractC12738qS1) shader).mo36438createShaderuvyYCjk(size);
    }

    /* renamed from: getCrossFadeProgress, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    public final AbstractC1191Rq getEndBrush() {
        return ShapeKt.m36552toComposeFill(this.endGradient).getShader();
    }

    public final AbstractC1191Rq getStartBrush() {
        return ShapeKt.m36552toComposeFill(this.startGradient).getShader();
    }

    public final boolean isCrossFade() {
        return true;
    }
}
