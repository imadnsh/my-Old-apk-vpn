package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: f11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface InterfaceC10876f11 extends InterfaceC11202h11 {
    @Override // p000.InterfaceC11202h11
    default boolean all(Function1 function1) {
        return ((Boolean) function1.invoke(this)).booleanValue();
    }

    default boolean any(Function1 function1) {
        return ((Boolean) function1.invoke(this)).booleanValue();
    }

    @Override // p000.InterfaceC11202h11
    default Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }
}
