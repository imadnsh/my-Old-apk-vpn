package p000;

import com.adjust.sdk.AttributionHandler;

/* renamed from: uj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC8255uj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f58623a;

    /* renamed from: b */
    public final /* synthetic */ AttributionHandler f58624b;

    public /* synthetic */ RunnableC8255uj(AttributionHandler attributionHandler, int i) {
        this.f58623a = i;
        this.f58624b = attributionHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f58623a) {
            case 0:
                this.f58624b.sendAttributionRequest();
                break;
            case 1:
                AttributionHandler attributionHandler = this.f58624b;
                attributionHandler.lastInitiatedBy = "sdk";
                attributionHandler.getAttributionI(0L);
                break;
            default:
                this.f58624b.sendAttributionRequestI();
                break;
        }
    }
}
