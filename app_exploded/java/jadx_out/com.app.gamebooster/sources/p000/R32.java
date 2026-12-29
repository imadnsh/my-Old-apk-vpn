package p000;

import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class R32 implements PointerInputEventHandler, InterfaceC9472Pe0 {

    /* renamed from: a */
    public final /* synthetic */ P32 f12878a;

    /* JADX WARN: Multi-variable type inference failed */
    public R32(Function2 function2) {
        this.f12878a = (P32) function2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PointerInputEventHandler) || !(obj instanceof InterfaceC9472Pe0)) {
            return false;
        }
        return this.f12878a.equals(((InterfaceC9472Pe0) obj).getFunctionDelegate());
    }

    @Override // p000.InterfaceC9472Pe0
    public final InterfaceC8986Ge0 getFunctionDelegate() {
        return this.f12878a;
    }

    public final int hashCode() {
        return this.f12878a.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // androidx.compose.p003ui.input.pointer.PointerInputEventHandler
    public final /* synthetic */ Object invoke(InterfaceC9981Yp1 interfaceC9981Yp1, InterfaceC8489yF interfaceC8489yF) {
        return this.f12878a.invoke(interfaceC9981Yp1, interfaceC8489yF);
    }
}
