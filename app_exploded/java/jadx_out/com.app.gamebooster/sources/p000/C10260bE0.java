package p000;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: bE0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10260bE0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f21715a;

    /* renamed from: b */
    public final C10423cE0 f21716b;

    /* renamed from: c */
    public final C10913fE0 f21717c;

    public /* synthetic */ C10260bE0(C10423cE0 c10423cE0, C10913fE0 c10913fE0, int i) {
        this.f21715a = i;
        this.f21716b = c10423cE0;
        this.f21717c = c10913fE0;
    }

    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Boolean bool;
        Class[] clsArr;
        ArrayList arrayList;
        Field declaredField;
        int i = this.f21715a;
        int i2 = 0;
        ArrayList arrayList2 = null;
        C10913fE0 c10913fE0 = this.f21717c;
        C10423cE0 c10423cE0 = this.f21716b;
        switch (i) {
            case 0:
                Class cls = c10913fE0.f44836b;
                ClassLoader m11014d = AbstractC10426cF1.m11014d(cls);
                C13856xH0 c13856xH0 = (C13856xH0) c10423cE0.f22329c.getValue();
                if (c13856xH0 != null) {
                    ArrayList arrayList3 = c13856xH0.f60262l;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        AbstractC10379bz0.m10865q(str, "name");
                        Class m30380i = AbstractC11481il2.m30380i(m11014d, U51.m7238K(str), 0);
                        XD0 m34068K = m30380i != null ? AbstractC13019s81.m34068K(m30380i) : null;
                        if (m34068K != null) {
                            arrayList4.add(m34068K);
                        }
                    }
                    return arrayList4;
                }
                Method method = (Method) AbstractC0492HP.m3097A().f15038b;
                if (method == null) {
                    bool = null;
                } else {
                    Object invoke = method.invoke(cls, null);
                    AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.Boolean");
                    bool = (Boolean) invoke;
                }
                if (AbstractC10379bz0.m10859k(bool, Boolean.TRUE)) {
                    Method method2 = (Method) AbstractC0492HP.m3097A().f15039c;
                    if (method2 == null) {
                        clsArr = null;
                    } else {
                        Object invoke2 = method2.invoke(cls, null);
                        AbstractC10379bz0.m10863o(invoke2, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
                        clsArr = (Class[]) invoke2;
                    }
                    if (clsArr != null) {
                        arrayList2 = new ArrayList(clsArr.length);
                        int length = clsArr.length;
                        while (i2 < length) {
                            arrayList2.add(AbstractC13019s81.m34068K(clsArr[i2]));
                            i2++;
                        }
                    }
                    if (arrayList2 != null) {
                        return arrayList2;
                    }
                }
                return C12994s00.f56619a;
            case 1:
                Class cls2 = c10913fE0.f44836b;
                C13856xH0 c13856xH02 = (C13856xH0) c10423cE0.f22329c.getValue();
                if (c13856xH02 != null) {
                    String str2 = c13856xH02.f60252b;
                    if (str2 == null) {
                        AbstractC10379bz0.m10851d0("name");
                        throw null;
                    }
                    C7576kx m7238K = U51.m7238K(str2);
                    ClassLoader m11014d2 = AbstractC10426cF1.m11014d(cls2);
                    ArrayList arrayList5 = c13856xH02.f60259i;
                    arrayList = new ArrayList();
                    Iterator it2 = arrayList5.iterator();
                    while (it2.hasNext()) {
                        Class m30380i2 = AbstractC11481il2.m30380i(m11014d2, m7238K.m32097d(C12352o41.m32908e((String) it2.next())), 0);
                        XD0 m34068K2 = m30380i2 != null ? AbstractC13019s81.m34068K(m30380i2) : null;
                        if (m34068K2 != null) {
                            arrayList.add(m34068K2);
                        }
                    }
                } else {
                    Class<?>[] declaredClasses = cls2.getDeclaredClasses();
                    AbstractC10379bz0.m10864p(declaredClasses, "getDeclaredClasses(...)");
                    arrayList = new ArrayList();
                    int length2 = declaredClasses.length;
                    while (i2 < length2) {
                        Class<?> cls3 = declaredClasses[i2];
                        AbstractC10379bz0.m10862n(cls3);
                        arrayList.add(AbstractC13019s81.m34068K(cls3));
                        i2++;
                    }
                }
                return arrayList;
            case 2:
                Class cls4 = c10913fE0.f44836b;
                C13856xH0 c13856xH03 = (C13856xH0) c10423cE0.f22329c.getValue();
                if (c13856xH03 == null) {
                    return null;
                }
                if (AbstractC8190tj.m34736a(c13856xH03) != EnumC7644lx.f51970b && AbstractC8190tj.m34736a(c13856xH03) != EnumC7644lx.f51971c) {
                    return null;
                }
                if (AbstractC8190tj.m34736a(c13856xH03) == EnumC7644lx.f51971c) {
                    LinkedHashSet linkedHashSet = AbstractC0475HA.f5539a;
                    String str3 = c13856xH03.f60252b;
                    if (str3 == null) {
                        AbstractC10379bz0.m10851d0("name");
                        throw null;
                    }
                    if (!AbstractC8207tz.m34790L0(linkedHashSet, U51.m7238K(str3).m32098e())) {
                        Class<?> enclosingClass = cls4.getEnclosingClass();
                        String str4 = c13856xH03.f60252b;
                        if (str4 == null) {
                            AbstractC10379bz0.m10851d0("name");
                            throw null;
                        }
                        if (E12.m1735v0(str4, ".", false)) {
                            throw new IllegalArgumentException("Local class is not supported: ".concat(str4).toString());
                        }
                        String m35618d1 = AbstractC13814x12.m35618d1(IOUtils.DIR_SEPARATOR_UNIX, str4, str4);
                        declaredField = enclosingClass.getDeclaredField(AbstractC13814x12.m35618d1(FilenameUtils.EXTENSION_SEPARATOR, m35618d1, m35618d1));
                        Object obj = declaredField.get(null);
                        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                        return obj;
                    }
                }
                declaredField = cls4.getDeclaredField("INSTANCE");
                Object obj2 = declaredField.get(null);
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                return obj2;
            case 3:
                List mo394i = c10423cE0.m11010b().mo394i();
                AbstractC10379bz0.m10864p(mo394i, "getDeclaredTypeParameters(...)");
                List<Eg2> list = mo394i;
                ArrayList arrayList6 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                for (Eg2 eg2 : list) {
                    AbstractC10379bz0.m10862n(eg2);
                    arrayList6.add(new DF0(c10913fE0, eg2));
                }
                return arrayList6;
            default:
                Collection<AbstractC13206tI0> mo1042b = c10423cE0.m11010b().mo2811o().mo1042b();
                AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
                ArrayList arrayList7 = new ArrayList(mo1042b.size());
                for (AbstractC13206tI0 abstractC13206tI0 : mo1042b) {
                    AbstractC10379bz0.m10862n(abstractC13206tI0);
                    arrayList7.add(new BF0(abstractC13206tI0, new C7650m2(abstractC13206tI0, c10423cE0, c10913fE0, 2)));
                }
                InterfaceC6464dx m11010b = c10423cE0.m11010b();
                C12352o41 c12352o41 = AbstractC11247hI0.f46208e;
                if (!AbstractC11247hI0.m30003b(m11010b, FZ1.f4339a) && !AbstractC11247hI0.m30003b(m11010b, FZ1.f4341b)) {
                    if (!arrayList7.isEmpty()) {
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            EnumC7707mx mo4957b = AbstractC0420GR.m2601c(((BF0) it3.next()).f928a).mo4957b();
                            AbstractC10379bz0.m10864p(mo4957b, "getKind(...)");
                            if (mo4957b == EnumC7707mx.f52834b || mo4957b == EnumC7707mx.f52837e) {
                            }
                        }
                    }
                    arrayList7.add(new BF0(AbstractC0557IR.m3544e(c10423cE0.m11010b()).m30009e(), C0757LH.f8591w));
                }
                return AbstractC10369bv2.m10792n(arrayList7);
        }
    }

    public C10260bE0(C10913fE0 c10913fE0, C10423cE0 c10423cE0) {
        this.f21715a = 0;
        this.f21717c = c10913fE0;
        this.f21716b = c10423cE0;
    }
}
