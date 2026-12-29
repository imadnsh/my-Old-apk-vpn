package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class PF1 {

    /* renamed from: a */
    public static final C0095BR f11447a = C0095BR.f1058c;

    /* renamed from: a */
    public static void m5564a(InterfaceC7703mt interfaceC7703mt, StringBuilder sb) {
        C11251hK0 m30378g = AbstractC11481il2.m30378g(interfaceC7703mt);
        C11251hK0 mo899I = interfaceC7703mt.mo899I();
        if (m30378g != null) {
            sb.append(m5567d(m30378g.getType()));
            sb.append(".");
        }
        boolean z = (m30378g == null || mo899I == null) ? false : true;
        if (z) {
            sb.append("(");
        }
        if (mo899I != null) {
            sb.append(m5567d(mo899I.getType()));
            sb.append(".");
        }
        if (z) {
            sb.append(")");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static String m5565b(InterfaceC9850We0 interfaceC9850We0) {
        AbstractC10379bz0.m10865q(interfaceC9850We0, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append("fun ");
        m5564a(interfaceC9850We0, sb);
        C12352o41 name = ((AbstractC7670mM) interfaceC9850We0).getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        sb.append(f11447a.m558O(name, true));
        List mo1413z = interfaceC9850We0.mo1413z();
        AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
        AbstractC8207tz.m34801W0(mo1413z, sb, ", ", "(", ")", OF1.f10743b, 48);
        sb.append(": ");
        AbstractC13206tI0 returnType = interfaceC9850We0.getReturnType();
        AbstractC10379bz0.m10862n(returnType);
        sb.append(m5567d(returnType));
        return sb.toString();
    }

    /* renamed from: c */
    public static String m5566c(InterfaceC14276zt1 interfaceC14276zt1) {
        AbstractC10379bz0.m10865q(interfaceC14276zt1, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append(interfaceC14276zt1.mo897H() ? "var " : "val ");
        m5564a(interfaceC14276zt1, sb);
        C12352o41 name = interfaceC14276zt1.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        sb.append(f11447a.m558O(name, true));
        sb.append(": ");
        AbstractC13206tI0 type = interfaceC14276zt1.getType();
        AbstractC10379bz0.m10864p(type, "getType(...)");
        sb.append(m5567d(type));
        return sb.toString();
    }

    /* renamed from: d */
    public static String m5567d(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
        return f11447a.m566X(abstractC13206tI0);
    }
}
