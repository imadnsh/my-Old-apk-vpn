package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustEvent;
import com.adjust.sdk.OnPurchaseVerificationFinishedListener;

/* renamed from: q4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7935q4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f55288a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f55289b;

    /* renamed from: c */
    public final /* synthetic */ AdjustEvent f55290c;

    /* renamed from: d */
    public final /* synthetic */ OnPurchaseVerificationFinishedListener f55291d;

    public /* synthetic */ RunnableC7935q4(ActivityHandler activityHandler, AdjustEvent adjustEvent, OnPurchaseVerificationFinishedListener onPurchaseVerificationFinishedListener, int i) {
        this.f55288a = i;
        this.f55289b = activityHandler;
        this.f55290c = adjustEvent;
        this.f55291d = onPurchaseVerificationFinishedListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f55288a) {
            case 0:
                this.f55289b.lambda$verifyAndTrackPlayStorePurchase$46(this.f55290c, this.f55291d);
                break;
            default:
                this.f55289b.lambda$verifyAndTrackPlayStorePurchase$47(this.f55290c, this.f55291d);
                break;
        }
    }
}
