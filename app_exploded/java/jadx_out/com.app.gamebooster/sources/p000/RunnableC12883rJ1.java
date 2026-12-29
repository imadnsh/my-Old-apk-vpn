package p000;

import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;

/* renamed from: rJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC12883rJ1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f56059a;

    /* renamed from: b */
    public final /* synthetic */ RolloutsStateSubscriber f56060b;

    /* renamed from: c */
    public final /* synthetic */ RolloutsState f56061c;

    public /* synthetic */ RunnableC12883rJ1(RolloutsStateSubscriber rolloutsStateSubscriber, RolloutsState rolloutsState, int i) {
        this.f56059a = i;
        this.f56060b = rolloutsStateSubscriber;
        this.f56061c = rolloutsState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f56059a) {
            case 0:
                this.f56060b.onRolloutsStateChanged(this.f56061c);
                break;
            default:
                this.f56060b.onRolloutsStateChanged(this.f56061c);
                break;
        }
    }
}
