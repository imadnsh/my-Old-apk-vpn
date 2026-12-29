package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* renamed from: com.google.firebase.messaging.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C3063f implements Continuation {

    /* renamed from: a */
    public final /* synthetic */ int f27376a;

    /* renamed from: b */
    public final /* synthetic */ GmsRegistrationClient f27377b;

    public /* synthetic */ C3063f(GmsRegistrationClient gmsRegistrationClient, int i) {
        this.f27376a = i;
        this.f27377b = gmsRegistrationClient;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task lambda$unregisterOverV1$5;
        Task lambda$register$2;
        switch (this.f27376a) {
            case 0:
                lambda$unregisterOverV1$5 = this.f27377b.lambda$unregisterOverV1$5(task);
                return lambda$unregisterOverV1$5;
            default:
                lambda$register$2 = this.f27377b.lambda$register$2(task);
                return lambda$register$2;
        }
    }
}
