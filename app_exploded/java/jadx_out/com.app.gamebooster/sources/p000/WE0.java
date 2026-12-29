package p000;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WE0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f16816a;

    /* renamed from: b */
    public final YE0 f16817b;

    public /* synthetic */ WE0(YE0 ye0, int i) {
        this.f16816a = i;
        this.f16817b = ye0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        XE0 xe0;
        List m34817m1;
        switch (this.f16816a) {
            case 0:
                return AbstractC11481il2.m30375d(this.f16817b.m8481a());
            default:
                YE0 ye0 = this.f16817b;
                InterfaceC13113sl1 m8481a = ye0.m8481a();
                int i = ye0.f18425b;
                WD0 wd0 = ye0.f18424a;
                if ((m8481a instanceof C11251hK0) && AbstractC10379bz0.m10859k(AbstractC11481il2.m30378g(wd0.mo7883p()), m8481a) && wd0.mo7883p().mo908b() == 2) {
                    InterfaceC7602lM mo521f = wd0.mo7883p().mo521f();
                    AbstractC10379bz0.m10863o(mo521f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class m30382k = AbstractC11481il2.m30382k((InterfaceC6464dx) mo521f);
                    if (m30382k != null) {
                        return m30382k;
                    }
                    throw new C12554pI0("Cannot determine receiver Java type of inherited declaration: " + m8481a);
                }
                InterfaceC0059At mo7880m = wd0.mo7880m();
                if (mo7880m instanceof C14253zl2) {
                    if (wd0.mo7886s()) {
                        C14253zl2 c14253zl2 = (C14253zl2) mo7880m;
                        C8754Bx0 m36358d = c14253zl2.m36358d(i + 1);
                        int i2 = c14253zl2.m36358d(0).f62138b + 1;
                        m34817m1 = AbstractC8207tz.m34817m1(c14253zl2.f62020b.mo348a(), new C8754Bx0(m36358d.f62137a - i2, m36358d.f62138b - i2, 1));
                    } else {
                        C14253zl2 c14253zl22 = (C14253zl2) mo7880m;
                        m34817m1 = AbstractC8207tz.m34817m1(c14253zl22.f62020b.mo348a(), c14253zl22.m36358d(i));
                    }
                    Type[] typeArr = (Type[]) m34817m1.toArray(new Type[0]);
                    Type[] typeArr2 = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
                    int length = typeArr2.length;
                    if (length == 0) {
                        throw new C12717qI0("Expected at least 1 type for compound type");
                    }
                    if (length == 1) {
                        return (Type) AbstractC7626li.m32272J0(typeArr2);
                    }
                    xe0 = new XE0(typeArr2);
                } else {
                    if (!(mo7880m instanceof C14091yl2)) {
                        return (Type) mo7880m.mo348a().get(i);
                    }
                    Class[] clsArr = (Class[]) ((Collection) ((C14091yl2) mo7880m).f61381d.get(i)).toArray(new Class[0]);
                    Type[] typeArr3 = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
                    int length2 = typeArr3.length;
                    if (length2 == 0) {
                        throw new C12717qI0("Expected at least 1 type for compound type");
                    }
                    if (length2 == 1) {
                        return (Type) AbstractC7626li.m32272J0(typeArr3);
                    }
                    xe0 = new XE0(typeArr3);
                }
                return xe0;
        }
    }
}
