package p000;

import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.messaging.FirebaseMessaging;

/* renamed from: k80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C11711k80 implements FirebaseInstanceIdInternal.NewTokenListener, OnSuccessListener {

    /* renamed from: a */
    public final /* synthetic */ int f50622a;

    /* renamed from: b */
    public final /* synthetic */ FirebaseMessaging f50623b;

    public /* synthetic */ C11711k80(FirebaseMessaging firebaseMessaging, int i) {
        this.f50622a = i;
        this.f50623b = firebaseMessaging;
    }

    @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal.NewTokenListener
    public void onNewToken(String str) {
        this.f50623b.lambda$new$1(str);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f50622a) {
            case 1:
                this.f50623b.lambda$setNotificationDelegationEnabled$7((Void) obj);
                break;
            default:
                this.f50623b.lambda$handleProxiedNotificationData$6((CloudMessage) obj);
                break;
        }
    }
}
