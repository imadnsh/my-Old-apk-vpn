package com.ironsource.sdk.controller;

import android.os.Bundle;
import android.view.MotionEvent;
import com.ironsource.C5126m4;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class InterstitialActivity extends ControllerActivity {

    /* renamed from: A */
    private static final String f37326A = "InterstitialActivity";

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41167f, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.m24169i(f37326A, "onCreate");
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Logger.m24169i(f37326A, C5126m4.i.f35998w0);
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Logger.m24169i(f37326A, C5126m4.i.f36000x0);
    }
}
