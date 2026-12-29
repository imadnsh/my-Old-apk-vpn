package p000;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;

/* renamed from: at2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10200at2 implements WildcardType, Type {

    /* renamed from: c */
    public static final C10200at2 f21562c = new C10200at2(null, null);

    /* renamed from: a */
    public final Type f21563a;

    /* renamed from: b */
    public final Type f21564b;

    public C10200at2(Type type, Type type2) {
        this.f21563a = type;
        this.f21564b = type2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f21564b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        Type type = this.f21564b;
        if (type != null) {
            return "? super " + AbstractC12776qh2.m33641i(type);
        }
        Type type2 = this.f21563a;
        if (type2 == null || AbstractC10379bz0.m10859k(type2, Object.class)) {
            return "?";
        }
        return "? extends " + AbstractC12776qh2.m33641i(type2);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        Type type = this.f21563a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public final int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    public final String toString() {
        return getTypeName();
    }
}
