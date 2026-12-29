package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.turbomodule.auth.NativeAuthModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S41 extends P32 implements Function2 {

    /* renamed from: f */
    public int f13621f;

    /* renamed from: g */
    public /* synthetic */ Object f13622g;

    /* renamed from: h */
    public final /* synthetic */ Promise f13623h;

    /* renamed from: i */
    public final /* synthetic */ NativeAuthModule f13624i;

    /* renamed from: j */
    public final /* synthetic */ Function1 f13625j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S41(Promise promise, NativeAuthModule nativeAuthModule, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f13623h = promise;
        this.f13624i = nativeAuthModule;
        this.f13625j = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        S41 s41 = new S41(this.f13623h, this.f13624i, this.f13625j, interfaceC8489yF);
        s41.f13622g = obj;
        return s41;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((S41) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object m34972o;
        C6452dk c6452dk;
        ReactApplicationContext reactApplicationContext;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f13621f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                NativeAuthModule nativeAuthModule = this.f13624i;
                Function1 function1 = this.f13625j;
                c6452dk = nativeAuthModule.repository;
                reactApplicationContext = nativeAuthModule.getReactApplicationContext();
                AbstractC10379bz0.m10864p(reactApplicationContext, "access$getReactApplicationContext(...)");
                this.f13622g = null;
                this.f13621f = 1;
                ((C1225SN) c6452dk.f43564a).getClass();
                C0027AP c0027ap = AbstractC0624JU.f7176a;
                obj = AbstractC13263th0.m34711c0(ExecutorC0554IO.f6345b, new C2038ck(c6452dk, reactApplicationContext, function1, null), this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            m34972o = (InterfaceC11595jT0) obj;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        Ti2 ti2 = Ti2.f14964a;
        Promise promise = this.f13623h;
        if (m31478a != null) {
            String message = m31478a.getMessage();
            if (message == null) {
                message = "Login failed.";
            }
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "AUTH_LOGIN_FAILED");
            m34589g.putString("message", message);
            createMap.putMap("error", m34589g);
            promise.resolve(createMap);
            return ti2;
        }
        InterfaceC11595jT0 interfaceC11595jT0 = (InterfaceC11595jT0) m34972o;
        if (interfaceC11595jT0 instanceof C11269hT0) {
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            createMap2.putInt("value", ((C11269hT0) interfaceC11595jT0).f46306a);
            promise.resolve(createMap2);
        } else {
            if (!AbstractC10379bz0.m10859k(interfaceC11595jT0, C11432iT0.f47131a)) {
                throw new NoWhenBranchMatchedException();
            }
            WritableMap createMap3 = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "AUTH_HARDWARE_ID_UNAVAILABLE");
            m34589g2.putString("message", "Hardware ID is unavailable.");
            createMap3.putMap("error", m34589g2);
            promise.resolve(createMap3);
        }
        return ti2;
    }
}
