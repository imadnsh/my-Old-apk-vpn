package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N51 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ String f9867f;

    /* renamed from: g */
    public final /* synthetic */ Promise f9868g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N51(String str, Promise promise, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9867f = str;
        this.f9868g = promise;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new N51(this.f9867f, this.f9868g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        N51 n51 = (N51) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        n51.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Promise promise = this.f9868g;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        try {
            boolean m10880E = C10381bz2.m10880E(this.f9867f);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            createMap.putBoolean("value", m10880E);
            promise.resolve(createMap);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to probe DNS server.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "DNS_UDP_PROBE_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            promise.resolve(createMap2);
        }
        return Ti2.f14964a;
    }
}
