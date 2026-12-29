package com.adapty.p007ui.internal.utils;

import com.adapty.p007ui.internal.p008ui.attributes.Align;
import com.adapty.p007ui.internal.p008ui.attributes.Offset;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/ContentWrapper;", "", "content", "Lcom/adapty/ui/internal/ui/element/UIElement;", "contentAlign", "Lcom/adapty/ui/internal/ui/attributes/Align;", "wrapperProps", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "offset", "Lcom/adapty/ui/internal/ui/attributes/Offset;", "(Lcom/adapty/ui/internal/ui/element/UIElement;Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Offset;)V", "getContent", "()Lcom/adapty/ui/internal/ui/element/UIElement;", "getContentAlign", "()Lcom/adapty/ui/internal/ui/attributes/Align;", "getOffset", "()Lcom/adapty/ui/internal/ui/attributes/Offset;", "getWrapperProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ContentWrapper {
    private final UIElement content;
    private final Align contentAlign;
    private final Offset offset;
    private final BaseProps wrapperProps;

    public ContentWrapper(UIElement uIElement, Align align, BaseProps baseProps, Offset offset) {
        AbstractC10379bz0.m10865q(uIElement, "content");
        AbstractC10379bz0.m10865q(align, "contentAlign");
        this.content = uIElement;
        this.contentAlign = align;
        this.wrapperProps = baseProps;
        this.offset = offset;
    }

    public final UIElement getContent() {
        return this.content;
    }

    public final Align getContentAlign() {
        return this.contentAlign;
    }

    public final Offset getOffset() {
        return this.offset;
    }

    public final BaseProps getWrapperProps() {
        return this.wrapperProps;
    }
}
