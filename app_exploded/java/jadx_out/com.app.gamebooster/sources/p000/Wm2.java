package p000;

import android.view.Surface;
import androidx.media3.common.util.Log;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Wm2 {
    /* renamed from: a */
    public static void m8014a(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : 1);
        } catch (IllegalStateException e) {
            Log.m10129e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }
}
