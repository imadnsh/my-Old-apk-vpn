package p000;

import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinSdk;

/* renamed from: kA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC11719kA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f50676a;

    /* renamed from: b */
    public final /* synthetic */ C2782l f50677b;

    /* renamed from: c */
    public final /* synthetic */ AppLovinSdk.SdkInitializationListener f50678c;

    public /* synthetic */ RunnableC11719kA2(C2782l c2782l, AppLovinSdk.SdkInitializationListener sdkInitializationListener, int i) {
        this.f50676a = i;
        this.f50677b = c2782l;
        this.f50678c = sdkInitializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f50676a) {
            case 0:
                this.f50677b.m14582a(this.f50678c);
                break;
            default:
                this.f50677b.m14587b(this.f50678c);
                break;
        }
    }
}
