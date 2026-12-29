package p000;

import com.unity3d.ads.IUnityAdsTokenListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class Xi2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f17934a;

    /* renamed from: b */
    public final /* synthetic */ IUnityAdsTokenListener f17935b;

    public /* synthetic */ Xi2(IUnityAdsTokenListener iUnityAdsTokenListener, int i) {
        this.f17934a = i;
        this.f17935b = iUnityAdsTokenListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17934a) {
            case 0:
                this.f17935b.onUnityAdsTokenReady(null);
                break;
            default:
                this.f17935b.onUnityAdsTokenReady(null);
                break;
        }
    }
}
