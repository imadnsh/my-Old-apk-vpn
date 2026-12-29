package p000;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TD0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f14577a;

    /* renamed from: b */
    public final WD0 f14578b;

    public /* synthetic */ TD0(WD0 wd0, int i) {
        this.f14577a = i;
        this.f14578b = wd0;
    }

    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int i;
        int i2;
        Type[] lowerBounds;
        int i3 = this.f14577a;
        Type type = null;
        boolean z = true;
        int i4 = 0;
        WD0 wd0 = this.f14578b;
        switch (i3) {
            case 0:
                return AbstractC11481il2.m30375d(wd0.mo7883p());
            case 1:
                InterfaceC7703mt mo7883p = wd0.mo7883p();
                ArrayList arrayList = new ArrayList();
                if (wd0.mo7886s()) {
                    i = 0;
                } else {
                    C11251hK0 m30378g = AbstractC11481il2.m30378g(mo7883p);
                    if (m30378g != null) {
                        arrayList.add(new YE0(wd0, 0, UE0.f15295a, new UD0(m30378g, 0)));
                        i = 1;
                    } else {
                        i = 0;
                    }
                    C11251hK0 mo899I = mo7883p.mo899I();
                    if (mo899I != null) {
                        arrayList.add(new YE0(wd0, i, UE0.f15296b, new UD0(mo899I, 1)));
                        i++;
                    }
                }
                int size = mo7883p.mo1413z().size();
                while (i4 < size) {
                    arrayList.add(new YE0(wd0, i, UE0.f15297c, new VD0(mo7883p, i4)));
                    i4++;
                    i++;
                }
                if (wd0.m7885r() && (mo7883p instanceof InterfaceC10576dA0) && arrayList.size() > 1) {
                    AbstractC8471xz.m35964w0(arrayList, new C12101mb0(17));
                }
                arrayList.trimToSize();
                return arrayList;
            case 2:
                AbstractC13206tI0 returnType = wd0.mo7883p().getReturnType();
                AbstractC10379bz0.m10862n(returnType);
                return new BF0(returnType, new TD0(wd0, 6));
            case 3:
                List typeParameters = wd0.mo7883p().getTypeParameters();
                AbstractC10379bz0.m10864p(typeParameters, "getTypeParameters(...)");
                List<Eg2> list = typeParameters;
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                for (Eg2 eg2 : list) {
                    AbstractC10379bz0.m10862n(eg2);
                    arrayList2.add(new DF0(wd0, eg2));
                }
                return arrayList2;
            case 4:
                List<VE0> parameters = wd0.getParameters();
                int size2 = (wd0.isSuspend() ? 1 : 0) + parameters.size();
                if (((Boolean) wd0.f16806f.getValue()).booleanValue()) {
                    i2 = 0;
                    for (VE0 ve0 : parameters) {
                        i2 += ((YE0) ve0).f18426c == UE0.f15297c ? wd0.m7884q(ve0) : 0;
                    }
                } else {
                    List list2 = parameters;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator it = list2.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            if (((YE0) ((VE0) it.next())).f18426c == UE0.f15297c && (i2 = i2 + 1) < 0) {
                                Uv2.m7521o0();
                                throw null;
                            }
                        }
                    }
                }
                int i5 = (i2 + 31) / 32;
                Object[] objArr = new Object[size2 + i5 + 1];
                Iterator it2 = parameters.iterator();
                while (it2.hasNext()) {
                    YE0 ye0 = (YE0) ((VE0) it2.next());
                    boolean m8483m = ye0.m8483m();
                    int i6 = ye0.f18425b;
                    if (m8483m) {
                        BF0 m8482k = ye0.m8482k();
                        C9576Rc0 c9576Rc0 = AbstractC11481il2.f47301a;
                        AbstractC13206tI0 abstractC13206tI0 = m8482k.f928a;
                        if (abstractC13206tI0 == null || !AbstractC13960xw0.m35930c(abstractC13206tI0)) {
                            BF0 m8482k2 = ye0.m8482k();
                            HF1 hf1 = m8482k2.f929b;
                            Type type2 = hf1 != null ? (Type) hf1.invoke() : null;
                            if (type2 == null) {
                                type2 = hf1 != null ? (Type) hf1.invoke() : null;
                                if (type2 == null) {
                                    type2 = AbstractC12776qh2.m33660t(m8482k2, false);
                                }
                            }
                            objArr[i6] = AbstractC11481il2.m30376e(type2);
                        }
                    }
                    if (ye0.m8484n()) {
                        objArr[i6] = WD0.m7879a(ye0.m8482k());
                    }
                }
                for (int i7 = 0; i7 < i5; i7++) {
                    objArr[size2 + i7] = 0;
                }
                return objArr;
            case 5:
                List parameters2 = wd0.getParameters();
                if (!(parameters2 instanceof Collection) || !parameters2.isEmpty()) {
                    Iterator it3 = parameters2.iterator();
                    while (it3.hasNext()) {
                        if (AbstractC11481il2.m30379h(((YE0) ((VE0) it3.next())).m8482k())) {
                            return Boolean.valueOf(z);
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            default:
                if (wd0.isSuspend()) {
                    Object m34806b1 = AbstractC8207tz.m34806b1(wd0.mo7880m().mo348a());
                    ParameterizedType parameterizedType = m34806b1 instanceof ParameterizedType ? (ParameterizedType) m34806b1 : null;
                    if (AbstractC10379bz0.m10859k(parameterizedType != null ? parameterizedType.getRawType() : null, InterfaceC8489yF.class)) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        AbstractC10379bz0.m10864p(actualTypeArguments, "getActualTypeArguments(...)");
                        Object m32272J0 = AbstractC7626li.m32272J0(actualTypeArguments);
                        WildcardType wildcardType = m32272J0 instanceof WildcardType ? (WildcardType) m32272J0 : null;
                        if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                            type = (Type) AbstractC7626li.m32303v0(lowerBounds);
                        }
                    }
                }
                return type == null ? wd0.mo7880m().getReturnType() : type;
        }
    }
}
