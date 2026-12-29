package p000;

import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.functions.Function2;

/* renamed from: ti1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13267ti1 implements PointerInputEventHandler {

    /* renamed from: a */
    public final /* synthetic */ int f57949a;

    /* renamed from: b */
    public final /* synthetic */ Function2 f57950b;

    public /* synthetic */ C13267ti1(Function2 function2, int i) {
        this.f57949a = i;
        this.f57950b = function2;
    }

    @Override // androidx.compose.p003ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC9981Yp1 interfaceC9981Yp1, InterfaceC8489yF interfaceC8489yF) {
        switch (this.f57949a) {
            case 0:
                Object m29782d = AbstractC6633gW.m29782d(interfaceC9981Yp1, null, new C13057sP0(this.f57950b, 1), interfaceC8489yF, 7);
                if (m29782d != EnumC1281TG.f14601a) {
                    break;
                }
                break;
            default:
                Object m29782d2 = AbstractC6633gW.m29782d(interfaceC9981Yp1, null, new C13057sP0(this.f57950b, 2), interfaceC8489yF, 7);
                if (m29782d2 != EnumC1281TG.f14601a) {
                    break;
                }
                break;
        }
        return Ti2.f14964a;
    }
}
