package com.unity3d.ads.core.domain;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0087B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidViewCapturer;", "", "LKG;", "mainDispatcher", "Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;", "currentActivityDataSource", "", "sdkInt", "<init>", "(LKG;Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;I)V", "Landroid/view/View;", "Landroid/app/Activity;", "activity", "(Landroid/view/View;)Landroid/app/Activity;", AdaptyUiEventListener.VIEW, "Landroid/graphics/Bitmap;", "invoke", "(Landroid/view/View;LyF;)Ljava/lang/Object;", "LKG;", "Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;", "I", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidViewCapturer {
    private final CurrentActivityDataSource currentActivityDataSource;
    private final AbstractC0685KG mainDispatcher;
    private final int sdkInt;

    public AndroidViewCapturer(AbstractC0685KG abstractC0685KG, CurrentActivityDataSource currentActivityDataSource, int i) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "mainDispatcher");
        this.mainDispatcher = abstractC0685KG;
        this.currentActivityDataSource = currentActivityDataSource;
        this.sdkInt = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity activity(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    @TargetApi(26)
    public final Object invoke(View view, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(this.mainDispatcher, new AndroidViewCapturer$invoke$2(this, view, null), interfaceC8489yF);
    }

    public /* synthetic */ AndroidViewCapturer(AbstractC0685KG abstractC0685KG, CurrentActivityDataSource currentActivityDataSource, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0685KG, (i2 & 2) != 0 ? null : currentActivityDataSource, (i2 & 4) != 0 ? Build.VERSION.SDK_INT : i);
    }
}
