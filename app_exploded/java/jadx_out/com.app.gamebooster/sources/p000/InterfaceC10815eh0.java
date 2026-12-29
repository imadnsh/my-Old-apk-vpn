package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: eh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC10815eh0 extends InterfaceC10978fh0 {
    @Override // p000.InterfaceC10978fh0
    /* renamed from: a */
    default boolean mo28857a() {
        return Boolean.TRUE.booleanValue();
    }

    @Override // p000.InterfaceC10978fh0
    default boolean any(Function1 function1) {
        return ((Boolean) function1.invoke(this)).booleanValue();
    }

    @Override // p000.InterfaceC10978fh0
    default Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }
}
