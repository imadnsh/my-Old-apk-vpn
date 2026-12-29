package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* renamed from: com.google.firebase.messaging.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C3064g implements Continuation {

    /* renamed from: a */
    public final /* synthetic */ int f27378a;

    /* renamed from: b */
    public final /* synthetic */ String f27379b;

    /* renamed from: c */
    public final /* synthetic */ Object f27380c;

    public /* synthetic */ C3064g(Object obj, int i, String str) {
        this.f27378a = i;
        this.f27380c = obj;
        this.f27379b = str;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task lambda$getOrStartGetTokenRequest$0;
        switch (this.f27378a) {
            case 0:
                return ((GmsRegistrationClient) this.f27380c).lambda$fetchFidCredentials$0(this.f27379b, task);
            default:
                lambda$getOrStartGetTokenRequest$0 = ((RequestDeduplicator) this.f27380c).lambda$getOrStartGetTokenRequest$0(this.f27379b, task);
                return lambda$getOrStartGetTokenRequest$0;
        }
    }
}
