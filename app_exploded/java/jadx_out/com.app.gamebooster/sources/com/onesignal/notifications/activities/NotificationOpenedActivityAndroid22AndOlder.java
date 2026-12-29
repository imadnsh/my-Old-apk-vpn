package com.onesignal.notifications.activities;

import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/onesignal/notifications/activities/NotificationOpenedActivityAndroid22AndOlder;", "Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;", "()V", "com.onesignal.notifications"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NotificationOpenedActivityAndroid22AndOlder extends NotificationOpenedActivityBase {
    @Override // com.onesignal.notifications.activities.NotificationOpenedActivityBase, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, "com.onesignal", me);
        return super.dispatchTouchEvent(me);
    }
}
