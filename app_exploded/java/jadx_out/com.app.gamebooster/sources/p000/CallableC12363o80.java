package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.concurrent.Callable;

/* renamed from: o80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class CallableC12363o80 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f53774a;

    /* renamed from: b */
    public final /* synthetic */ FirebaseRemoteConfig f53775b;

    public /* synthetic */ CallableC12363o80(FirebaseRemoteConfig firebaseRemoteConfig, int i) {
        this.f53774a = i;
        this.f53775b = firebaseRemoteConfig;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Void lambda$reset$6;
        switch (this.f53774a) {
            case 0:
                lambda$reset$6 = this.f53775b.lambda$reset$6();
                return lambda$reset$6;
            default:
                return this.f53775b.getInfo();
        }
    }
}
