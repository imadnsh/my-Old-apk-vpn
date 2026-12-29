package p000;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: n80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C12200n80 implements Continuation, SuccessContinuation {

    /* renamed from: a */
    public final /* synthetic */ FirebaseRemoteConfig f52955a;

    public /* synthetic */ C12200n80(FirebaseRemoteConfig firebaseRemoteConfig) {
        this.f52955a = firebaseRemoteConfig;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Task lambda$fetchAndActivate$1;
        lambda$fetchAndActivate$1 = this.f52955a.lambda$fetchAndActivate$1((Void) obj);
        return lambda$fetchAndActivate$1;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean processActivatePutTask;
        processActivatePutTask = this.f52955a.processActivatePutTask(task);
        return Boolean.valueOf(processActivatePutTask);
    }
}
