package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.p007ui.internal.utils.VisualValue;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bBA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;", "", "layout", "Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;", "vAlign", "Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;", "padding", "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "dotSize", "", "spacing", C5126m4.i.f35949V, "Lcom/adapty/ui/internal/utils/VisualValue;", "selectedColor", "(Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;FFLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;)V", "getColor", "()Lcom/adapty/ui/internal/utils/VisualValue;", "getDotSize", "()F", "getLayout", "()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;", "getPadding", "()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "getSelectedColor", "getSpacing", "getVAlign", "()Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;", "Layout", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PagerIndicator {
    private final VisualValue color;
    private final float dotSize;
    private final Layout layout;
    private final EdgeEntities padding;
    private final VisualValue selectedColor;
    private final float spacing;
    private final VerticalAlign vAlign;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;", "", "(Ljava/lang/String;I)V", "STACKED", "OVERLAID", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum Layout {
        STACKED,
        OVERLAID
    }

    public PagerIndicator(Layout layout, VerticalAlign verticalAlign, EdgeEntities edgeEntities, float f, float f2, VisualValue visualValue, VisualValue visualValue2) {
        AbstractC10379bz0.m10865q(layout, "layout");
        AbstractC10379bz0.m10865q(verticalAlign, "vAlign");
        AbstractC10379bz0.m10865q(edgeEntities, "padding");
        this.layout = layout;
        this.vAlign = verticalAlign;
        this.padding = edgeEntities;
        this.dotSize = f;
        this.spacing = f2;
        this.color = visualValue;
        this.selectedColor = visualValue2;
    }

    public final VisualValue getColor() {
        return this.color;
    }

    public final float getDotSize() {
        return this.dotSize;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final EdgeEntities getPadding() {
        return this.padding;
    }

    public final VisualValue getSelectedColor() {
        return this.selectedColor;
    }

    public final float getSpacing() {
        return this.spacing;
    }

    public final VerticalAlign getVAlign() {
        return this.vAlign;
    }
}
