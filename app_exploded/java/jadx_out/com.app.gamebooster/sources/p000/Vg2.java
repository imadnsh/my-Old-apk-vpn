package p000;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Vg2 implements TypeVariable, Type {

    /* renamed from: a */
    public final CF0 f16437a;

    public Vg2(CF0 cf0) {
        AbstractC10379bz0.m10865q(cf0, "typeParameter");
        this.f16437a = cf0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !getName().equals(((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public final Type[] getBounds() {
        HF1 hf1 = ((DF0) this.f16437a).f2539b;
        InterfaceC12711qF0 interfaceC12711qF0 = DF0.f2537d[0];
        Object invoke = hf1.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        List list = (List) invoke;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC12776qh2.m33660t((InterfaceC14176zF0) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public final GenericDeclaration getGenericDeclaration() {
        throw new A91(AbstractC8323vk.m35202m("An operation is not implemented: ", "getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f16437a));
    }

    @Override // java.lang.reflect.TypeVariable
    public final String getName() {
        return ((DF0) this.f16437a).m1481a();
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return getName();
    }

    public final int hashCode() {
        getName();
        getGenericDeclaration();
        throw null;
    }

    public final String toString() {
        return getName();
    }
}
