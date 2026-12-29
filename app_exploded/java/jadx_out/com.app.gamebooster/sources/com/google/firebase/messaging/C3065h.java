package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ExecutorService;

/* renamed from: com.google.firebase.messaging.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C3065h implements Continuation {

    /* renamed from: a */
    public final /* synthetic */ int f27381a;

    /* renamed from: b */
    public final /* synthetic */ GmsRegistrationClient f27382b;

    /* renamed from: c */
    public final /* synthetic */ ExecutorService f27383c;

    public /* synthetic */ C3065h(GmsRegistrationClient gmsRegistrationClient, ExecutorService executorService, int i) {
        this.f27381a = i;
        this.f27382b = gmsRegistrationClient;
        this.f27383c = executorService;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task lambda$fetchFidCredentials$1;
        switch (this.f27381a) {
            case 0:
                lambda$fetchFidCredentials$1 = this.f27382b.lambda$fetchFidCredentials$1(this.f27383c, task);
                return lambda$fetchFidCredentials$1;
            default:
                return this.f27382b.lambda$registerInternal$4(this.f27383c, task);
        }
    }
}
