package p000;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* renamed from: a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1722a implements GenericArrayType, Serializable {

    /* renamed from: a */
    public final Type f19745a;

    public C1722a(Type type) {
        Objects.requireNonNull(type);
        this.f19745a = AbstractC0677K8.m4042q(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && AbstractC0677K8.m4003B(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f19745a;
    }

    public final int hashCode() {
        return this.f19745a.hashCode();
    }

    public final String toString() {
        return AbstractC0677K8.m4004B0(this.f19745a) + "[]";
    }
}
