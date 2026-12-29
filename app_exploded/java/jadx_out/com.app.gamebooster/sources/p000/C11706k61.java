package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.Utils;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.functions.Function2;

/* renamed from: k61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11706k61 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ boolean f50602f;

    /* renamed from: g */
    public final /* synthetic */ Promise f50603g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11706k61(boolean z, Promise promise, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f50602f = z;
        this.f50603g = promise;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11706k61(this.f50602f, this.f50603g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C11706k61 c11706k61 = (C11706k61) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c11706k61.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        String pingRule = Utils.getPingRule(this.f50602f);
        Ti2 ti2 = Ti2.f14964a;
        Promise promise = this.f50603g;
        if (pingRule != null) {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            createMap.putString("value", pingRule);
            promise.resolve(createMap);
            return ti2;
        }
        WritableMap createMap2 = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_PING_RULE_UNAVAILABLE");
        m34589g.putString("message", "No ping rule available for the requested ISP state.");
        createMap2.putMap("error", m34589g);
        promise.resolve(createMap2);
        return ti2;
    }
}
