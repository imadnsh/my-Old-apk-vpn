package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: h11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface InterfaceC11202h11 {
    boolean all(Function1 function1);

    Object foldIn(Object obj, Function2 function2);

    default InterfaceC11202h11 then(InterfaceC11202h11 interfaceC11202h11) {
        return interfaceC11202h11 == C10713e11.f43760a ? this : new C8484yA(this, interfaceC11202h11);
    }
}
