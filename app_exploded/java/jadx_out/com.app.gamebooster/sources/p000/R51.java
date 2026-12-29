package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.turbomodule.icmpping.NativeIcmpPingModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class R51 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f12888f;

    /* renamed from: g */
    public final /* synthetic */ NativeIcmpPingModule f12889g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R51(NativeIcmpPingModule nativeIcmpPingModule, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12889g = nativeIcmpPingModule;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        R51 r51 = new R51(this.f12889g, interfaceC8489yF);
        r51.f12888f = obj;
        return r51;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        R51 r51 = (R51) create((InterfaceC9494Pp0) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        r51.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC9494Pp0 interfaceC9494Pp0 = (InterfaceC9494Pp0) this.f12888f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        boolean z = interfaceC9494Pp0 instanceof C9440Op0;
        NativeIcmpPingModule nativeIcmpPingModule = this.f12889g;
        if (z) {
            WritableMap createMap = Arguments.createMap();
            createMap.putString("metricsJson", ((C9440Op0) interfaceC9494Pp0).f11157a);
            nativeIcmpPingModule.emitOnIcmpPingUpdate(createMap);
        } else {
            if (!(interfaceC9494Pp0 instanceof C9386Np0)) {
                throw new NoWhenBranchMatchedException();
            }
            WritableMap createMap2 = Arguments.createMap();
            C9386Np0 c9386Np0 = (C9386Np0) interfaceC9494Pp0;
            createMap2.putString(BackendInternalErrorDeserializer.CODE, c9386Np0.f10453a);
            createMap2.putString("message", c9386Np0.f10454b);
            nativeIcmpPingModule.emitOnIcmpPingError(createMap2);
        }
        return Ti2.f14964a;
    }
}
