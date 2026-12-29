package p000;

import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: ur */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8263ur extends MQ1 {

    /* renamed from: m */
    public static final C8263ur f58678m;

    static {
        X40 x40 = new X40();
        AbstractC0057Ar.m323a(x40);
        C9582Rf0 c9582Rf0 = AbstractC0057Ar.f540a;
        AbstractC10379bz0.m10864p(c9582Rf0, "packageFqName");
        C9582Rf0 c9582Rf02 = AbstractC0057Ar.f542c;
        AbstractC10379bz0.m10864p(c9582Rf02, "constructorAnnotation");
        C9582Rf0 c9582Rf03 = AbstractC0057Ar.f541b;
        AbstractC10379bz0.m10864p(c9582Rf03, "classAnnotation");
        C9582Rf0 c9582Rf04 = AbstractC0057Ar.f543d;
        AbstractC10379bz0.m10864p(c9582Rf04, "functionAnnotation");
        C9582Rf0 c9582Rf05 = AbstractC0057Ar.f544e;
        AbstractC10379bz0.m10864p(c9582Rf05, "propertyAnnotation");
        C9582Rf0 c9582Rf06 = AbstractC0057Ar.f545f;
        AbstractC10379bz0.m10864p(c9582Rf06, "propertyGetterAnnotation");
        C9582Rf0 c9582Rf07 = AbstractC0057Ar.f546g;
        AbstractC10379bz0.m10864p(c9582Rf07, "propertySetterAnnotation");
        C9582Rf0 c9582Rf08 = AbstractC0057Ar.f548i;
        AbstractC10379bz0.m10864p(c9582Rf08, "enumEntryAnnotation");
        C9582Rf0 c9582Rf09 = AbstractC0057Ar.f547h;
        AbstractC10379bz0.m10864p(c9582Rf09, "compileTimeValue");
        C9582Rf0 c9582Rf010 = AbstractC0057Ar.f549j;
        AbstractC10379bz0.m10864p(c9582Rf010, "parameterAnnotation");
        C9582Rf0 c9582Rf011 = AbstractC0057Ar.f550k;
        AbstractC10379bz0.m10864p(c9582Rf011, "typeAnnotation");
        C9582Rf0 c9582Rf012 = AbstractC0057Ar.f551l;
        AbstractC10379bz0.m10864p(c9582Rf012, "typeParameterAnnotation");
        f58678m = new C8263ur(x40, c9582Rf0, c9582Rf02, c9582Rf03, c9582Rf04, c9582Rf05, c9582Rf06, c9582Rf07, c9582Rf08, c9582Rf09, c9582Rf010, c9582Rf011, c9582Rf012);
    }

    /* renamed from: a */
    public static String m34997a(C9576Rc0 c9576Rc0) {
        String m32911b;
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        StringBuilder sb = new StringBuilder();
        C9630Sc0 c9630Sc0 = c9576Rc0.f13237a;
        sb.append(E12.m1731r0(c9630Sc0.f14001a, FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX));
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        if (c9630Sc0.m6760c()) {
            m32911b = "default-package";
        } else {
            m32911b = c9630Sc0.m6762f().m32911b();
            AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        }
        sb.append(m32911b.concat(".kotlin_builtins"));
        return sb.toString();
    }
}
