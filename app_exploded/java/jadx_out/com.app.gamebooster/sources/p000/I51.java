package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.turbomodule.dnsoptimizer.DnsOptimizerOperationException;
import com.app.gamebooster.turbomodule.dnsoptimizer.NativeDnsOptimizerModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C3766ac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I51 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ NativeDnsOptimizerModule f6186f;

    /* renamed from: g */
    public final /* synthetic */ Function1 f6187g;

    /* renamed from: h */
    public final /* synthetic */ List f6188h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I51(NativeDnsOptimizerModule nativeDnsOptimizerModule, Function1 function1, List list, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6186f = nativeDnsOptimizerModule;
        this.f6187g = function1;
        this.f6188h = list;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new I51(this.f6186f, this.f6187g, this.f6188h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        I51 i51 = (I51) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        i51.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        Object moduleInvalidatedError;
        Object moduleInvalidatedError2;
        Ti2 ti2 = Ti2.f14964a;
        NativeDnsOptimizerModule nativeDnsOptimizerModule = this.f6186f;
        Function1 function1 = this.f6187g;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        try {
            try {
                atomicBoolean = nativeDnsOptimizerModule.invalidated;
                if (atomicBoolean.get()) {
                    moduleInvalidatedError2 = nativeDnsOptimizerModule.moduleInvalidatedError();
                    function1.invoke(moduleInvalidatedError2);
                    return ti2;
                }
                try {
                    ArrayList m34645b = new C8170tQ(1).m34645b(this.f6188h);
                    atomicBoolean2 = nativeDnsOptimizerModule.invalidated;
                    if (atomicBoolean2.get()) {
                        moduleInvalidatedError = nativeDnsOptimizerModule.moduleInvalidatedError();
                        function1.invoke(moduleInvalidatedError);
                        return ti2;
                    }
                    WritableArray createArray = Arguments.createArray();
                    AbstractC10379bz0.m10864p(createArray, "createArray(...)");
                    Iterator it = m34645b.iterator();
                    while (it.hasNext()) {
                        C6698hV c6698hV = (C6698hV) it.next();
                        WritableMap createMap = Arguments.createMap();
                        createMap.putString(C3766ac.f30452a, c6698hV.f46312a);
                        createMap.putBoolean("success", c6698hV.f46313b);
                        Double d = c6698hV.f46314c;
                        if (d == null) {
                            createMap.putNull("latencyMs");
                        } else {
                            createMap.putDouble("latencyMs", d.doubleValue());
                        }
                        createArray.pushMap(createMap);
                    }
                    WritableMap createMap2 = Arguments.createMap();
                    AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
                    createMap2.putArray("results", createArray);
                    function1.invoke(createMap2);
                    return ti2;
                } catch (Exception e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "The DNS benchmark round could not be initialized.";
                    }
                    throw new DnsOptimizerOperationException("DNS_OPTIMIZER_ROUND_SETUP_FAILED", message);
                }
            } catch (Throwable unused) {
                WritableMap createMap3 = Arguments.createMap();
                WritableMap m34589g = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "DNS_OPTIMIZER_INTERNAL_FAILURE");
                m34589g.putString("message", "Unexpected DNS optimizer failure.");
                createMap3.putMap("error", m34589g);
                function1.invoke(createMap3);
                return ti2;
            }
        } catch (DnsOptimizerOperationException e2) {
            String str = e2.f26643a;
            AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
            String str2 = e2.f26644b;
            AbstractC10379bz0.m10865q(str2, "message");
            WritableMap createMap4 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap4, "createMap(...)");
            WritableMap createMap5 = Arguments.createMap();
            createMap5.putString(BackendInternalErrorDeserializer.CODE, str);
            createMap5.putString("message", str2);
            createMap4.putMap("error", createMap5);
            function1.invoke(createMap4);
            return ti2;
        }
    }
}
