package com.applovin.mediation;

import android.view.MotionEvent;
import com.applovin.impl.mediation.debugger.p010ui.testmode.AbstractActivityC2679a;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class MaxDebuggerMultiAdActivity extends AbstractActivityC2679a {
    @Override // com.applovin.impl.mediation.debugger.p010ui.testmode.AbstractActivityC2679a, com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }
}
