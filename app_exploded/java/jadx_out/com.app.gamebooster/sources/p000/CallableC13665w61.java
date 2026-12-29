package p000;

import io.invertase.firebase.messaging.NativeRNFBTurboMessaging;
import java.util.concurrent.Callable;

/* renamed from: w61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class CallableC13665w61 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f59532a;

    /* renamed from: b */
    public final /* synthetic */ boolean f59533b;

    public /* synthetic */ CallableC13665w61(boolean z, int i) {
        this.f59532a = i;
        this.f59533b = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$setDeliveryMetricsExportToBigQuery$16;
        Object lambda$setAutoInitEnabled$0;
        Object lambda$setNotificationDelegationEnabled$4;
        switch (this.f59532a) {
            case 0:
                lambda$setDeliveryMetricsExportToBigQuery$16 = NativeRNFBTurboMessaging.lambda$setDeliveryMetricsExportToBigQuery$16(this.f59533b);
                return lambda$setDeliveryMetricsExportToBigQuery$16;
            case 1:
                lambda$setAutoInitEnabled$0 = NativeRNFBTurboMessaging.lambda$setAutoInitEnabled$0(this.f59533b);
                return lambda$setAutoInitEnabled$0;
            default:
                lambda$setNotificationDelegationEnabled$4 = NativeRNFBTurboMessaging.lambda$setNotificationDelegationEnabled$4(this.f59533b);
                return lambda$setNotificationDelegationEnabled$4;
        }
    }
}
