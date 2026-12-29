package p000;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* renamed from: c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1987c implements WildcardType, Serializable {

    /* renamed from: a */
    public final Type f22202a;

    /* renamed from: b */
    public final Type f22203b;

    public C1987c(Type[] typeArr, Type[] typeArr2) {
        AbstractC10075a61.m9203u(typeArr2.length <= 1);
        AbstractC10075a61.m9203u(typeArr.length == 1);
        if (typeArr2.length != 1) {
            Objects.requireNonNull(typeArr[0]);
            AbstractC0677K8.m4044s(typeArr[0]);
            this.f22203b = null;
            this.f22202a = AbstractC0677K8.m4042q(typeArr[0]);
            return;
        }
        Objects.requireNonNull(typeArr2[0]);
        AbstractC0677K8.m4044s(typeArr2[0]);
        AbstractC10075a61.m9203u(typeArr[0] == Object.class);
        this.f22203b = AbstractC0677K8.m4042q(typeArr2[0]);
        this.f22202a = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && AbstractC0677K8.m4003B(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f22203b;
        return type != null ? new Type[]{type} : AbstractC0677K8.f7672a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f22202a};
    }

    public final int hashCode() {
        Type type = this.f22203b;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.f22202a.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f22203b;
        if (type != null) {
            return "? super " + AbstractC0677K8.m4004B0(type);
        }
        Type type2 = this.f22202a;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + AbstractC0677K8.m4004B0(type2);
    }
}
