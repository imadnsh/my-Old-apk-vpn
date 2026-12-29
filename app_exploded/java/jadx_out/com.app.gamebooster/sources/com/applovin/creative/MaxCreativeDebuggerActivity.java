package com.applovin.creative;

import android.view.MotionEvent;
import com.applovin.impl.AbstractActivityC2554d1;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MaxCreativeDebuggerActivity extends AbstractActivityC2554d1 {
    @Override // com.applovin.impl.AbstractActivityC2554d1, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }
}
