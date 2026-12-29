package p000;

import com.ironsource.C5126m4;
import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class XE0 implements Type {

    /* renamed from: a */
    public final Type[] f17531a;

    /* renamed from: b */
    public final int f17532b;

    public XE0(Type[] typeArr) {
        AbstractC10379bz0.m10865q(typeArr, "types");
        this.f17531a = typeArr;
        this.f17532b = Arrays.hashCode(typeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof XE0) {
            return Arrays.equals(this.f17531a, ((XE0) obj).f17531a);
        }
        return false;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return AbstractC7626li.m32268F0(this.f17531a, ", ", C5126m4.j.f36037d, C5126m4.j.f36039e, null, 56);
    }

    public final int hashCode() {
        return this.f17532b;
    }

    public final String toString() {
        return getTypeName();
    }
}
