package p000;

import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: lD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11889lD0 implements InterfaceC1685ZR {

    /* renamed from: a */
    public final YC0 f51411a;

    /* renamed from: b */
    public final YC0 f51412b;

    /* renamed from: c */
    public final EF1 f51413c;

    public C11889lD0(EF1 ef1, C12488ou1 c12488ou1, C11726kD0 c11726kD0, boolean z, EnumC1618YR enumC1618YR) {
        AbstractC10379bz0.m10865q(ef1, "kotlinClass");
        AbstractC10379bz0.m10865q(c12488ou1, "packageProto");
        AbstractC10379bz0.m10865q(c11726kD0, "nameResolver");
        YC0 yc0 = new YC0(YC0.m8477e(AbstractC10426cF1.m11011a(ef1.f3257a)));
        C11573jI0 c11573jI0 = ef1.f3258b;
        YC0 yc02 = null;
        String str = c11573jI0.f49912a != EnumC11410iI0.f47037i ? null : c11573jI0.f49917f;
        if (str != null && str.length() > 0) {
            yc02 = YC0.m8476c(str);
        }
        this.f51411a = yc0;
        this.f51412b = yc02;
        this.f51413c = ef1;
        C9582Rf0 c9582Rf0 = ED0.f3245m;
        AbstractC10379bz0.m10864p(c9582Rf0, "packageModuleName");
        Integer num = (Integer) C90.m1060L(c12488ou1, c9582Rf0);
        if (num != null) {
            c11726kD0.getString(num.intValue());
        }
    }

    /* renamed from: a */
    public final C7576kx m32164a() {
        C9576Rc0 c9576Rc0;
        YC0 yc0 = this.f51411a;
        String str = yc0.f18348a;
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf == -1) {
            c9576Rc0 = C9576Rc0.f13236c;
            if (c9576Rc0 == null) {
                YC0.m8474a(9);
                throw null;
            }
        } else {
            c9576Rc0 = new C9576Rc0(str.substring(0, lastIndexOf).replace(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR));
        }
        String m8478d = yc0.m8478d();
        AbstractC10379bz0.m10864p(m8478d, "getInternalName(...)");
        return new C7576kx(c9576Rc0, C12352o41.m32908e(AbstractC13814x12.m35618d1(IOUtils.DIR_SEPARATOR_UNIX, m8478d, m8478d)));
    }

    @Override // p000.InterfaceC1685ZR
    /* renamed from: f */
    public final String mo8962f() {
        return GD0.m2531m(new StringBuilder("Class '"), m32164a().m32095a().f13237a.f14001a, '\'');
    }

    public final String toString() {
        return C11889lD0.class.getSimpleName() + ": " + this.f51411a;
    }
}
