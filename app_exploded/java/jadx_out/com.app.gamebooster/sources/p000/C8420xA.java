package p000;

import com.ironsource.C5126m4;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: xA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8420xA implements InterfaceC10978fh0 {

    /* renamed from: a */
    public final InterfaceC10978fh0 f60195a;

    /* renamed from: b */
    public final InterfaceC10978fh0 f60196b;

    public C8420xA(InterfaceC10978fh0 interfaceC10978fh0, InterfaceC10978fh0 interfaceC10978fh02) {
        this.f60195a = interfaceC10978fh0;
        this.f60196b = interfaceC10978fh02;
    }

    @Override // p000.InterfaceC10978fh0
    /* renamed from: a */
    public final boolean mo28857a() {
        return this.f60195a.mo28857a() && this.f60196b.mo28857a();
    }

    @Override // p000.InterfaceC10978fh0
    public final boolean any(Function1 function1) {
        return this.f60195a.any(function1) || this.f60196b.any(function1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8420xA)) {
            return false;
        }
        C8420xA c8420xA = (C8420xA) obj;
        return AbstractC10379bz0.m10859k(this.f60195a, c8420xA.f60195a) && AbstractC10379bz0.m10859k(this.f60196b, c8420xA.f60196b);
    }

    @Override // p000.InterfaceC10978fh0
    public final Object foldIn(Object obj, Function2 function2) {
        return this.f60196b.foldIn(this.f60195a.foldIn(obj, function2), function2);
    }

    public final int hashCode() {
        return (this.f60196b.hashCode() * 31) + this.f60195a.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder(C5126m4.j.f36037d), (String) foldIn("", C0039Ab.f334x), ']');
    }
}
