package p000;

import java.util.Collection;
import kotlin.jvm.functions.Function2;

/* renamed from: xn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8459xn {

    /* renamed from: a */
    public final InterfaceC9291Lv1 f60598a;

    /* renamed from: b */
    public final XD0 f60599b;

    /* renamed from: c */
    public final InterfaceC9291Lv1 f60600c;

    /* renamed from: d */
    public final Function2 f60601d;

    /* renamed from: e */
    public final EnumC10266bH0 f60602e;

    /* renamed from: f */
    public Object f60603f;

    public C8459xn(InterfaceC9291Lv1 interfaceC9291Lv1, XD0 xd0, InterfaceC9291Lv1 interfaceC9291Lv12, Function2 function2, EnumC10266bH0 enumC10266bH0) {
        AbstractC10379bz0.m10865q(interfaceC9291Lv1, "scopeQualifier");
        AbstractC10379bz0.m10865q(xd0, "primaryType");
        this.f60598a = interfaceC9291Lv1;
        this.f60599b = xd0;
        this.f60600c = interfaceC9291Lv12;
        this.f60601d = function2;
        this.f60602e = enumC10266bH0;
        this.f60603f = C12994s00.f56619a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type org.koin.core.definition.BeanDefinition<*>");
        C8459xn c8459xn = (C8459xn) obj;
        return AbstractC10379bz0.m10859k(this.f60599b, c8459xn.f60599b) && AbstractC10379bz0.m10859k(this.f60600c, c8459xn.f60600c) && AbstractC10379bz0.m10859k(this.f60598a, c8459xn.f60598a);
    }

    public final int hashCode() {
        InterfaceC9291Lv1 interfaceC9291Lv1 = this.f60600c;
        return this.f60598a.hashCode() + ((this.f60599b.hashCode() + ((interfaceC9291Lv1 != null ? interfaceC9291Lv1.hashCode() : 0) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(this.f60602e);
        sb.append(": '");
        sb.append(YD0.m8480a(this.f60599b));
        sb.append('\'');
        InterfaceC9291Lv1 interfaceC9291Lv1 = this.f60600c;
        if (interfaceC9291Lv1 != null) {
            sb.append(",qualifier:");
            sb.append(interfaceC9291Lv1);
        }
        C13325u12 c13325u12 = C1320Ts.f15036i;
        InterfaceC9291Lv1 interfaceC9291Lv12 = this.f60598a;
        if (!AbstractC10379bz0.m10859k(interfaceC9291Lv12, c13325u12)) {
            sb.append(",scope:");
            sb.append(interfaceC9291Lv12);
        }
        if (!((Collection) this.f60603f).isEmpty()) {
            sb.append(",binds:");
            AbstractC8207tz.m34801W0((Iterable) this.f60603f, sb, ",", null, null, new C0301Eb(6), 60);
        }
        sb.append(']');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}
