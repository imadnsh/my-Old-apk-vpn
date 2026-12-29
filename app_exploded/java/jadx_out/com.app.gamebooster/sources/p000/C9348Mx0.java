package p000;

import android.content.Context;
import android.content.Intent;
import com.onesignal.notifications.activities.NotificationOpenedActivity;

/* renamed from: Mx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9348Mx0 {

    /* renamed from: a */
    public final Context f9762a;

    public C9348Mx0(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f9762a = context;
    }

    /* renamed from: a */
    public final Intent m4862a(int i) {
        Intent addFlags = new Intent(this.f9762a, (Class<?>) NotificationOpenedActivity.class).putExtra("androidNotificationId", i).addFlags(603979776);
        AbstractC10379bz0.m10864p(addFlags, "addFlags(...)");
        return addFlags;
    }
}
