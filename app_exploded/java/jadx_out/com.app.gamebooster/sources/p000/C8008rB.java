package p000;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.heartbeatinfo.HeartBeatInfoStorage;
import com.google.firebase.inject.Provider;
import com.google.firebase.internal.DataCollectionConfigStorage;

/* renamed from: rB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C8008rB implements Provider {

    /* renamed from: a */
    public final /* synthetic */ int f55994a;

    /* renamed from: b */
    public final /* synthetic */ Object f55995b;

    /* renamed from: c */
    public final /* synthetic */ Object f55996c;

    public /* synthetic */ C8008rB(int i, Object obj, Object obj2) {
        this.f55994a = i;
        this.f55995b = obj;
        this.f55996c = obj2;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        Object lambda$discoverComponents$0;
        HeartBeatInfoStorage lambda$new$2;
        DataCollectionConfigStorage lambda$new$0;
        switch (this.f55994a) {
            case 0:
                lambda$discoverComponents$0 = ((ComponentRuntime) this.f55995b).lambda$discoverComponents$0((Component) this.f55996c);
                return lambda$discoverComponents$0;
            case 1:
                lambda$new$2 = DefaultHeartBeatController.lambda$new$2((Context) this.f55995b, (String) this.f55996c);
                return lambda$new$2;
            default:
                lambda$new$0 = ((FirebaseApp) this.f55995b).lambda$new$0((Context) this.f55996c);
                return lambda$new$0;
        }
    }
}
