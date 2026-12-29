package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.Align;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\fJ\u000e\u0010\r\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000eJ\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/OverlayItem;", "", "align", "Lcom/adapty/ui/internal/ui/attributes/Align;", "content", "Lcom/adapty/ui/internal/ui/element/UIElement;", "(Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/UIElement;)V", "getAlign$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Align;", "getContent$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/UIElement;", "component1", "component1$adapty_ui_release", "component2", "component2$adapty_ui_release", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class OverlayItem {
    public static final int $stable = 0;
    private final Align align;
    private final UIElement content;

    public OverlayItem(Align align, UIElement uIElement) {
        AbstractC10379bz0.m10865q(align, "align");
        AbstractC10379bz0.m10865q(uIElement, "content");
        this.align = align;
        this.content = uIElement;
    }

    public static /* synthetic */ OverlayItem copy$default(OverlayItem overlayItem, Align align, UIElement uIElement, int i, Object obj) {
        if ((i & 1) != 0) {
            align = overlayItem.align;
        }
        if ((i & 2) != 0) {
            uIElement = overlayItem.content;
        }
        return overlayItem.copy(align, uIElement);
    }

    /* renamed from: component1$adapty_ui_release, reason: from getter */
    public final Align getAlign() {
        return this.align;
    }

    /* renamed from: component2$adapty_ui_release, reason: from getter */
    public final UIElement getContent() {
        return this.content;
    }

    public final OverlayItem copy(Align align, UIElement content) {
        AbstractC10379bz0.m10865q(align, "align");
        AbstractC10379bz0.m10865q(content, "content");
        return new OverlayItem(align, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayItem)) {
            return false;
        }
        OverlayItem overlayItem = (OverlayItem) other;
        return this.align == overlayItem.align && AbstractC10379bz0.m10859k(this.content, overlayItem.content);
    }

    public final Align getAlign$adapty_ui_release() {
        return this.align;
    }

    public final UIElement getContent$adapty_ui_release() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode() + (this.align.hashCode() * 31);
    }

    public String toString() {
        return "OverlayItem(align=" + this.align + ", content=" + this.content + ")";
    }
}
