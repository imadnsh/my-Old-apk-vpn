package p000;

import com.applovin.impl.AbstractC2850x2;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class YA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18321a;

    /* renamed from: b */
    public final /* synthetic */ AppLovinBidTokenCollectionListener f18322b;

    /* renamed from: c */
    public final /* synthetic */ String f18323c;

    public /* synthetic */ YA2(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str, int i) {
        this.f18321a = i;
        this.f18322b = appLovinBidTokenCollectionListener;
        this.f18323c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18321a) {
            case 0:
                AbstractC2850x2.m15610c(this.f18322b, this.f18323c);
                break;
            default:
                AbstractC2850x2.m15619d(this.f18322b, this.f18323c);
                break;
        }
    }
}
