package p000;

import com.app.gamebooster.turbomodule.eventdispatch.NativeEventDispatchModule;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class J30 extends C10319bf0 implements Function1 {

    /* renamed from: b */
    public static final J30 f6819b = new J30(1, NativeEventDispatchModule.class, "<init>", "<init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        AbstractC10379bz0.m10865q(reactApplicationContext, "p0");
        return new NativeEventDispatchModule(reactApplicationContext);
    }
}
