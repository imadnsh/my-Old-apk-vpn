package p000;

import com.app.gamebooster.turbomodule.speedtest.NativeSpeedTestModule;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class B30 extends C10319bf0 implements Function1 {

    /* renamed from: b */
    public static final B30 f793b = new B30(1, NativeSpeedTestModule.class, "<init>", "<init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        AbstractC10379bz0.m10865q(reactApplicationContext, "p0");
        return new NativeSpeedTestModule(reactApplicationContext);
    }
}
