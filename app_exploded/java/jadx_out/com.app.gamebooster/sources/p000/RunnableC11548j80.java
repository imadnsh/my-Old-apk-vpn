package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;

/* renamed from: j80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC11548j80 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f49819a;

    /* renamed from: b */
    public final /* synthetic */ FirebaseMessaging f49820b;

    /* renamed from: c */
    public final /* synthetic */ TaskCompletionSource f49821c;

    public /* synthetic */ RunnableC11548j80(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource, int i) {
        this.f49819a = i;
        this.f49820b = firebaseMessaging;
        this.f49821c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49819a) {
            case 0:
                this.f49820b.lambda$deleteToken$10(this.f49821c);
                break;
            case 1:
                this.f49820b.lambda$deleteToken$11(this.f49821c);
                break;
            case 2:
                this.f49820b.lambda$register$9(this.f49821c);
                break;
            default:
                this.f49820b.lambda$getToken$8(this.f49821c);
                break;
        }
    }
}
