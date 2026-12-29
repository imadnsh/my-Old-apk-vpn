package p000;

import io.invertase.firebase.messaging.NativeRNFBTurboMessaging;
import java.util.concurrent.Callable;

/* renamed from: pt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class CallableC7919pt implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f55159a;

    public /* synthetic */ CallableC7919pt(int i) {
        this.f55159a = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean lambda$isNotificationDelegationEnabled$2;
        switch (this.f55159a) {
            case 0:
                return null;
            default:
                lambda$isNotificationDelegationEnabled$2 = NativeRNFBTurboMessaging.lambda$isNotificationDelegationEnabled$2();
                return lambda$isNotificationDelegationEnabled$2;
        }
    }
}
