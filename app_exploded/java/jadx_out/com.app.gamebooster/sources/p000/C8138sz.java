package p000;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* renamed from: sz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8138sz implements InterfaceC12770qf2 {

    /* renamed from: a */
    public final /* synthetic */ int f57453a;

    /* renamed from: b */
    public final C11437iV1 f57454b;

    public /* synthetic */ C8138sz(C11437iV1 c11437iV1, int i) {
        this.f57453a = i;
        this.f57454b = c11437iV1;
    }

    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        Class cls;
        Type[] actualTypeArguments;
        int i = this.f57453a;
        C11437iV1 c11437iV1 = this.f57454b;
        cls = Object.class;
        switch (i) {
            case 0:
                Type type = rg2.getType();
                Class rawType = rg2.getRawType();
                if (!Collection.class.isAssignableFrom(rawType)) {
                    return null;
                }
                if (type instanceof WildcardType) {
                    type = ((WildcardType) type).getUpperBounds()[0];
                }
                AbstractC10075a61.m9203u(Collection.class.isAssignableFrom(rawType));
                Type m4027g0 = AbstractC0677K8.m4027g0(type, rawType, AbstractC0677K8.m4012G(type, rawType, Collection.class), new HashMap());
                cls = m4027g0 instanceof ParameterizedType ? ((ParameterizedType) m4027g0).getActualTypeArguments()[0] : Object.class;
                return new C8072rz(c9696Ti0, cls, c9696Ti0.m7076f(Rg2.get(cls)), c11437iV1.m30301h(rg2));
            default:
                Type type2 = rg2.getType();
                Class rawType2 = rg2.getRawType();
                if (!Map.class.isAssignableFrom(rawType2)) {
                    return null;
                }
                if (type2 == Properties.class) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (type2 instanceof WildcardType) {
                        type2 = ((WildcardType) type2).getUpperBounds()[0];
                    }
                    AbstractC10075a61.m9203u(Map.class.isAssignableFrom(rawType2));
                    Type m4027g02 = AbstractC0677K8.m4027g0(type2, rawType2, AbstractC0677K8.m4012G(type2, rawType2, Map.class), new HashMap());
                    actualTypeArguments = m4027g02 instanceof ParameterizedType ? ((ParameterizedType) m4027g02).getActualTypeArguments() : new Type[]{cls, cls};
                }
                Type type3 = actualTypeArguments[0];
                AbstractC12607pf2 m7076f = (type3 == Boolean.TYPE || type3 == Boolean.class) ? Xf2.f17842c : c9696Ti0.m7076f(Rg2.get(type3));
                AbstractC12607pf2 m7076f2 = c9696Ti0.m7076f(Rg2.get(actualTypeArguments[1]));
                InterfaceC9469Pc1 m30301h = c11437iV1.m30301h(rg2);
                Type[] typeArr = actualTypeArguments;
                return new ZV0(this, c9696Ti0, typeArr[0], m7076f, typeArr[1], m7076f2, m30301h);
        }
    }
}
