package p000;

import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactApplicationContext;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D41 extends AbstractChoreographerFrameCallbackC9804Vi0 {

    /* renamed from: a */
    public final /* synthetic */ NativeAnimatedModule f2415a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D41(ReactApplicationContext reactApplicationContext, NativeAnimatedModule nativeAnimatedModule) {
        super(reactApplicationContext);
        this.f2415a = nativeAnimatedModule;
    }

    @Override // p000.AbstractChoreographerFrameCallbackC9804Vi0
    public final void doFrameGuarded(long j) {
        NativeAnimatedModule nativeAnimatedModule = this.f2415a;
        try {
            nativeAnimatedModule.enqueuedAnimationOnFrame = false;
            L41 nodesManager = nativeAnimatedModule.getNodesManager();
            if (nodesManager == null) {
                return;
            }
            if (nodesManager.f8413c.size() > 0 || nodesManager.f8414d.size() > 0) {
                nodesManager.m4255n(j);
            }
            nativeAnimatedModule.enqueueFrameCallback();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
