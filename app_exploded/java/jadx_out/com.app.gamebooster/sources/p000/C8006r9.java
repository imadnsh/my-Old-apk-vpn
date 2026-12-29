package p000;

import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.functions.Function1;

/* renamed from: r9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8006r9 implements PointerInputEventHandler {

    /* renamed from: a */
    public final /* synthetic */ int f55979a;

    /* renamed from: b */
    public final /* synthetic */ Object f55980b;

    public /* synthetic */ C8006r9(Object obj, int i) {
        this.f55979a = i;
        this.f55980b = obj;
    }

    @Override // androidx.compose.p003ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC9981Yp1 interfaceC9981Yp1, InterfaceC8489yF interfaceC8489yF) {
        int i = this.f55979a;
        Object obj = this.f55980b;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                Object m7255n = U51.m7255n(interfaceC9981Yp1, new C7940q9((C8083s9) obj, null), interfaceC8489yF);
                return m7255n == EnumC1281TG.f14601a ? m7255n : ti2;
            case 1:
                C8154tA c8154tA = (C8154tA) obj;
                C8084sA c8084sA = new C8084sA(c8154tA, null);
                C7507k0 c7507k0 = new C7507k0(c8154tA, 15);
                C8241uW c8241uW = AbstractC10402c62.f22264a;
                Object m8934m = AbstractC1676ZI.m8934m(new X52(interfaceC9981Yp1, c8084sA, null, null, c7507k0, null), interfaceC8489yF);
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (m8934m != enumC1281TG) {
                    m8934m = ti2;
                }
                return m8934m == enumC1281TG ? m8934m : ti2;
            case 2:
                C12694q82 c12694q82 = (C12694q82) obj;
                Object m31680h = AbstractC11621je0.m31680h(interfaceC9981Yp1, c12694q82.f55333A, c12694q82.f55360z, interfaceC8489yF);
                return m31680h == EnumC1281TG.f14601a ? m31680h : ti2;
            case 3:
                Object m8934m2 = AbstractC1676ZI.m8934m(new NL0(interfaceC9981Yp1, (AbstractC9917Xk1) obj, null), interfaceC8489yF);
                return m8934m2 == EnumC1281TG.f14601a ? m8934m2 : ti2;
            case 4:
                Object m8799r0 = ((Z32) interfaceC9981Yp1).m8799r0(new C14197zP1((Function1) obj, null), interfaceC8489yF);
                return m8799r0 == EnumC1281TG.f14601a ? m8799r0 : ti2;
            case 5:
                Object m7255n2 = U51.m7255n(interfaceC9981Yp1, new N12((O12) obj, null), interfaceC8489yF);
                return m7255n2 == EnumC1281TG.f14601a ? m7255n2 : ti2;
            case 6:
                Object m7255n3 = U51.m7255n(interfaceC9981Yp1, new ZI1(new C1391V(1, (C11221h72) obj, C11221h72.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, 14), null), interfaceC8489yF);
                EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
                if (m7255n3 != enumC1281TG2) {
                    m7255n3 = ti2;
                }
                return m7255n3 == enumC1281TG2 ? m7255n3 : ti2;
            default:
                Object m8934m3 = AbstractC1676ZI.m8934m(new LT0(interfaceC9981Yp1, (B72) obj, null), interfaceC8489yF);
                EnumC1281TG enumC1281TG3 = EnumC1281TG.f14601a;
                if (m8934m3 != enumC1281TG3) {
                    m8934m3 = ti2;
                }
                return m8934m3 == enumC1281TG3 ? m8934m3 : ti2;
        }
    }
}
