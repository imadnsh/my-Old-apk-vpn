package p000;

import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import androidx.media3.common.SimpleBasePlayer;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: qU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C12742qU1 implements SimpleBasePlayer.PositionSupplier {

    /* renamed from: a */
    public final /* synthetic */ long f55618a;

    public /* synthetic */ C12742qU1(long j) {
        this.f55618a = j;
    }

    /* renamed from: c */
    public void m33537c(QU1 qu1) {
        ViewGroup mo30029i = ((C11250hJ1) qu1.f12499a).mo30029i();
        mo30029i.animate().setDuration(this.f55618a).alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setInterpolator(new AccelerateInterpolator()).withEndAction(new QI1(11, qu1, mo30029i)).start();
    }

    @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
    public long get() {
        long lambda$getConstant$0;
        lambda$getConstant$0 = SimpleBasePlayer.PositionSupplier.lambda$getConstant$0(this.f55618a);
        return lambda$getConstant$0;
    }
}
