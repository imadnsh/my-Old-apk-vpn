package p000;

import android.view.Choreographer;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;

/* renamed from: Vi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractChoreographerFrameCallbackC9804Vi0 implements Choreographer.FrameCallback {
    private final JSExceptionHandler exceptionHandler;

    public AbstractChoreographerFrameCallbackC9804Vi0(ReactContext reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        JSExceptionHandler exceptionHandler = reactContext.getExceptionHandler();
        AbstractC10379bz0.m10864p(exceptionHandler, "getExceptionHandler(...)");
        this.exceptionHandler = exceptionHandler;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        try {
            doFrameGuarded(j);
        } catch (RuntimeException e) {
            this.exceptionHandler.handleException(e);
        }
    }

    public abstract void doFrameGuarded(long j);
}
