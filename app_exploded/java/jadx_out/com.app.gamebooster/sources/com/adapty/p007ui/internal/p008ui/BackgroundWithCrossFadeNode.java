package com.adapty.p007ui.internal.p008ui;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC11039g11;
import p000.AbstractC14007yB2;
import p000.C13697wJ0;
import p000.InterfaceC0499HW;
import p000.InterfaceC0562IW;
import p000.InterfaceC0683KE;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u001a\u0004\b\b\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;", "Lg11;", "LHW;", "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;", "crossFadeBrush", "LAS1;", "shape", "", "isDarkTheme", "<init>", "(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)V", "LKE;", "LTi2;", "draw", "(LKE;)V", "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;", "getCrossFadeBrush", "()Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;", "setCrossFadeBrush", "(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;)V", "LAS1;", "getShape", "()LAS1;", "setShape", "(LAS1;)V", "Z", "()Z", "setDarkTheme", "(Z)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class BackgroundWithCrossFadeNode extends AbstractC11039g11 implements InterfaceC0499HW {
    private CrossFadeGradientBrush crossFadeBrush;
    private boolean isDarkTheme;
    private AS1 shape;

    public BackgroundWithCrossFadeNode(CrossFadeGradientBrush crossFadeGradientBrush, AS1 as1, boolean z) {
        AbstractC10379bz0.m10865q(crossFadeGradientBrush, "crossFadeBrush");
        AbstractC10379bz0.m10865q(as1, "shape");
        this.crossFadeBrush = crossFadeGradientBrush;
        this.shape = as1;
        this.isDarkTheme = z;
    }

    @Override // p000.InterfaceC0499HW
    public void draw(InterfaceC0683KE interfaceC0683KE) {
        AbstractC10379bz0.m10865q(interfaceC0683KE, "<this>");
        long m36029f = this.isDarkTheme ? AbstractC14007yB2.m36029f(4279374354L) : AbstractC14007yB2.m36029f(4294309365L);
        float progress = 1.0f - this.crossFadeBrush.getProgress();
        float progress2 = this.crossFadeBrush.getProgress();
        InterfaceC0562IW.m3585l(interfaceC0683KE, m36029f, 0L, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        InterfaceC0562IW.m3586o0(interfaceC0683KE, this.crossFadeBrush.getStartBrush(), 0L, 0L, progress, null, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        InterfaceC0562IW.m3586o0(interfaceC0683KE, this.crossFadeBrush.getEndBrush(), 0L, 0L, progress2, null, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        ((C13697wJ0) interfaceC0683KE).m35344a();
    }

    public final CrossFadeGradientBrush getCrossFadeBrush() {
        return this.crossFadeBrush;
    }

    public final AS1 getShape() {
        return this.shape;
    }

    /* renamed from: isDarkTheme, reason: from getter */
    public final boolean getIsDarkTheme() {
        return this.isDarkTheme;
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onDensityChange() {
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onLayoutDirectionChange() {
    }

    @Override // p000.InterfaceC0499HW
    public /* bridge */ /* synthetic */ void onMeasureResultChanged() {
    }

    public final void setCrossFadeBrush(CrossFadeGradientBrush crossFadeGradientBrush) {
        AbstractC10379bz0.m10865q(crossFadeGradientBrush, "<set-?>");
        this.crossFadeBrush = crossFadeGradientBrush;
    }

    public final void setDarkTheme(boolean z) {
        this.isDarkTheme = z;
    }

    public final void setShape(AS1 as1) {
        AbstractC10379bz0.m10865q(as1, "<set-?>");
        this.shape = as1;
    }
}
