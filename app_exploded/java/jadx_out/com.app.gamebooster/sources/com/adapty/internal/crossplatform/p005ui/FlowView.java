package com.adapty.internal.crossplatform.p005ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.adapty.p007ui.AdaptyFlowView;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.RunnableC1027PP;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fR\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/FlowView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LTi2;", "onAttachedToWindow", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "requestLayout", "Lcom/adapty/ui/AdaptyFlowView;", "flowView", "Lcom/adapty/ui/AdaptyFlowView;", "getFlowView$crossplatform_release", "()Lcom/adapty/ui/AdaptyFlowView;", "Ljava/lang/Runnable;", "doOnRequestLayout", "Ljava/lang/Runnable;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FlowView extends FrameLayout {
    private final Runnable doOnRequestLayout;
    private final AdaptyFlowView flowView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowView(Context context) {
        this(context, null, 0, 6, null);
        AbstractC10379bz0.m10865q(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doOnRequestLayout$lambda$1(FlowView flowView) {
        AbstractC10379bz0.m10865q(flowView, "this$0");
        if (flowView.isAttachedToWindow()) {
            flowView.measure(View.MeasureSpec.makeMeasureSpec(flowView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(flowView.getHeight(), 1073741824));
            flowView.layout(flowView.getLeft(), flowView.getTop(), flowView.getRight(), flowView.getBottom());
        }
    }

    /* renamed from: getFlowView$crossplatform_release, reason: from getter */
    public final AdaptyFlowView getFlowView() {
        return this.flowView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (isAttachedToWindow()) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        post(this.doOnRequestLayout);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC10379bz0.m10865q(context, "context");
    }

    public /* synthetic */ FlowView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC10379bz0.m10865q(context, "context");
        AdaptyFlowView adaptyFlowView = new AdaptyFlowView(context, attributeSet, 0, 4, null);
        adaptyFlowView.setId(View.generateViewId());
        adaptyFlowView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(adaptyFlowView);
        this.flowView = adaptyFlowView;
        this.doOnRequestLayout = new RunnableC1027PP(this, 14);
    }
}
