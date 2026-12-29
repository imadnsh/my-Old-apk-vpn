package p000;

import com.ironsource.C5126m4;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: yA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8484yA implements InterfaceC11202h11 {

    /* renamed from: a */
    public final InterfaceC11202h11 f60950a;

    /* renamed from: b */
    public final InterfaceC11202h11 f60951b;

    public C8484yA(InterfaceC11202h11 interfaceC11202h11, InterfaceC11202h11 interfaceC11202h112) {
        this.f60950a = interfaceC11202h11;
        this.f60951b = interfaceC11202h112;
    }

    @Override // p000.InterfaceC11202h11
    public final boolean all(Function1 function1) {
        return this.f60950a.all(function1) && this.f60951b.all(function1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8484yA)) {
            return false;
        }
        C8484yA c8484yA = (C8484yA) obj;
        return AbstractC10379bz0.m10859k(this.f60950a, c8484yA.f60950a) && AbstractC10379bz0.m10859k(this.f60951b, c8484yA.f60951b);
    }

    @Override // p000.InterfaceC11202h11
    public final Object foldIn(Object obj, Function2 function2) {
        return this.f60951b.foldIn(this.f60950a.foldIn(obj, function2), function2);
    }

    public final int hashCode() {
        return (this.f60951b.hashCode() * 31) + this.f60950a.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder(C5126m4.j.f36037d), (String) foldIn("", C0039Ab.f335y), ']');
    }
}
