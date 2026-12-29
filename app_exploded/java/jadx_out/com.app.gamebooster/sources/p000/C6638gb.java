package p000;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;
import com.swmansion.worklets.AndroidUIScheduler;

/* renamed from: gb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6638gb extends GuardedRunnable {

    /* renamed from: a */
    public final /* synthetic */ int f45674a;

    /* renamed from: b */
    public final /* synthetic */ Object f45675b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6638gb(Object obj, ReactContext reactContext, int i) {
        super(reactContext);
        this.f45674a = i;
        this.f45675b = obj;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        S92 reactContext;
        switch (this.f45674a) {
            case 0:
                ((AndroidUIScheduler) this.f45675b).f41338c.run();
                break;
            case 1:
                C13351uA1 c13351uA1 = (C13351uA1) this.f45675b;
                reactContext = c13351uA1.getReactContext();
                UIManagerModule uIManagerModule = (UIManagerModule) reactContext.f13719a.getNativeModule(UIManagerModule.class);
                if (uIManagerModule != null) {
                    uIManagerModule.updateNodeSize(c13351uA1.getId(), c13351uA1.f58230c, c13351uA1.f58231d);
                    break;
                }
                break;
            default:
                ((C10820ei2) this.f45675b).m29180c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6638gb(AndroidUIScheduler androidUIScheduler, JSExceptionHandler jSExceptionHandler) {
        super(jSExceptionHandler);
        this.f45674a = 0;
        this.f45675b = androidUIScheduler;
    }
}
