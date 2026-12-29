package p000;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;

/* renamed from: ft2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11016ft2 extends AbstractC14007yB2 {

    /* renamed from: i */
    public final /* synthetic */ int f45260i;

    /* renamed from: j */
    public final /* synthetic */ C11342ht2 f45261j;

    public /* synthetic */ C11016ft2(C11342ht2 c11342ht2, int i) {
        this.f45260i = i;
        this.f45261j = c11342ht2;
    }

    @Override // p000.Mo2
    /* renamed from: c */
    public final void mo4826c() {
        View view;
        int i = this.f45260i;
        C11342ht2 c11342ht2 = this.f45261j;
        switch (i) {
            case 0:
                if (c11342ht2.f46666K && (view = c11342ht2.f46658C) != null) {
                    view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    c11342ht2.f46679z.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                c11342ht2.f46679z.setVisibility(8);
                c11342ht2.f46679z.setTransitioning(false);
                c11342ht2.f46670O = null;
                C10251bA2 c10251bA2 = c11342ht2.f46662G;
                if (c10251bA2 != null) {
                    c10251bA2.m10604P(c11342ht2.f46661F);
                    c11342ht2.f46661F = null;
                    c11342ht2.f46662G = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = c11342ht2.f46678y;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    AbstractC12302nn2.m32815c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                c11342ht2.f46670O = null;
                c11342ht2.f46679z.requestLayout();
                break;
        }
    }
}
