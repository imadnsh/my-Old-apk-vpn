package p000;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;

/* renamed from: sO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C8098sO implements ComponentFactory {

    /* renamed from: a */
    public final /* synthetic */ int f56954a;

    /* renamed from: b */
    public final /* synthetic */ Qualified f56955b;

    public /* synthetic */ C8098sO(Qualified qualified, int i) {
        this.f56954a = i;
        this.f56955b = qualified;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        DefaultHeartBeatController lambda$component$3;
        FirebaseMessaging lambda$getComponents$0;
        RemoteConfigComponent lambda$getComponents$02;
        switch (this.f56954a) {
            case 0:
                lambda$component$3 = DefaultHeartBeatController.lambda$component$3(this.f56955b, componentContainer);
                return lambda$component$3;
            case 1:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(this.f56955b, componentContainer);
                return lambda$getComponents$0;
            default:
                lambda$getComponents$02 = RemoteConfigRegistrar.lambda$getComponents$0(this.f56955b, componentContainer);
                return lambda$getComponents$02;
        }
    }
}
