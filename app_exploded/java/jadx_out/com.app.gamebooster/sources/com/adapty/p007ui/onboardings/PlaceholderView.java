package com.adapty.p007ui.onboardings;

import android.view.View;
import android.widget.ProgressBar;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/onboardings/PlaceholderView;", "", AdaptyUiEventListener.VIEW, "Landroid/view/View;", "(Landroid/view/View;)V", "getView", "()Landroid/view/View;", "Custom", "Default", "Lcom/adapty/ui/onboardings/PlaceholderView$Custom;", "Lcom/adapty/ui/onboardings/PlaceholderView$Default;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
abstract class PlaceholderView {
    private final View view;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/onboardings/PlaceholderView$Custom;", "Lcom/adapty/ui/onboardings/PlaceholderView;", AdaptyUiEventListener.VIEW, "Landroid/view/View;", "(Landroid/view/View;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Custom extends PlaceholderView {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Custom(View view) {
            super(view, null);
            AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/onboardings/PlaceholderView$Default;", "Lcom/adapty/ui/onboardings/PlaceholderView;", "progressBar", "Landroid/widget/ProgressBar;", "(Landroid/widget/ProgressBar;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Default extends PlaceholderView {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Default(ProgressBar progressBar) {
            super(progressBar, null);
            AbstractC10379bz0.m10865q(progressBar, "progressBar");
        }
    }

    public /* synthetic */ PlaceholderView(View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(view);
    }

    public final View getView() {
        return this.view;
    }

    private PlaceholderView(View view) {
        this.view = view;
    }
}
