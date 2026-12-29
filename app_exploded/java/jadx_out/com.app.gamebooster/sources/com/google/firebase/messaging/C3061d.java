package com.google.firebase.messaging;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.RequestDeduplicator;
import com.google.firebase.messaging.Store;

/* renamed from: com.google.firebase.messaging.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C3061d implements SuccessContinuation, RequestDeduplicator.GetTokenRequest {

    /* renamed from: a */
    public final /* synthetic */ FirebaseMessaging f27371a;

    /* renamed from: b */
    public final /* synthetic */ String f27372b;

    /* renamed from: c */
    public final /* synthetic */ boolean f27373c;

    /* renamed from: d */
    public final /* synthetic */ Store.Token f27374d;

    public /* synthetic */ C3061d(FirebaseMessaging firebaseMessaging, String str, boolean z, Store.Token token) {
        this.f27371a = firebaseMessaging;
        this.f27372b = str;
        this.f27373c = z;
        this.f27374d = token;
    }

    @Override // com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest
    public Task start() {
        Task lambda$blockingRegister$17;
        lambda$blockingRegister$17 = this.f27371a.lambda$blockingRegister$17(this.f27372b, this.f27373c, this.f27374d);
        return lambda$blockingRegister$17;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Task lambda$blockingRegister$16;
        lambda$blockingRegister$16 = this.f27371a.lambda$blockingRegister$16(this.f27372b, this.f27373c, this.f27374d, (String) obj);
        return lambda$blockingRegister$16;
    }
}
