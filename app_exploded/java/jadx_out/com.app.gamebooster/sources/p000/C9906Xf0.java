package p000;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* renamed from: Xf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9906Xf0 implements GenericArrayType, Type {

    /* renamed from: a */
    public final Type f17835a;

    public C9906Xf0(Type type) {
        AbstractC10379bz0.m10865q(type, "elementType");
        this.f17835a = type;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return AbstractC10379bz0.m10859k(this.f17835a, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f17835a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return AbstractC12776qh2.m33641i(this.f17835a) + "[]";
    }

    public final int hashCode() {
        return this.f17835a.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
