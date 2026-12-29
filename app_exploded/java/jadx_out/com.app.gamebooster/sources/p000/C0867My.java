package p000;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: My */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0867My extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ int f9774a;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.f9774a) {
            case 0:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                return;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                return;
            case 2:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                return;
            case 3:
                if (!(view instanceof Rn2) || (outline2 = ((Rn2) view).f13360e) == null) {
                    return;
                }
                outline.set(outline2);
                return;
            default:
                AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                GD0.m2537s(view);
                throw null;
        }
    }
}
