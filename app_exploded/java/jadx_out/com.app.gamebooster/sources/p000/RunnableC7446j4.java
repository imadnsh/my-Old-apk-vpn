package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustPlayStorePurchase;
import com.adjust.sdk.OnPurchaseVerificationFinishedListener;

/* renamed from: j4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7446j4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f49740a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f49741b;

    /* renamed from: c */
    public final /* synthetic */ AdjustPlayStorePurchase f49742c;

    /* renamed from: d */
    public final /* synthetic */ OnPurchaseVerificationFinishedListener f49743d;

    public /* synthetic */ RunnableC7446j4(ActivityHandler activityHandler, AdjustPlayStorePurchase adjustPlayStorePurchase, OnPurchaseVerificationFinishedListener onPurchaseVerificationFinishedListener, int i) {
        this.f49740a = i;
        this.f49741b = activityHandler;
        this.f49742c = adjustPlayStorePurchase;
        this.f49743d = onPurchaseVerificationFinishedListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49740a) {
            case 0:
                this.f49741b.lambda$verifyPlayStorePurchase$44(this.f49742c, this.f49743d);
                break;
            default:
                this.f49741b.lambda$verifyPlayStorePurchase$45(this.f49742c, this.f49743d);
                break;
        }
    }
}
