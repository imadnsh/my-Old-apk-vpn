package p000;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class Yi2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18792a;

    /* renamed from: b */
    public final /* synthetic */ IUnityAdsInitializationListener f18793b;

    /* renamed from: c */
    public final /* synthetic */ Throwable f18794c;

    public /* synthetic */ Yi2(IUnityAdsInitializationListener iUnityAdsInitializationListener, Throwable th, int i) {
        this.f18792a = i;
        this.f18793b = iUnityAdsInitializationListener;
        this.f18794c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18792a) {
            case 0:
                UnityAds.initialize$lambda$9$lambda$8$lambda$7(this.f18793b, this.f18794c);
                break;
            default:
                UnityAds.initialize$lambda$4$lambda$3$lambda$2(this.f18793b, this.f18794c);
                break;
        }
    }
}
