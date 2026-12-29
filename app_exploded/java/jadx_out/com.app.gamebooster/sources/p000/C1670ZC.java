package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: ZC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1670ZC implements El2 {

    /* renamed from: a */
    public final Function1 f19077a;

    public C1670ZC(Function1 function1) {
        this.f19077a = function1;
    }

    @Override // p000.El2
    /* renamed from: a */
    public final Object mo1969a(InterfaceC13119sn1 interfaceC13119sn1) {
        return this.f19077a.invoke(interfaceC13119sn1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1670ZC) && AbstractC10379bz0.m10859k(this.f19077a, ((C1670ZC) obj).f19077a);
    }

    public final int hashCode() {
        return this.f19077a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.f19077a + ')';
    }
}
