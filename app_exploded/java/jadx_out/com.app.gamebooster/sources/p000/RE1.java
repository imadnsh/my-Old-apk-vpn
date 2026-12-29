package p000;

import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RE1 implements LifecycleEventListener {

    /* renamed from: a */
    public final /* synthetic */ RunnableC10740eA1 f12963a;

    /* renamed from: b */
    public final /* synthetic */ ReactContext f12964b;

    public RE1(RunnableC10740eA1 runnableC10740eA1, ReactContext reactContext) {
        this.f12963a = runnableC10740eA1;
        this.f12964b = reactContext;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        this.f12963a.run();
        this.f12964b.removeLifecycleEventListener(this);
    }
}
