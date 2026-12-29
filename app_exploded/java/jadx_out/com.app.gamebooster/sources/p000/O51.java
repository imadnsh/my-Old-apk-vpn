package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.turbomodule.network.NativeappNetworkModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O51 extends P32 implements Function2 {

    /* renamed from: f */
    public int f10641f;

    /* renamed from: g */
    public final /* synthetic */ NativeappNetworkModule f10642g;

    /* renamed from: h */
    public final /* synthetic */ Promise f10643h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O51(NativeappNetworkModule nativeappNetworkModule, Promise promise, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10642g = nativeappNetworkModule;
        this.f10643h = promise;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new O51(this.f10642g, this.f10643h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((O51) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ReactApplicationContext reactApplicationContext;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f10641f;
        Promise promise = this.f10643h;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C9492Po0 c9492Po0 = C9492Po0.f11890a;
                reactApplicationContext = this.f10642g.getReactApplicationContext();
                AbstractC10379bz0.m10864p(reactApplicationContext, "access$getReactApplicationContext(...)");
                this.f10641f = 1;
                obj = C9492Po0.m5703b(reactApplicationContext, this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            createMap.putBoolean("value", booleanValue);
            promise.resolve(createMap);
        } catch (CancellationException unused) {
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to determine IPv6 support.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "IPV6_SUPPORT_UNAVAILABLE");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            promise.resolve(createMap2);
        }
        return Ti2.f14964a;
    }
}
