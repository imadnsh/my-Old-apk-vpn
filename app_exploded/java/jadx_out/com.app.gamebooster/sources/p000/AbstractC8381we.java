package p000;

import android.app.Notification;
import android.content.Context;
import android.graphics.Path;
import android.view.DisplayCutout;
import android.widget.EdgeEffect;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: we */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8381we {
    /* renamed from: a */
    public static EdgeEffect m35485a(Context context) {
        try {
            return new EdgeEffect(context, null);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    /* renamed from: b */
    public static Path m35486b(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }

    /* renamed from: c */
    public static float m35487c(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
    }

    /* renamed from: d */
    public static float m35488d(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
    }

    /* renamed from: e */
    public static void m35489e(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }
}
