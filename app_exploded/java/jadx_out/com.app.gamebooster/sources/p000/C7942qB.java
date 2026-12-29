package p000;

import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.inject.Provider;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: qB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7942qB implements Provider {

    /* renamed from: a */
    public final /* synthetic */ int f55377a;

    public /* synthetic */ C7942qB(int i) {
        this.f55377a = i;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        ScheduledExecutorService lambda$static$0;
        ScheduledExecutorService lambda$static$1;
        ScheduledExecutorService lambda$static$2;
        ScheduledExecutorService lambda$static$3;
        InterfaceC13582ve2 lambda$clearTransportFactoryForTest$15;
        InterfaceC13582ve2 lambda$static$02;
        AnalyticsConnector lambda$getFetchHandler$0;
        switch (this.f55377a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                lambda$static$0 = ExecutorsRegistrar.lambda$static$0();
                return lambda$static$0;
            case 2:
                lambda$static$1 = ExecutorsRegistrar.lambda$static$1();
                return lambda$static$1;
            case 3:
                lambda$static$2 = ExecutorsRegistrar.lambda$static$2();
                return lambda$static$2;
            case 4:
                lambda$static$3 = ExecutorsRegistrar.lambda$static$3();
                return lambda$static$3;
            case 5:
                lambda$clearTransportFactoryForTest$15 = FirebaseMessaging.lambda$clearTransportFactoryForTest$15();
                return lambda$clearTransportFactoryForTest$15;
            case 6:
                lambda$static$02 = FirebaseMessaging.lambda$static$0();
                return lambda$static$02;
            default:
                lambda$getFetchHandler$0 = RemoteConfigComponent.lambda$getFetchHandler$0();
                return lambda$getFetchHandler$0;
        }
    }
}
