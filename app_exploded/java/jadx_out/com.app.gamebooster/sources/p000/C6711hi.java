package p000;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* renamed from: hi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C6711hi implements InterfaceC12770qf2 {
    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        Type type = rg2.getType();
        boolean z = type instanceof GenericArrayType;
        if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
            return null;
        }
        Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
        return new C6775ii(c9696Ti0, c9696Ti0.m7076f(Rg2.get(genericComponentType)), AbstractC0677K8.m4018M(genericComponentType));
    }
}
