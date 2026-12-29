package p000;

import com.ironsource.C5126m4;
import org.apache.commons.p027io.IOUtils;

/* renamed from: rD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12870rD0 extends IK1 {

    /* renamed from: f */
    public final InterfaceC14276zt1 f56014f;

    /* renamed from: g */
    public final C13140su1 f56015g;

    /* renamed from: h */
    public final C14010yD0 f56016h;

    /* renamed from: i */
    public final InterfaceC12681q41 f56017i;

    /* renamed from: j */
    public final QU1 f56018j;

    /* renamed from: k */
    public final String f56019k;

    public C12870rD0(InterfaceC14276zt1 interfaceC14276zt1, C13140su1 c13140su1, C14010yD0 c14010yD0, InterfaceC12681q41 interfaceC12681q41, QU1 qu1) {
        String str;
        String m2530l;
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(qu1, "typeTable");
        this.f56014f = interfaceC14276zt1;
        this.f56015g = c13140su1;
        this.f56016h = c14010yD0;
        this.f56017i = interfaceC12681q41;
        this.f56018j = qu1;
        if (c14010yD0.m36050g()) {
            m2530l = interfaceC12681q41.getString(c14010yD0.f60976e.f59604c).concat(interfaceC12681q41.getString(c14010yD0.f60976e.f59605d));
        } else {
            C11237hD0 m2246b = FD0.m2246b(c13140su1, interfaceC12681q41, qu1, true);
            if (m2246b == null) {
                throw new C12554pI0("No field signature for property: " + interfaceC14276zt1);
            }
            String str2 = m2246b.f46169f;
            String str3 = m2246b.f46170g;
            StringBuilder sb = new StringBuilder();
            sb.append(JC0.m3754a(str2));
            InterfaceC7602lM mo521f = interfaceC14276zt1.mo521f();
            AbstractC10379bz0.m10864p(mo521f, "getContainingDeclaration(...)");
            if (AbstractC10379bz0.m10859k(interfaceC14276zt1.getVisibility(), AbstractC0696KR.f7909d) && (mo521f instanceof C1553XR)) {
                C9773Ut1 c9773Ut1 = ((C1553XR) mo521f).f17652e;
                C9582Rf0 c9582Rf0 = ED0.f3241i;
                AbstractC10379bz0.m10864p(c9582Rf0, "classModuleName");
                Integer num = (Integer) C90.m1060L(c9773Ut1, c9582Rf0);
                str = "$".concat(AbstractC12844r41.f55930a.m11018d(num != null ? interfaceC12681q41.getString(num.intValue()) : C5126m4.i.f35958c0, "_"));
            } else {
                if (AbstractC10379bz0.m10859k(interfaceC14276zt1.getVisibility(), AbstractC0696KR.f7906a) && (mo521f instanceof InterfaceC9753Uj1)) {
                    InterfaceC1685ZR interfaceC1685ZR = ((C7471jS) interfaceC14276zt1).f50007F;
                    if (interfaceC1685ZR instanceof C11889lD0) {
                        C11889lD0 c11889lD0 = (C11889lD0) interfaceC1685ZR;
                        if (c11889lD0.f51412b != null) {
                            StringBuilder sb2 = new StringBuilder("$");
                            String m8478d = c11889lD0.f51411a.m8478d();
                            AbstractC10379bz0.m10864p(m8478d, "getInternalName(...)");
                            sb2.append(C12352o41.m32908e(AbstractC13814x12.m35618d1(IOUtils.DIR_SEPARATOR_UNIX, m8478d, m8478d)).m32911b());
                            str = sb2.toString();
                        }
                    }
                }
                str = "";
            }
            m2530l = GD0.m2530l(str, "()", sb, str3);
        }
        this.f56019k = m2530l;
    }

    @Override // p000.IK1
    /* renamed from: Q */
    public final String mo3505Q() {
        return this.f56019k;
    }
}
