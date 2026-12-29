package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;

/* renamed from: com.google.firebase.messaging.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C3058a implements SuccessContinuation, Continuation {

    /* renamed from: a */
    public final /* synthetic */ int f27364a;

    /* renamed from: b */
    public final /* synthetic */ String f27365b;

    public /* synthetic */ C3058a(String str, int i) {
        this.f27364a = i;
        this.f27365b = str;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Task lambda$subscribeToTopic$13;
        Task lambda$unsubscribeFromTopic$14;
        switch (this.f27364a) {
            case 0:
                lambda$subscribeToTopic$13 = FirebaseMessaging.lambda$subscribeToTopic$13(this.f27365b, (TopicsSubscriber) obj);
                return lambda$subscribeToTopic$13;
            default:
                lambda$unsubscribeFromTopic$14 = FirebaseMessaging.lambda$unsubscribeFromTopic$14(this.f27365b, (TopicsSubscriber) obj);
                return lambda$unsubscribeFromTopic$14;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        String lambda$registerInternal$3;
        lambda$registerInternal$3 = GmsRegistrationClient.lambda$registerInternal$3(this.f27365b, task);
        return lambda$registerInternal$3;
    }
}
