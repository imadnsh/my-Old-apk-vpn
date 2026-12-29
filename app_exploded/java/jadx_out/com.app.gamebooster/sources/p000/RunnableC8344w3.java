package p000;

import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: w3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC8344w3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f59489a;

    /* renamed from: b */
    public final /* synthetic */ ActionBarOverlayLayout f59490b;

    public /* synthetic */ RunnableC8344w3(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.f59489a = i;
        this.f59490b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f59489a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f59490b;
                actionBarOverlayLayout.m9389e();
                actionBarOverlayLayout.f20472w = actionBarOverlayLayout.f20453d.animate().translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setListener(actionBarOverlayLayout.f20473x);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f59490b;
                actionBarOverlayLayout2.m9389e();
                actionBarOverlayLayout2.f20472w = actionBarOverlayLayout2.f20453d.animate().translationY(-actionBarOverlayLayout2.f20453d.getHeight()).setListener(actionBarOverlayLayout2.f20473x);
                break;
        }
    }
}
