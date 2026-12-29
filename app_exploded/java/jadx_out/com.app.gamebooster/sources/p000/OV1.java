package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OV1 {

    /* renamed from: a */
    public final EI0 f10920a;

    /* renamed from: b */
    public final InterfaceC10896f80 f10921b;

    /* JADX WARN: Multi-variable type inference failed */
    public OV1(InterfaceC10896f80 interfaceC10896f80, Function1 function1) {
        this.f10920a = (EI0) function1;
        this.f10921b = interfaceC10896f80;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OV1)) {
            return false;
        }
        OV1 ov1 = (OV1) obj;
        return this.f10920a.equals(ov1.f10920a) && this.f10921b.equals(ov1.f10921b);
    }

    public final int hashCode() {
        return this.f10921b.hashCode() + (this.f10920a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f10920a + ", animationSpec=" + this.f10921b + ')';
    }
}
