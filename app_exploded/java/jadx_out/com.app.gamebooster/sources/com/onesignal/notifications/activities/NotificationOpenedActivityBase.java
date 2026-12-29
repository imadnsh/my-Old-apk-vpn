package com.onesignal.notifications.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C8663Ae1;
import p000.C9679Ta1;
import p000.InterfaceC9851We1;
import p000.LV1;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;", "Landroid/app/Activity;", "LWe1;", "<init>", "()V", "com.onesignal.notifications"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class NotificationOpenedActivityBase extends Activity implements InterfaceC9851We1 {
    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, "com.onesignal", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C8663Ae1.f381a.getClass();
        C8663Ae1.m260d();
        LV1.m4384h0(new C9679Ta1(this, null), false);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC10379bz0.m10865q(intent, "intent");
        super.onNewIntent(intent);
        C8663Ae1.f381a.getClass();
        C8663Ae1.m260d();
        LV1.m4384h0(new C9679Ta1(this, null), false);
    }
}
