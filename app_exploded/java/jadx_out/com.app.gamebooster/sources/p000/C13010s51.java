package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.Utils;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.functions.Function2;

/* renamed from: s51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13010s51 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Promise f56696f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13010s51(Promise promise, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f56696f = promise;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13010s51(this.f56696f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C13010s51 c13010s51 = (C13010s51) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c13010s51.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        WritableMap writableMap;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        String connectionsCount = Utils.getConnectionsCount();
        if (connectionsCount == null) {
            writableMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(writableMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "CONNECTION_STATS_ALL_CONNECTIONS_COUNT_UNAVAILABLE");
            m34589g.putString("message", "No connection count is available.");
            writableMap.putMap("error", m34589g);
        } else {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            createMap.putString("value", connectionsCount);
            writableMap = createMap;
        }
        this.f56696f.resolve(writableMap);
        return Ti2.f14964a;
    }
}
