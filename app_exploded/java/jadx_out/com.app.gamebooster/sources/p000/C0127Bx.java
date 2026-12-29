package p000;

import java.util.ArrayList;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: Bx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0127Bx implements InterfaceC0194Cx {

    /* renamed from: b */
    public static final C0127Bx f1439b = new C0127Bx(0);

    /* renamed from: c */
    public static final C0127Bx f1440c = new C0127Bx(1);

    /* renamed from: d */
    public static final C0127Bx f1441d = new C0127Bx(2);

    /* renamed from: a */
    public final /* synthetic */ int f1442a;

    public /* synthetic */ C0127Bx(int i) {
        this.f1442a = i;
    }

    /* renamed from: b */
    public static String m939b(InterfaceC8602zx interfaceC8602zx) {
        String str;
        C12352o41 name = interfaceC8602zx.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        String m33339N = AbstractC12602pe0.m33339N(name);
        if (!(interfaceC8602zx instanceof Eg2)) {
            InterfaceC7602lM mo521f = interfaceC8602zx.mo521f();
            AbstractC10379bz0.m10864p(mo521f, "getContainingDeclaration(...)");
            if (mo521f instanceof InterfaceC6464dx) {
                str = m939b((InterfaceC8602zx) mo521f);
            } else if (mo521f instanceof InterfaceC9753Uj1) {
                C9630Sc0 c9630Sc0 = ((AbstractC9807Vj1) ((InterfaceC9753Uj1) mo521f)).f16453f.f13237a;
                AbstractC10379bz0.m10865q(c9630Sc0, "<this>");
                str = AbstractC12602pe0.m33340O(C9630Sc0.m6757e(c9630Sc0));
            } else {
                str = null;
            }
            if (str != null && !str.equals("")) {
                return str + FilenameUtils.EXTENSION_SEPARATOR + m33339N;
            }
        }
        return m33339N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [lM, zx] */
    /* JADX WARN: Type inference failed for: r2v8, types: [lM] */
    /* JADX WARN: Type inference failed for: r2v9, types: [lM] */
    @Override // p000.InterfaceC0194Cx
    /* renamed from: a */
    public final String mo940a(InterfaceC8602zx interfaceC8602zx, C0095BR c0095br) {
        switch (this.f1442a) {
            case 0:
                if (interfaceC8602zx instanceof Eg2) {
                    C12352o41 name = ((Eg2) interfaceC8602zx).getName();
                    AbstractC10379bz0.m10864p(name, "getName(...)");
                    return c0095br.m558O(name, false);
                }
                C9630Sc0 m2605g = AbstractC0420GR.m2605g(interfaceC8602zx);
                AbstractC10379bz0.m10864p(m2605g, "getFqName(...)");
                return c0095br.m590o(AbstractC12602pe0.m33340O(C9630Sc0.m6757e(m2605g)));
            case 1:
                if (interfaceC8602zx instanceof Eg2) {
                    C12352o41 name2 = ((Eg2) interfaceC8602zx).getName();
                    AbstractC10379bz0.m10864p(name2, "getName(...)");
                    return c0095br.m558O(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(interfaceC8602zx.getName());
                    interfaceC8602zx = interfaceC8602zx.mo521f();
                } while (interfaceC8602zx instanceof InterfaceC6464dx);
                return AbstractC12602pe0.m33340O(AbstractC8207tz.m34786H0(arrayList));
            default:
                return m939b(interfaceC8602zx);
        }
    }
}
