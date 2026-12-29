package p000;

import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import java.util.concurrent.Callable;

/* renamed from: rO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class CallableC8021rO implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f56105a;

    /* renamed from: b */
    public final /* synthetic */ DefaultHeartBeatController f56106b;

    public /* synthetic */ CallableC8021rO(DefaultHeartBeatController defaultHeartBeatController, int i) {
        this.f56105a = i;
        this.f56106b = defaultHeartBeatController;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String lambda$getHeartBeatsHeader$1;
        Void lambda$registerHeartBeat$0;
        switch (this.f56105a) {
            case 0:
                lambda$getHeartBeatsHeader$1 = this.f56106b.lambda$getHeartBeatsHeader$1();
                return lambda$getHeartBeatsHeader$1;
            default:
                lambda$registerHeartBeat$0 = this.f56106b.lambda$registerHeartBeat$0();
                return lambda$registerHeartBeat$0;
        }
    }
}
