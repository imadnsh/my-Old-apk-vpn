package p000;

import android.graphics.Outline;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DA1 extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ int f2496a;

    /* renamed from: b */
    public final /* synthetic */ float f2497b;

    /* renamed from: c */
    public final /* synthetic */ float f2498c;

    /* renamed from: d */
    public final /* synthetic */ float f2499d;

    /* renamed from: e */
    public final /* synthetic */ float f2500e;

    public /* synthetic */ DA1(float f, float f2, float f3, float f4, int i) {
        this.f2496a = i;
        this.f2497b = f;
        this.f2498c = f2;
        this.f2499d = f3;
        this.f2500e = f4;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i = this.f2496a;
        float f = this.f2500e;
        float f2 = this.f2499d;
        float f3 = this.f2498c;
        float f4 = this.f2497b;
        switch (i) {
            case 0:
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                Path path = new Path();
                path.addRoundRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, view.getWidth(), view.getHeight(), new float[]{f4, f4, f3, f3, f2, f2, f, f}, Path.Direction.CW);
                if (Build.VERSION.SDK_INT < 30) {
                    if (outline != null) {
                        outline.setConvexPath(path);
                        break;
                    }
                } else if (outline != null) {
                    outline.setPath(path);
                    break;
                }
                break;
            case 1:
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                Path path2 = new Path();
                path2.addRoundRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, view.getWidth(), view.getHeight(), new float[]{f4, f4, f3, f3, f2, f2, f, f}, Path.Direction.CW);
                if (Build.VERSION.SDK_INT < 30) {
                    if (outline != null) {
                        outline.setConvexPath(path2);
                        break;
                    }
                } else if (outline != null) {
                    outline.setPath(path2);
                    break;
                }
                break;
            default:
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                Path path3 = new Path();
                path3.addRoundRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, view.getWidth(), view.getHeight(), new float[]{f4, f4, f3, f3, f2, f2, f, f}, Path.Direction.CW);
                if (Build.VERSION.SDK_INT < 30) {
                    if (outline != null) {
                        outline.setConvexPath(path3);
                        break;
                    }
                } else if (outline != null) {
                    outline.setPath(path3);
                    break;
                }
                break;
        }
    }
}
