package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.WithinAppServiceConnection;
import java.util.concurrent.ScheduledFuture;

/* renamed from: com.google.firebase.messaging.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C3060c implements OnSuccessListener, Continuation, OnCompleteListener {

    /* renamed from: a */
    public final /* synthetic */ int f27369a;

    /* renamed from: b */
    public final /* synthetic */ Object f27370b;

    public /* synthetic */ C3060c(Object obj, int i) {
        this.f27369a = i;
        this.f27370b = obj;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f27369a) {
            case 2:
                WakeLockHolder.completeWakefulIntent((Intent) this.f27370b);
                break;
            case 3:
                ((WithinAppServiceConnection.BindRequest) this.f27370b).finish();
                break;
            default:
                ((ScheduledFuture) this.f27370b).cancel(false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((FirebaseMessaging) this.f27370b).lambda$new$4((TopicsSubscriber) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        String lambda$extractResponseWhenComplete$0;
        lambda$extractResponseWhenComplete$0 = ((GmsRpc) this.f27370b).lambda$extractResponseWhenComplete$0(task);
        return lambda$extractResponseWhenComplete$0;
    }
}
