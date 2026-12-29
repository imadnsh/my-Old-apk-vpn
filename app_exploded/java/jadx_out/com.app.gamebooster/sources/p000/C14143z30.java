package p000;

import com.app.gamebooster.turbomodule.ramcleaner.NativeRamCleanerModule;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.jvm.functions.Function1;

/* renamed from: z30, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C14143z30 extends C10319bf0 implements Function1 {

    /* renamed from: b */
    public static final C14143z30 f61610b = new C14143z30(1, NativeRamCleanerModule.class, "<init>", "<init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        AbstractC10379bz0.m10865q(reactApplicationContext, "p0");
        return new NativeRamCleanerModule(reactApplicationContext);
    }
}
