package p000;

import android.os.Build;
import android.widget.RemoteViews;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L92 {

    /* renamed from: a */
    public static final L92 f8458a = new L92();

    /* renamed from: a */
    public final void m4286a(RemoteViews remoteViews, int i, int i2) {
        AbstractC10379bz0.m10865q(remoteViews, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            remoteViews.setInt(i, "setGravity", i2);
            return;
        }
        throw new IllegalArgumentException(("setGravity is only available on SDK 31 and higher").toString());
    }
}
