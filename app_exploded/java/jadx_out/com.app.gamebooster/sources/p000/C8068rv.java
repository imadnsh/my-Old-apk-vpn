package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: rv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8068rv {

    /* renamed from: a */
    public final InterfaceC7869p7 f56547a;

    /* renamed from: b */
    public final Function1 f56548b;

    /* renamed from: c */
    public final InterfaceC10896f80 f56549c;

    public C8068rv(InterfaceC7869p7 interfaceC7869p7, InterfaceC10896f80 interfaceC10896f80, Function1 function1) {
        this.f56547a = interfaceC7869p7;
        this.f56548b = function1;
        this.f56549c = interfaceC10896f80;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8068rv)) {
            return false;
        }
        C8068rv c8068rv = (C8068rv) obj;
        return AbstractC10379bz0.m10859k(this.f56547a, c8068rv.f56547a) && AbstractC10379bz0.m10859k(this.f56548b, c8068rv.f56548b) && AbstractC10379bz0.m10859k(this.f56549c, c8068rv.f56549c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.f56549c.hashCode() + ((this.f56548b.hashCode() + (this.f56547a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f56547a + ", size=" + this.f56548b + ", animationSpec=" + this.f56549c + ", clip=true)";
    }
}
