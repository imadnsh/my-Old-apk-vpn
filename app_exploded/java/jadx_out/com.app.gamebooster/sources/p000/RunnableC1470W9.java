package p000;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.core.domain.AndroidMissingContextInitFailure;

/* renamed from: W9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1470W9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f16764a;

    /* renamed from: b */
    public final /* synthetic */ IUnityAdsInitializationListener f16765b;

    public /* synthetic */ RunnableC1470W9(IUnityAdsInitializationListener iUnityAdsInitializationListener, int i) {
        this.f16764a = i;
        this.f16765b = iUnityAdsInitializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16764a) {
            case 0:
                AndroidMissingContextInitFailure.invoke$lambda$1$lambda$0(this.f16765b);
                break;
            default:
                this.f16765b.onInitializationComplete();
                break;
        }
    }
}
