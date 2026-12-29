package p000;

import com.adjust.sdk.PurchaseVerificationHandler;

/* renamed from: lv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC11999lv1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f51949a;

    /* renamed from: b */
    public final /* synthetic */ PurchaseVerificationHandler f51950b;

    public /* synthetic */ RunnableC11999lv1(PurchaseVerificationHandler purchaseVerificationHandler, int i) {
        this.f51949a = i;
        this.f51950b = purchaseVerificationHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f51949a) {
            case 0:
                this.f51950b.sendNextPurchaseVerificationPackageI();
                break;
            default:
                PurchaseVerificationHandler purchaseVerificationHandler = this.f51950b;
                purchaseVerificationHandler.lastPackageRetryInMilli = 0L;
                purchaseVerificationHandler.sendNextPurchaseVerificationPackage();
                break;
        }
    }
}
