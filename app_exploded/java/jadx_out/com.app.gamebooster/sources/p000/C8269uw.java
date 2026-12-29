package p000;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: uw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8269uw extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ Chip f58725a;

    public C8269uw(Chip chip) {
        this.f58725a = chip;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        C8468xw c8468xw = this.f58725a.f27084e;
        if (c8468xw != null) {
            c8468xw.getOutline(outline);
        } else {
            outline.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }
}
