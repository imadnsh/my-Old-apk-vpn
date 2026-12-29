package p000;

import android.content.Context;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.concurrent.Callable;

/* renamed from: bj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class CallableC10333bj2 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f21978a;

    /* renamed from: b */
    public final /* synthetic */ long f21979b;

    /* renamed from: c */
    public final /* synthetic */ Object f21980c;

    public /* synthetic */ CallableC10333bj2(Object obj, long j, int i) {
        this.f21978a = i;
        this.f21980c = obj;
        this.f21979b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f21978a) {
            case 0:
                FirebaseAnalytics.getInstance((Context) ((C10496cj2) this.f21980c).f6811b).setSessionTimeoutDuration(this.f21979b);
                break;
            default:
                FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance((FirebaseApp) this.f21980c);
                long j = this.f21979b;
                Tasks.await(j == -1 ? firebaseRemoteConfig.fetch() : firebaseRemoteConfig.fetch(j));
                break;
        }
        return null;
    }
}
