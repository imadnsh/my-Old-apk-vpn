package p000;

import com.app.gamebooster.turbomodule.localnotifications.NativeLocalNotificationsModule;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.jvm.functions.Function1;

/* renamed from: y30, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C13981y30 extends C10319bf0 implements Function1 {

    /* renamed from: b */
    public static final C13981y30 f60887b = new C13981y30(1, NativeLocalNotificationsModule.class, "<init>", "<init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        AbstractC10379bz0.m10865q(reactApplicationContext, "p0");
        return new NativeLocalNotificationsModule(reactApplicationContext);
    }
}
