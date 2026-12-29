package p000;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* renamed from: b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1923b implements ParameterizedType, Serializable {

    /* renamed from: a */
    public final Type f21606a;

    /* renamed from: b */
    public final Type f21607b;

    /* renamed from: c */
    public final Type[] f21608c;

    public C1923b(Type type, Type type2, Type... typeArr) {
        Objects.requireNonNull(type2);
        if (type == null && (type2 instanceof Class)) {
            Class cls = (Class) type2;
            if (!Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
                throw new IllegalArgumentException("Must specify owner type for " + type2);
            }
        }
        this.f21606a = type == null ? null : AbstractC0677K8.m4042q(type);
        this.f21607b = AbstractC0677K8.m4042q(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f21608c = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            Objects.requireNonNull(this.f21608c[i]);
            AbstractC0677K8.m4044s(this.f21608c[i]);
            Type[] typeArr3 = this.f21608c;
            typeArr3[i] = AbstractC0677K8.m4042q(typeArr3[i]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && AbstractC0677K8.m4003B(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f21608c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f21606a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f21607b;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f21608c) ^ this.f21607b.hashCode();
        Type type = this.f21606a;
        return hashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.f21608c;
        int length = typeArr.length;
        Type type = this.f21607b;
        if (length == 0) {
            return AbstractC0677K8.m4004B0(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(AbstractC0677K8.m4004B0(type));
        sb.append("<");
        sb.append(AbstractC0677K8.m4004B0(typeArr[0]));
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            sb.append(AbstractC0677K8.m4004B0(typeArr[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
