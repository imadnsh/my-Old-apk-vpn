package p000;

import com.google.firebase.messaging.FirebaseMessaging;
import io.invertase.firebase.messaging.NativeRNFBTurboMessaging;
import java.util.concurrent.Callable;

/* renamed from: v61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class CallableC13502v61 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f58848a;

    /* renamed from: b */
    public final /* synthetic */ FirebaseMessaging f58849b;

    public /* synthetic */ CallableC13502v61(FirebaseMessaging firebaseMessaging, int i) {
        this.f58848a = i;
        this.f58849b = firebaseMessaging;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$deleteToken$8;
        String lambda$getToken$6;
        switch (this.f58848a) {
            case 0:
                lambda$deleteToken$8 = NativeRNFBTurboMessaging.lambda$deleteToken$8(this.f58849b);
                return lambda$deleteToken$8;
            default:
                lambda$getToken$6 = NativeRNFBTurboMessaging.lambda$getToken$6(this.f58849b);
                return lambda$getToken$6;
        }
    }
}
