package com.vungle.ads.internal.p022ui;

import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import kotlin.Metadata;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/vungle/ads/internal/ui/VungleActivity;", "Lcom/vungle/ads/internal/ui/l;", "<init>", "()V", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VungleActivity extends AbstractActivityC6310l {
    @Override // com.vungle.ads.internal.p022ui.AbstractActivityC6310l, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41165d, me);
        return super.dispatchTouchEvent(me);
    }
}
