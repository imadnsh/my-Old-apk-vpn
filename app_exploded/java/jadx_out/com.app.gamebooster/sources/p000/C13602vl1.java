package p000;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: vl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13602vl1 implements ParameterizedType, Type {

    /* renamed from: a */
    public final Class f59327a;

    /* renamed from: b */
    public final Type f59328b;

    /* renamed from: c */
    public final Type[] f59329c;

    public C13602vl1(Class cls, Type type, ArrayList arrayList) {
        this.f59327a = cls;
        this.f59328b = type;
        this.f59329c = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return AbstractC10379bz0.m10859k(this.f59327a, parameterizedType.getRawType()) && AbstractC10379bz0.m10859k(this.f59328b, parameterizedType.getOwnerType()) && Arrays.equals(this.f59329c, parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f59329c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f59328b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f59327a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb = new StringBuilder();
        Class cls = this.f59327a;
        Type type = this.f59328b;
        if (type != null) {
            sb.append(AbstractC12776qh2.m33641i(type));
            sb.append("$");
            sb.append(cls.getSimpleName());
        } else {
            sb.append(AbstractC12776qh2.m33641i(cls));
        }
        Type[] typeArr = this.f59329c;
        if (typeArr.length != 0) {
            AbstractC7626li.m32265C0(typeArr, sb, ", ", "<", ">", "...", C13439ul1.f58642b);
        }
        return sb.toString();
    }

    public final int hashCode() {
        int hashCode = this.f59327a.hashCode();
        Type type = this.f59328b;
        return (hashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(this.f59329c);
    }

    public final String toString() {
        return getTypeName();
    }
}
