package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.view.MotionEvent;
import com.applovin.impl.C2648m5;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import java.util.List;

/* renamed from: iD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C6745iD implements SuccessContinuation, Continuation, InterfaceC9418Oe0 {

    /* renamed from: a */
    public final /* synthetic */ boolean f46992a;

    /* renamed from: b */
    public final /* synthetic */ Object f46993b;

    /* renamed from: c */
    public final /* synthetic */ Object f46994c;

    public /* synthetic */ C6745iD(ConfigCacheClient configCacheClient, boolean z, ConfigContainer configContainer) {
        this.f46993b = configCacheClient;
        this.f46992a = z;
        this.f46994c = configContainer;
    }

    @Override // p000.InterfaceC9418Oe0
    public Object apply(Object obj) {
        List m14265a;
        m14265a = ((AbstractC2770b) this.f46993b).m14265a((MotionEvent) this.f46994c, this.f46992a, (C2648m5) obj);
        return m14265a;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Task lambda$put$1;
        lambda$put$1 = ((ConfigCacheClient) this.f46993b).lambda$put$1(this.f46992a, (ConfigContainer) this.f46994c, (Void) obj);
        return lambda$put$1;
    }

    public /* synthetic */ C6745iD(Object obj, Parcelable parcelable, boolean z) {
        this.f46993b = obj;
        this.f46994c = parcelable;
        this.f46992a = z;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Task lambda$startMessagingService$2;
        lambda$startMessagingService$2 = FcmBroadcastProcessor.lambda$startMessagingService$2((Context) this.f46993b, (Intent) this.f46994c, this.f46992a, task);
        return lambda$startMessagingService$2;
    }
}
